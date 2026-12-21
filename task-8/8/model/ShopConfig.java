package model;

import config.ConfigProperty;
import config.Configurator;

import java.io.IOException;
import java.nio.file.Path;

public class ShopConfig {
    @ConfigProperty
    private int staleMonths = 6;

    @ConfigProperty
    private boolean autoCloseRequestsOnRestock = true;

    public static ShopConfig load(Path directory) throws IOException {
        ShopConfig config = new ShopConfig();
        new Configurator().configure(config, directory);
        if (config.staleMonths <= 0) {
            throw new IllegalArgumentException("Количество месяцев должно быть больше нуля");
        }
        return config;
    }

    public int staleMonths() {
        return staleMonths;
    }

    public boolean autoCloseRequestsOnRestock() {
        return autoCloseRequestsOnRestock;
    }
}
