package model;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.BufferedWriter;
import java.util.StringJoiner;

public class CSVWriter implements WriterFrom {
    private final Shop shop;
    private final WareHouse warehouse;

    public CSVWriter(Shop shop, WareHouse warehouse) {
        this.shop = shop;
        this.warehouse = warehouse;
    }

    private void writeRow(BufferedWriter writer, Object... fields) throws IOException {
        StringJoiner row = new StringJoiner(";");
        for (Object field : fields) {
            String value = field == null ? "" : field.toString();
            if (value.contains(";") || value.contains("\"") || value.contains("\n") || value.contains("\r")) {
                value = "\"" + value.replace("\"", "\"\"") + "\"";
            }
            row.add(value);
        }
        writer.write(row.toString());
        writer.newLine();
    }

    public void writeInBook(String filePath) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(Path.of(filePath))) {
            for (Book b : warehouse.getBooks()) {
                writeRow(writer, b.getid(), b.getName(), b.getAuthor(), b.getDescription(),
                        b.getPrice(), b.getDateOfPublication(), b.getDateOfReceipt(), b.isStatus());
            }
        }
    }

    public void writeInCustomer(String filePath) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(Path.of(filePath))) {
            for (Customer c : shop.getCustomers()) {
                writeRow(writer, c.getId(), c.getFullname(), c.getAddress(), c.getPhone());
            }
        }
    }

    public void writeInRequest(String filePath) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(Path.of(filePath))) {
            for (Request r : shop.getRequests()) {
                writeRow(writer, r.getId(), r.getBook().getid(), r.getDate(), r.isClosed(), r.getCount());
            }
        }
    }

    public void writeInOrder(String filePath) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(Path.of(filePath))) {
            for (Order o : shop.getOrders()) {
                writeRow(writer, o.getId(), o.getStatus(), o.getBook().getid(), o.getDateOfOrder(),
                        o.getDateOfCompletion(), o.getCustomer().getId(),
                        o.hasRequest() ? o.getRequest().getId() : null);
            }
        }
    }
}
