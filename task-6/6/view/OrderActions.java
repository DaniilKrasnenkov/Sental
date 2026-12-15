package view;

import model.Customer;
import model.Order;
import model.OrderStatus;
import model.ReaderFrom;
import model.Shop;
import model.WriterFrom;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class OrderActions {

    private final Shop shop;
    private final ConsoleInput input;
    private final Printer printer;
    private final ReaderFrom reader;
    private final WriterFrom writer;

    public OrderActions(
            Shop shop,
            ConsoleInput input,
            Printer printer,
            ReaderFrom reader,
            WriterFrom writer
    ) {
        this.shop = shop;
        this.input = input;
        this.printer = printer;
        this.reader = reader;
        this.writer = writer;
    }

    public void createOrder() {
        String bookName = input.readRequiredLine("Название книги: ");
        String fullName = input.readRequiredLine("ФИО покупателя: ");
        String address = input.readRequiredLine("Адрес покупателя: ");
        String phone = input.readRequiredLine("Телефон покупателя: ");

        Customer customer = new Customer(fullName, address, phone);
        Order order = shop.createOrder(bookName, customer);

        if (order.hasRequest()) {
            printer.message(
                    "Заказ создан. Книга отсутствует, поэтому оформлен запрос."
            );
        } else {
            printer.message("Заказ создан.");
        }
    }

    private Order selectOrder() {
        ArrayList<Order> orders = shop.getOrders();

        if (orders.isEmpty()) {
            printer.message("Заказов пока нет.");
            return null;
        }

        printer.printOrders(orders);
        int number = input.readInt("Номер заказа из списка: ");

        if (number < 1 || number > orders.size()) {
            throw new IllegalArgumentException("Такого номера заказа нет.");
        }

        return orders.get(number - 1);
    }

    public void cancelOrder() {
        Order order = selectOrder();

        if (order == null) {
            return;
        }

        if (!shop.cancelOrder(order)) {
            throw new IllegalStateException(
                    "Отменить можно только новый заказ."
            );
        }

        printer.message("Заказ отменён.");
    }

    public void changeOrderStatus() {
        Order order = selectOrder();

        if (order == null) {
            return;
        }

        int choice = input.readInt(
                "Новый статус: 1 — выполнен, 2 — отменён: "
        );

        OrderStatus status;

        switch (choice) {
            case 1:
                status = OrderStatus.COMPLETED;
                break;
            case 2:
                status = OrderStatus.CANCELED;
                break;
            default:
                throw new IllegalArgumentException("Такого статуса нет.");
        }

        if (!shop.changeStatus(order, status)) {
            throw new IllegalStateException(
                    "Статус изменить нельзя: заказ уже закрыт "
                            + "либо книга или запрос ещё не готовы."
            );
        }

        printer.message("Статус заказа изменён.");
    }

    public void showDetails() {
        Order order = selectOrder();

        if (order != null) {
            printer.printOrderDetails(order);
        }
    }

    public void showPeriodStats() {
        LocalDate from = input.readDate("Начальная дата (ГГГГ-ММ-ДД): ");
        LocalDate to = input.readDate("Конечная дата (ГГГГ-ММ-ДД): ");

        if (from.isAfter(to)) {
            throw new IllegalArgumentException(
                    "Начальная дата не может быть позже конечной."
            );
        }

        int choice = input.readInt(
                "Сортировка: 1 — по дате, 2 — по цене: "
        );

        if (choice != 1 && choice != 2) {
            throw new IllegalArgumentException("Такого варианта сортировки нет.");
        }

        printer.message("Выполнено заказов: " + shop.countOrders(from, to));
        printer.message("Заработано: " + shop.fullPrice(from, to));

        if (choice == 1) {
            printer.printOrders(shop.CompletedOrderSortByData(from, to));
        } else {
            printer.printOrders(shop.CompletedOrderSortByPrice(from, to));
        }
    }

    public void exportCustomers() {
        String path = input.readRequiredLine("Путь к CSV-файлу: ");

        try {
            writer.writeInCustomer(path);
            printer.message("Покупатели экспортированы.");
        } catch (IOException e) {
            throw new IllegalStateException(
                    "Не удалось записать файл покупателей: " + e.getMessage(), e
            );
        }
    }

    public void importCustomers() {
        String path = input.readRequiredLine("Путь к CSV-файлу: ");

        try {
            reader.readInCustomer(path);
            printer.message("Покупатели импортированы.");
        } catch (IOException e) {
            throw new IllegalStateException(
                    "Не удалось прочитать файл покупателей: " + e.getMessage(), e
            );
        }
    }

    public void exportOrders() {
        String path = input.readRequiredLine("Путь к CSV-файлу: ");

        try {
            writer.writeInOrder(path);
            printer.message("Заказы экспортированы.");
        } catch (IOException e) {
            throw new IllegalStateException(
                    "Не удалось записать файл заказов: " + e.getMessage(), e
            );
        }
    }

    public void importOrders() {
        String path = input.readRequiredLine("Путь к CSV-файлу: ");

        try {
            reader.readInOrder(path);
            printer.message("Заказы импортированы.");
        } catch (IOException e) {
            throw new IllegalStateException(
                    "Не удалось прочитать файл заказов: " + e.getMessage(), e
            );
        }
    }

    public void sortedOrderStatus() {
        printer.printOrders(shop.sortedOrderStatus());
    }

    public void sortedOrderData() {
        printer.printOrders(shop.sortedOrderData());
    }

    public void sortedOrderPrice() {
        printer.printOrders(shop.sortedOrderPrice());
    }
}
