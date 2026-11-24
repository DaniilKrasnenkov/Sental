package model;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;

public class CSVWriter implements WriterFrom{
    Shop shop;
    WareHouse wareHouse;

    public CSVWriter(Shop shop, WareHouse wareHouse) {
        this.shop = shop;
        this.wareHouse = wareHouse;
    }

    public void writeInRequest(String s) throws IOException{
        File file1 = new File(s);
        try (Writer writer = new FileWriter(file1, false)){
            for (Request r : shop.getRequests()){
                writer.write(r.getId() + ";" + r.getBook().getid() + ";" + r.getDate() + ";" + r.isClosed() + ";" + r.getCount() + "\n");
            }
        }
    }

    public void writeInOrder(String s) throws IOException{
        File file1 = new File(s);
        try (Writer writer = new FileWriter(file1, false)){
            for (Order o : shop.getOrders()){
                String requestId = (o.getRequest() != null) ? String.valueOf(o.getRequest().getId()) : "";
                writer.write(o.getId() + ";" + o.getStatus() + ";" + o.getBook().getid() + ";" + o.getDateOfOrder() + ";" + o.getDateOfCompletion() + ";" + o.getCustomer().getFullname() + ";" + o.getCustomer().getPhone() + ";" + requestId + "\n");
            }
        }
    }

    public void writeInBook(String s) throws IOException{
        File file1 = new File(s);
        try (Writer writer = new FileWriter(file1, false)){
            for (Book b:wareHouse.getBooks()){
                writer.write(b.getid() + ";" + b.getName() + ";" + b.getAuthor() + ";" + b.getDateOfPublication() + ";" + b.getDateOfReceipt() + ";" + b.getPrice() + "\n");
            }
        }
    }
}
