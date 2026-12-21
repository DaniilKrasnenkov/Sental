package config;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Properties;
import java.util.TreeSet;

public final class Configurator {

    public void configure(Object target, Path directory) throws IOException {
        var files = new HashMap<Path, Properties>();
        for (Class<?> type = target.getClass(); type != null; type = type.getSuperclass()) {
            for (Field field : type.getDeclaredFields()) {
                ConfigProperty annotation = field.getAnnotation(ConfigProperty.class);
                if (annotation == null) continue;

                Path file = directory.resolve(annotation.configFileName()).normalize();
                Properties properties = files.get(file);
                if (properties == null) {
                    properties = new Properties();
                    try (var reader = Files.newBufferedReader(file)) {
                        properties.load(reader);
                    }
                    files.put(file, properties);
                }

                String key = annotation.propertyName();
                if (key.isEmpty()) key = type.getSimpleName() + "." + field.getName();
                String value = properties.getProperty(key);
                if (value == null) continue;

                try {
                    if (Modifier.isFinal(field.getModifiers()) || Modifier.isStatic(field.getModifiers())) {
                        throw new IllegalArgumentException("Нужно изменяемое поле объекта");
                    }
                    field.setAccessible(true);
                    field.set(target, convert(field, annotation.type(), value));
                } catch (ReflectiveOperationException | IllegalArgumentException e) {
                    throw new IllegalArgumentException("Настройка " + key + ": " + e.getMessage(), e);
                }
            }
        }
    }

    private Object convert(Field field, ConfigType type, String value) throws ReflectiveOperationException {
        Class<?> fieldType = field.getType();
        if (fieldType.isArray()) {
            Class<?> component = fieldType.getComponentType();
            String[] parts = split(value);
            Object result = Array.newInstance(component, parts.length);
            for (int i = 0; i < parts.length; i++) {
                Array.set(result, i, scalar(parts[i], component, type));
            }
            return result;
        }
        if (Collection.class.isAssignableFrom(fieldType)) {
            Collection<?> result = collection(fieldType);
            fill(result, split(value), elementType(field), type);
            return result;
        }
        return scalar(value, fieldType, type);
    }

    private String[] split(String value) {
        return value.isBlank() ? new String[0] : value.split(",", -1);
    }

    private Class<?> elementType(Field field) {
        if (field.getGenericType() instanceof ParameterizedType generic) {
            Type argument = generic.getActualTypeArguments()[0];
            if (argument instanceof Class<?> type) return type;
            if (argument instanceof java.lang.reflect.WildcardType wildcard
                    && wildcard.getUpperBounds()[0] instanceof Class<?> bound) return bound;
        }
        return Object.class;
    }

    private Collection<?> collection(Class<?> type) throws ReflectiveOperationException {
        if (type.isAssignableFrom(ArrayList.class)) return new ArrayList<>();
        if (type.isAssignableFrom(LinkedHashSet.class)) return new LinkedHashSet<>();
        if (type.isAssignableFrom(TreeSet.class)) return new TreeSet<>();
        if (type.isAssignableFrom(ArrayDeque.class)) return new ArrayDeque<>();
        return (Collection<?>) type.getConstructor().newInstance();
    }

    @SuppressWarnings("unchecked")
    private void fill(Collection<?> result, String[] parts, Class<?> element, ConfigType type)
            throws ReflectiveOperationException {
        Collection<Object> values = (Collection<Object>) result;
        Class<?> expected = boxed(element);
        for (String part : parts) {
            Object value = scalar(part, element, type);
            if (!expected.isInstance(value)) {
                throw new IllegalArgumentException("Ожидался тип " + expected.getSimpleName());
            }
            values.add(value);
        }
    }

    private Class<?> boxed(Class<?> type) {
        return type.isPrimitive() ? Array.get(Array.newInstance(type, 1), 0).getClass() : type;
    }

    private Object scalar(String raw, Class<?> target, ConfigType type) throws ReflectiveOperationException {
        String value = raw.trim();
        if (type != ConfigType.AUTO) {
            return switch (type) {
                case STRING -> value;
                case BOOLEAN -> bool(value);
                case BYTE -> Byte.valueOf(value);
                case SHORT -> Short.valueOf(value);
                case INT -> Integer.valueOf(value);
                case LONG -> Long.valueOf(value);
                case FLOAT -> Float.valueOf(value);
                case DOUBLE -> Double.valueOf(value);
                case CHAR -> character(value);
                case AUTO -> throw new IllegalStateException();
            };
        }

        Class<?> boxed = boxed(target);
        if (boxed.isAssignableFrom(String.class)) return value;
        if (boxed == Boolean.class) return bool(value);
        if (boxed == Character.class) return character(value);
        if (boxed.isEnum()) {
            for (Object constant : boxed.getEnumConstants()) {
                if (((Enum<?>) constant).name().equals(value)) return constant;
            }
            throw new IllegalArgumentException("Неизвестное значение " + value);
        }
        if (boxed == Path.class) return Path.of(value);
        if (boxed == Number.class) return new java.math.BigDecimal(value);
        try {
            var method = boxed.getMethod("valueOf", String.class);
            if (Modifier.isStatic(method.getModifiers()) && boxed.isAssignableFrom(method.getReturnType())) {
                return method.invoke(null, value);
            }
        } catch (NoSuchMethodException ignored) {
        }
        return boxed.getConstructor(String.class).newInstance(value);
    }

    private boolean bool(String value) {
        if (!value.equalsIgnoreCase("true") && !value.equalsIgnoreCase("false")) {
            throw new IllegalArgumentException("Ожидалось true или false");
        }
        return Boolean.parseBoolean(value);
    }

    private char character(String value) {
        if (value.length() != 1) throw new IllegalArgumentException("Ожидался один символ");
        return value.charAt(0);
    }
}
