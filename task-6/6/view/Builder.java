package view;


public class Builder {

    private final UIFactory factory;

    private final BookActions bookActions;
    private final OrderActions orderActions;
    private final RequestActions requestActions;

    private Menu rootMenu;

    public Builder(
            UIFactory factory,
            BookActions bookActions,
            OrderActions orderActions,
            RequestActions requestActions
    ) {
        this.factory = factory;
        this.bookActions = bookActions;
        this.orderActions = orderActions;
        this.requestActions = requestActions;
    }

    public Menu getRootMenu() {
        return rootMenu;
    }

    private void addItem(Menu menu, String title, IAction action) {
        menu.getMenuitems().add(factory.createMenuItem(action, title));
    }

    public void build() {
        Menu mainMenu = factory.createMenu("Главное меню");
        Menu orderMenu = factory.createMenu("Заказы");
        Menu listOrderMenu = factory.createMenu("Список заказов");
        Menu requestMenu = factory.createMenu("Запросы");
        Menu listRequestMenu = factory.createMenu("Список запросов");
        Menu warehouseMenu = factory.createMenu("Склад");
        Menu listBookMenu = factory.createMenu("Список книг");
        Menu oldBookMenu = factory.createMenu("Залежавшиеся книги");

        rootMenu = mainMenu;
        Navigator navigator = Navigator.getNavigator(mainMenu);

        addItem(mainMenu, "Заказы",
                () -> navigator.navigate(orderMenu));
        addItem(mainMenu, "Запросы",
                () -> navigator.navigate(requestMenu));
        addItem(mainMenu, "Склад",
                () -> navigator.navigate(warehouseMenu));

        addItem(orderMenu, "Список заказов",
                () -> navigator.navigate(listOrderMenu));
        addItem(orderMenu, "Создать заказ",
                orderActions::createOrder);
        addItem(orderMenu, "Отменить заказ",
                orderActions::cancelOrder);
        addItem(orderMenu, "Сменить статус заказа",
                orderActions::changeOrderStatus);
        addItem(orderMenu, "Детали заказа",
                orderActions::showDetails);
        addItem(orderMenu, "Статистика за период",
                orderActions::showPeriodStats);
        addItem(orderMenu, "Экспорт заказов в CSV",
                orderActions::exportOrders);
        addItem(orderMenu, "Импорт заказов из CSV",
                orderActions::importOrders);
        addItem(orderMenu, "Экспорт покупателей в CSV",
                orderActions::exportCustomers);
        addItem(orderMenu, "Импорт покупателей из CSV",
                orderActions::importCustomers);
        addItem(orderMenu, "Назад",
                () -> navigator.navigate(mainMenu));

        addItem(listOrderMenu, "По статусу",
                orderActions::sortedOrderStatus);
        addItem(listOrderMenu, "По дате исполнения",
                orderActions::sortedOrderData);
        addItem(listOrderMenu, "По цене",
                orderActions::sortedOrderPrice);
        addItem(listOrderMenu, "Назад",
                () -> navigator.navigate(orderMenu));

        addItem(requestMenu, "Список запросов",
                () -> navigator.navigate(listRequestMenu));
        addItem(requestMenu, "Оставить запрос на книгу",
                requestActions::leaveRequest);
        addItem(requestMenu, "Экспорт запросов в CSV",
                requestActions::exportRequests);
        addItem(requestMenu, "Импорт запросов из CSV",
                requestActions::importRequests);
        addItem(requestMenu, "Назад",
                () -> navigator.navigate(mainMenu));

        addItem(listRequestMenu, "По количеству",
                requestActions::sortRequestsByCount);
        addItem(listRequestMenu, "По алфавиту",
                requestActions::sortRequestsByAlphabet);
        addItem(listRequestMenu, "Назад",
                () -> navigator.navigate(requestMenu));

        addItem(warehouseMenu, "Список книг",
                () -> navigator.navigate(listBookMenu));
        addItem(warehouseMenu, "Залежавшиеся книги",
                () -> navigator.navigate(oldBookMenu));
        addItem(warehouseMenu, "Добавить книгу",
                bookActions::addBook);
        addItem(warehouseMenu, "Списать книгу",
                bookActions::writeOffBook);
        addItem(warehouseMenu, "Найти книгу и посмотреть всё о ней",
                bookActions::showDetails);
        addItem(warehouseMenu, "Экспорт книг в CSV",
                bookActions::exportBooks);
        addItem(warehouseMenu, "Импорт книг из CSV",
                bookActions::importBooks);
        addItem(warehouseMenu, "Назад",
                () -> navigator.navigate(mainMenu));

        addItem(listBookMenu, "По алфавиту",
                bookActions::sortedName);
        addItem(listBookMenu, "По дате издания",
                bookActions::sortedData);
        addItem(listBookMenu, "По цене",
                bookActions::sortedPrice);
        addItem(listBookMenu, "По наличию",
                bookActions::sortedStatus);
        addItem(listBookMenu, "Назад",
                () -> navigator.navigate(warehouseMenu));

        addItem(oldBookMenu, "По дате поступления",
                bookActions::oldBookByData);
        addItem(oldBookMenu, "По цене",
                bookActions::oldBookByPrice);
        addItem(oldBookMenu, "Назад",
                () -> navigator.navigate(warehouseMenu));
    }
}