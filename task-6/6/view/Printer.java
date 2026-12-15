package view;

import model.Book;
import model.Order;
import model.Request;

import java.util.List;

public class Printer {

    public void message(String text) {
        System.out.println(text);
    }

    public void printBooks(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("Книги не найдены.");
            return;
        }

        for (Book book : books) {
            System.out.println(
                    "ID: " + book.getid() + " | Книга: " + book.getName() + " | Автор: " + book.getAuthor() + " | Цена: " + book.getPrice() + " | Издана: " + book.getDateOfPublication() + " | Поступила: " + book.getDateOfReceipt() + " | В наличии: " + (book.isStatus() ? "Да" : "Нет")
            );
        }
    }

    public void printOrders(List<Order> orders) {
        if (orders.isEmpty()) {
            System.out.println("Список заказов пуст.");
            return;
        }

        int number = 1;

        for (Order order : orders) {
            System.out.println(
                    number++ + ". ID: " + order.getId() + " | Книга: " + order.getBook().getName() + " | Цена: " + order.getBook().getPrice() + " | Статус: " + order.getStatus() + " | Создан: " + order.getDateOfOrder() + " | Выполнен: " + order.getDateOfCompletion() + " | Покупатель: " + order.getCustomer().getFullname()
            );
        }
    }

    public void printRequests(List<Request> requests) {
        if (requests.isEmpty()) {
            System.out.println("Список запросов пуст.");
            return;
        }

        for (Request request : requests) {
            System.out.println(
                    "ID: " + request.getId() + " | Книга: " + request.getBook().getName() + " | Количество: " + request.getCount() + " | Статус: " + (request.isClosed() ? "Закрыт" : "Открыт")
            );
        }
    }

    public void printBookDetails(Book book) {
        System.out.println("ID: " + book.getid());
        System.out.println("Название: " + book.getName());
        System.out.println("Автор: " + book.getAuthor());
        System.out.println("Описание: " + book.getDescription());
        System.out.println("Цена: " + book.getPrice());
        System.out.println("Дата издания: " + book.getDateOfPublication());
        System.out.println("Дата поступления: " + book.getDateOfReceipt());
        System.out.println("Статус: " + (book.isStatus() ? "В наличии" : "Отсутствует"));
    }

    public void printOrderDetails(Order order) {
        System.out.println("ID заказа: " + order.getId());
        System.out.println("Книга: " + order.getBook().getName());
        System.out.println("Автор: " + order.getBook().getAuthor());
        System.out.println("Цена: " + order.getBook().getPrice());
        System.out.println("Покупатель: " + order.getCustomer().getFullname());
        System.out.println("Адрес: " + order.getCustomer().getAddress());
        System.out.println("Телефон: " + order.getCustomer().getPhone());
        System.out.println("Статус: " + order.getStatus());
        System.out.println("Дата создания: " + order.getDateOfOrder());
        System.out.println("Дата выполнения: " + order.getDateOfCompletion());
    }
}
