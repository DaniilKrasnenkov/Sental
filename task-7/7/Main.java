import controller.MenuController;
import model.CSVReader;
import model.CSVWriter;
import model.Datainitializer;
import model.ReaderFrom;
import model.Shop;
import model.ShopConfig;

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
        Path configPath = Path.of("task-7", "shop.properties");
        ShopConfig config;
        try {
            config = ShopConfig.load(configPath);
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Ошибка настроек " + configPath.toAbsolutePath() + ". " + e.getMessage());
            return;
        }

        Shop shop = Datainitializer.initShop();
        shop.setAutoCloseRequestsOnRestock(config.autoCloseRequestsOnRestock());
        shop.getWarehouse().setStaleMonths(config.staleMonths());
        WareHouse warehouse = shop.getWarehouse();

        ReaderFrom reader = new CSVReader(shop, warehouse);
        WriterFrom writer = new CSVWriter(shop, warehouse);

        ConsoleInput input = new ConsoleInput();
        Printer printer = new Printer();

        BookActions bookActions = new BookActions(
                shop, warehouse, input, printer, reader, writer
        );

        OrderActions orderActions = new OrderActions(
                shop, input, printer, reader, writer
        );

        RequestActions requestActions = new RequestActions(
                shop, input, printer, reader, writer
        );

        UIFactory factory = new ConsoleFactory();

        Builder builder = new Builder(
                factory,
                bookActions, orderActions, requestActions
        );

        builder.build();

        Navigator navigator = Navigator.getNavigator(builder.getRootMenu());
        MenuController controller = new MenuController(navigator, input);

        controller.start();
    }
}