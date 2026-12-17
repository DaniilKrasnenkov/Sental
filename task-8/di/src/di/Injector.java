package di;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;

public class Injector {
    private final Map<Class<?>, Object> objects = new HashMap<>();

    public <T> void add(Class<T> type, T object) {
        if (object == null || !type.isInstance(object)) {
            throw new IllegalArgumentException("Неверная зависимость " + type.getSimpleName());
        }
        if (objects.putIfAbsent(type, object) != null) {
            throw new IllegalArgumentException("Зависимость уже добавлена " + type.getSimpleName());
        }
    }

    public <T> T inject(T object) {
        for (Class<?> type = object.getClass(); type != null; type = type.getSuperclass()) {
            for (Field field : type.getDeclaredFields()) {
                if (!field.isAnnotationPresent(Inject.class)) continue;

                String name = type.getSimpleName() + "." + field.getName();
                if (Modifier.isStatic(field.getModifiers()) || Modifier.isFinal(field.getModifiers())) {
                    throw new IllegalArgumentException("Нельзя заполнить поле " + name);
                }

                Object dependency = objects.get(field.getType());
                if (dependency == null) {
                    throw new IllegalStateException("Нет зависимости для " + name);
                }

                try {
                    field.setAccessible(true);
                    field.set(object, dependency);
                } catch (IllegalAccessException e) {
                    throw new IllegalStateException("Не удалось заполнить поле " + name, e);
                }
            }
        }
        return object;
    }
}
