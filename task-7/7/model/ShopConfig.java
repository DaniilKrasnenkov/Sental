package model;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public record ShopConfig(int staleMonths, boolean autoCloseRequestsOnRestock) {

    public static ShopConfig load(Path file) throws IOException {
        Properties properties = new Properties();
        try (var reader = Files.newBufferedReader(file)) {
            properties.load(reader);
        }

        int months;
        try {
            months = Integer.parseInt(properties.getProperty("books.stale.months", "6").trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("books.stale.months должно быть целым числом.", e);
        }
        if (months <= 0) {
            throw new IllegalArgumentException("books.stale.months должно быть больше нуля.");
        }

        String autoClose = properties.getProperty("requests.autoCloseOnRestock", "true").trim();
        if (!autoClose.equalsIgnoreCase("true") && !autoClose.equalsIgnoreCase("false")) {
            throw new IllegalArgumentException("requests.autoCloseOnRestock должно быть true или false.");
        }

        return new ShopConfig(months, Boolean.parseBoolean(autoClose));
    }
}
