package model;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;

public class CSVReader implements ReaderFrom {
    Shop shop;
    WareHouse wareHouse;

    public CSVReader(Shop shop, WareHouse wareHouse) {
        this.shop = shop;
        this.wareHouse = wareHouse;
    }

    public void readInBook(String filePath) throws IOException{
        File file = new File(filePath);
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean flag = false;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] fields = line.split(";", -1);
                int id = Integer.parseInt(fields[0]);
                String name = fields[1];
                String author = fields[2];
                String description = fields[3];
                int price = Integer.parseInt(fields[4]);
                LocalDate dateOfPublication = (fields[5].isEmpty() || fields[5].equals("null"))
                        ? null : LocalDate.parse(fields[5]);
                LocalDate dateOfReceipt = (fields[6].isEmpty() || fields[6].equals("null"))
                        ? null : LocalDate.parse(fields[6]);
                boolean status = Boolean.parseBoolean(fields[7]);

                for (Book b : wareHouse.getBooks()) {
                    if (b.getid() == id) {
                        b.setName(name);
                        b.setAuthor(author);
                        b.setDescription(description);
                        b.setPrice(price);
                        b.setDateOfPublication(dateOfPublication);
                        b.setDateOfReceipt(dateOfReceipt);
                        b.setStatus(status);
                        flag = true;
                        break;
                    }
                }
                if (flag == false) {
                    Book book = new Book(id, name, author, description, price, dateOfPublication, dateOfReceipt, status);
                    wareHouse.getBooks().add(book);
                }
                flag = false;
            }
        }
    }

    public void readInRequest(String filePath) throws IOException{
        File file = new File(filePath);
        try(BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean flag = false;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] fields = line.split(";", -1);
                int id = Integer.parseInt(fields[0]);
                int bookId = Integer.parseInt(fields[1]);
                LocalDate date = (fields[2].isEmpty() || fields[2].equals("null"))
                        ? null : LocalDate.parse(fields[2]);
                boolean closed = Boolean.parseBoolean(fields[3]);
                int count = Integer.parseInt(fields[4]);

                Book book = null;
                for (Book b : wareHouse.getBooks()) {
                    if (b.getid() == bookId) {
                        book = b;
                        break;
                    }
                }
                if (book == null) {
                    throw new RuntimeException("Книга с id " + bookId + " не найдена");
                }

                for (Request r : shop.getRequests()) {
                    if (r.getId() == id) {
                        r.setBook(book);
                        r.setDate(date);
                        r.setClosed(closed);
                        r.setCount(count);
                        flag = true;
                        break;
                    }
                }
                if (flag == false) {
                    Request request = new Request(id, book, date, closed, count);
                    shop.getRequests().add(request);
                }
                flag = false;
            }
        }
    }

    public void readInOrder(String filePath) throws IOException{
        File file = new File(filePath);
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean flag = false;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] fields = line.split(";", -1);
                int id = Integer.parseInt(fields[0]);
                OrderStatus status = OrderStatus.valueOf(fields[1]);
                int bookId = Integer.parseInt(fields[2]);
                LocalDate dateOfOrder = (fields[3].isEmpty() || fields[3].equals("null"))
                        ? null : LocalDate.parse(fields[3]);
                LocalDate dateOfCompletion = (fields[4].isEmpty() || fields[4].equals("null"))
                        ? null : LocalDate.parse(fields[4]);
                String customerName = fields[5];
                String customerPhone = fields[6];

                Book book = null;
                for (Book b : wareHouse.getBooks()) {
                    if (b.getid() == bookId) {
                        book = b;
                        break;
                    }
                }
                if (book == null) {
                    throw new RuntimeException("Книга с id " + bookId + " не найдена");
                }

                Request request = null;
                if (!fields[7].isEmpty() && !fields[7].equals("null")) {
                    int requestId = Integer.parseInt(fields[7]);
                    for (Request r : shop.getRequests()) {
                        if (r.getId() == requestId) {
                            request = r;
                            break;
                        }
                    }
                    if (request == null) {
                        throw new RuntimeException("Запрос с id " + requestId + " не найден");
                    }
                }

                Customer customer = new Customer(customerName, customerPhone);

                for (Order o : shop.getOrders()) {
                    if (o.getId() == id) {
                        o.setStatus(status);
                        o.setBook(book);
                        o.setDateOfOrder(dateOfOrder);
                        o.setDateOfCompletion(dateOfCompletion);
                        o.setCustomer(customer);
                        o.setRequest(request);
                        flag = true;
                        break;
                    }
                }
                if (flag == false) {
                    Order order = new Order(id, status, book, dateOfOrder, dateOfCompletion, customer, request);
                    shop.getOrders().add(order);
                }
                flag = false;
            }
        }
    }
}
