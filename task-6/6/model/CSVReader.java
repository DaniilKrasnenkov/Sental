package model;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.BufferedReader;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

public class CSVReader implements ReaderFrom {
    private final Shop shop;
    private final WareHouse warehouse;

    public CSVReader(Shop shop, WareHouse warehouse) {
        this.shop = shop;
        this.warehouse = warehouse;
    }

    private record CsvRow(int lineNumber, String[] fields) {}

    private ArrayList<CsvRow> readRows(String filePath, int columns) throws IOException {
        ArrayList<CsvRow> rows = new ArrayList<>();
        ArrayList<Integer> ids = new ArrayList<>();
        int number = 0;
        try (BufferedReader reader = Files.newBufferedReader(Path.of(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                number++;
                if (number == 1 && line.startsWith("\uFEFF")) line = line.substring(1);
                if (line.isBlank()) continue;
                try {
                    String[] fields = parse(line, reader);
                    if (fields.length != columns) {
                        throw new IllegalArgumentException("Ожидалось полей: " + columns + ", получено: " + fields.length);
                    }
                    int id = positive(fields[0]);
                    if (ids.contains(id)) throw new IllegalArgumentException("Повтор ID " + id);
                    ids.add(id);
                    rows.add(new CsvRow(number, fields));
                    for (String value : fields) {
                        for (int i = 0; i < value.length(); i++) {
                            if (value.charAt(i) == '\n') number++;
                        }
                    }
                } catch (IllegalArgumentException e) {
                    throw rowError(number, e);
                }
            }
        }
        return rows;
    }

    private IOException rowError(int number, RuntimeException error) {
        return new IOException("Строка " + number + ". " + error.getMessage(), error);
    }

    private String[] parse(String line, BufferedReader reader) throws IOException {
        ArrayList<String> fields = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean quoted = false;
        boolean closed = false;
        for (int i = 0; ; i++) {
            if (i == line.length()) {
                if (!quoted) break;
                line = reader.readLine();
                if (line == null) throw new IllegalArgumentException("Не закрыты кавычки");
                field.append('\n');
                i = -1;
                continue;
            }
            char c = line.charAt(i);
            if (quoted) {
                if (c != '"') {
                    field.append(c);
                } else if (i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    field.append('"');
                    i++;
                } else {
                    quoted = false;
                    closed = true;
                }
            } else if (c == ';') {
                fields.add(field.toString());
                field.setLength(0);
                closed = false;
            } else if (closed) {
                throw new IllegalArgumentException("После кавычек нужен разделитель");
            } else if (c == '"') {
                if (field.length() != 0) throw new IllegalArgumentException("Лишняя кавычка");
                quoted = true;
            } else {
                field.append(c);
            }
        }
        fields.add(field.toString());
        return fields.toArray(new String[0]);
    }

    private int positive(String value) {
        int n = Integer.parseInt(value);
        if (n <= 0 || n == Integer.MAX_VALUE) throw new IllegalArgumentException("Недопустимый ID или количество: " + n);
        return n;
    }

    private boolean flag(String value) {
        if ("true".equalsIgnoreCase(value)) return true;
        if ("false".equalsIgnoreCase(value)) return false;
        throw new IllegalArgumentException("Ожидалось true или false, получено: " + value);
    }

    private Book findBook(int id) {
        for (Book b : warehouse.getBooks()) if (b.getid() == id) return b;
        throw new IllegalArgumentException("Не найдена книга с ID " + id);
    }

    public void readInBook(String filePath) throws IOException {
        ArrayList<CsvRow> rows = readRows(filePath, 8);
        // Сначала проверяем все записи. До второго прохода магазин не меняется.
        for (CsvRow row : rows) {
            try {
                importBook(row.fields(), false);
            } catch (DateTimeParseException | IllegalArgumentException e) {
                throw rowError(row.lineNumber(), e);
            }
        }
        for (CsvRow row : rows) {
            importBook(row.fields(), true);
        }
    }

    private void importBook(String[] fields, boolean apply) {
        int id = positive(fields[0]);
        if (fields[1].isBlank()) throw new IllegalArgumentException("Пустое название книги");
        int price = Integer.parseInt(fields[4]);
        if (price < 0) throw new IllegalArgumentException("Цена меньше нуля");
        LocalDate publication = LocalDate.parse(fields[5]);
        LocalDate receipt = LocalDate.parse(fields[6]);
        boolean available = flag(fields[7]);
        if (!apply) return;

        for (Book item : warehouse.getBooks()) {
            if (item.getid() == id) {
                item.setName(fields[1]);
                item.setAuthor(fields[2]);
                item.setDescription(fields[3]);
                item.setPrice(price);
                item.setDateOfPublication(publication);
                item.setDateOfReceipt(receipt);
                item.setStatus(available);
                return;
            }
        }
        warehouse.getBooks().add(new Book(id, fields[1], fields[2], fields[3], price, publication, receipt, available));
    }

    public void readInCustomer(String filePath) throws IOException {
        ArrayList<CsvRow> rows = readRows(filePath, 4);
        // Сначала проверяем все записи. До второго прохода магазин не меняется.
        for (CsvRow row : rows) {
            try {
                importCustomer(row.fields(), false);
            } catch (DateTimeParseException | IllegalArgumentException e) {
                throw rowError(row.lineNumber(), e);
            }
        }
        for (CsvRow row : rows) {
            importCustomer(row.fields(), true);
        }
    }

    private void importCustomer(String[] fields, boolean apply) {
        int id = positive(fields[0]);
        if (fields[1].isBlank()) throw new IllegalArgumentException("Пустое ФИО покупателя");
        if (!apply) return;

        for (Customer item : shop.getCustomers()) {
            if (item.getId() == id) {
                item.update(fields[1], fields[2], fields[3]);
                return;
            }
        }
        shop.getCustomers().add(new Customer(id, fields[1], fields[2], fields[3]));
    }

    public void readInRequest(String filePath) throws IOException {
        ArrayList<CsvRow> rows = readRows(filePath, 5);
        // Сначала проверяем все записи. До второго прохода магазин не меняется.
        for (CsvRow row : rows) {
            try {
                importRequest(row.fields(), false);
            } catch (DateTimeParseException | IllegalArgumentException e) {
                throw rowError(row.lineNumber(), e);
            }
        }
        for (CsvRow row : rows) {
            importRequest(row.fields(), true);
        }
    }

    private void importRequest(String[] fields, boolean apply) {
        int id = positive(fields[0]);
        Book book = findBook(positive(fields[1]));
        LocalDate date = LocalDate.parse(fields[2]);
        boolean closed = flag(fields[3]);
        int count = positive(fields[4]);
        for (Order order : shop.getOrders()) {
            if (order.hasRequest() && order.getRequest().getId() == id && order.getBook() != book) {
                throw new IllegalArgumentException("Книга запроса не совпадает с заказом " + order.getId());
            }
        }
        if (!apply) return;

        for (Request item : shop.getRequests()) {
            if (item.getId() == id) {
                item.setBook(book);
                item.setDate(date);
                item.setClosed(closed);
                item.setCount(count);
                return;
            }
        }
        shop.getRequests().add(new Request(id, book, date, closed, count));
    }

    private Customer findCustomer(int id) {
        for (Customer customer : shop.getCustomers()) {
            if (customer.getId() == id) return customer;
        }
        throw new IllegalArgumentException("Не найден покупатель с ID " + id);
    }

    private Request findRequest(int id) {
        for (Request r : shop.getRequests()) if (r.getId() == id) return r;
        throw new IllegalArgumentException("Не найден запрос с ID " + id);
    }

    public void readInOrder(String filePath) throws IOException {
        ArrayList<CsvRow> rows = readRows(filePath, 7);
        // Сначала проверяем все записи. До второго прохода магазин не меняется.
        for (CsvRow row : rows) {
            try {
                importOrder(row.fields(), false);
            } catch (DateTimeParseException | IllegalArgumentException e) {
                throw rowError(row.lineNumber(), e);
            }
        }
        for (CsvRow row : rows) {
            importOrder(row.fields(), true);
        }
    }

    private void importOrder(String[] fields, boolean apply) {
        int id = positive(fields[0]);
        OrderStatus status;
        try {
            status = OrderStatus.valueOf(fields[1]);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Неизвестный статус заказа: " + fields[1], e);
        }
        Book book = findBook(positive(fields[2]));
        LocalDate created = LocalDate.parse(fields[3]);
        LocalDate completed = fields[4].isEmpty() ? null : LocalDate.parse(fields[4]);
        if ((status == OrderStatus.NEW) != (completed == null)
                || (completed != null && completed.isBefore(created))) {
            throw new IllegalArgumentException("Проверьте статус и дату закрытия заказа");
        }
        int customerId = positive(fields[5]);
        Customer customer = findCustomer(customerId);
        Request request = fields[6].isEmpty() ? null : findRequest(positive(fields[6]));
        if (request != null && request.getBook() != book) {
            throw new IllegalArgumentException("Запрос относится к другой книге");
        }
        if (status == OrderStatus.COMPLETED && request != null && !request.isClosed()) {
            throw new IllegalArgumentException("Запрос выполненного заказа ещё открыт");
        }
        if (!apply) return;

        for (Order item : shop.getOrders()) {
            if (item.getId() == id) {
                item.setStatus(status);
                item.setBook(book);
                item.setDateOfOrder(created);
                item.setDateOfCompletion(completed);
                item.setCustomer(customer);
                item.setRequest(request);
                return;
            }
        }
        shop.getOrders().add(new Order(id, status, book, created, completed, customer, request));
    }
}
