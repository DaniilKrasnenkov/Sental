import controller.MenuController;
import di.Injector;
import model.CSVReader;
import model.CSVWriter;
import model.ReaderFrom;
import model.Shop;
import model.ShopConfig;
import model.ShopStorage;

import java.io.IOException;
import java.nio.file.Path;
import model.WareHouse;
import model.WriterFrom;
import view.BookActions;
import view.Builder;
import view.ConsoleFactory;
import view.ConsoleInput;
import view.Navigator;
import view.OrderActions;
import view.Printer;
import view.RequestActions;
import view.UIFactory;

public class Main {

    public static void main(String[] args) {
        Path configPath = Path.of("task-8", "shop.properties");
        ShopConfig config;
        try {
            config = ShopConfig.load(configPath.getParent());
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Ошибка настроек " + configPath.toAbsolutePath() + ": " + e.getMessage());
            return;
        }

        Path statePath = configPath.resolveSibling("shop-state.ser");
        Shop shop;
        try {
            shop = ShopStorage.load(statePath);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Магазин не загружен: " + statePath.toAbsolutePath()
                    + ": " + e);
            return;
        }
        shop.setAutoCloseRequestsOnRestock(config.autoCloseRequestsOnRestock());
        shop.getWarehouse().setStaleMonths(config.staleMonths());
        Injector injector = new Injector();
        injector.add(Shop.class, shop);
        injector.add(WareHouse.class, shop.getWarehouse());
        injector.add(ConsoleInput.class, new ConsoleInput());
        injector.add(Printer.class, new Printer());
        injector.add(ReaderFrom.class, injector.inject(new CSVReader()));
        injector.add(WriterFrom.class, injector.inject(new CSVWriter()));
        injector.add(UIFactory.class, new ConsoleFactory());
        injector.add(Navigator.class, new Navigator());

        injector.add(BookActions.class, injector.inject(new BookActions()));
        injector.add(OrderActions.class, injector.inject(new OrderActions()));
        injector.add(RequestActions.class, injector.inject(new RequestActions()));

        Builder builder = injector.inject(new Builder());
        builder.build();
        MenuController controller = injector.inject(new MenuController());
        controller.start();

        try {
            ShopStorage.save(statePath, shop);
            System.out.println("Магазин сохранен");
        } catch (IOException e) {
            System.out.println("Магазин не сохранен: " + e.getMessage());
        }
    }
}
