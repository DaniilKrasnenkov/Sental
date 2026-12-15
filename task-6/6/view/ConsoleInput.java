package view;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ConsoleInput {

    private final Scanner scanner = new Scanner(System.in);

    public String readLine(String message) {
        System.out.print(message);

        if (!scanner.hasNextLine()) {
            throw new IllegalStateException("Ввод завершён.");
        }

        return scanner.nextLine().trim();
    }

    public String readRequiredLine(String message) {
        String value = readLine(message);

        if (value.isBlank()) {
            throw new IllegalArgumentException("Значение не должно быть пустым.");
        }

        return value;
    }

    public int readInt(String message) {
        String value = readRequiredLine(message);

        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Нужно ввести целое число.", e);
        }
    }

    public LocalDate readDate(String message) {
        String value = readRequiredLine(message);

        try {
            return LocalDate.parse(value);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(
                    "Введите существующую дату в формате гггг-мм-дд", e
            );
        }
    }

    public boolean hasNextLine() {
        return scanner.hasNextLine();
    }
}