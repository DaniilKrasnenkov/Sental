package model;

import java.io.Serializable;

import java.time.LocalDate;
import java.util.ArrayList;

public class WareHouse implements Serializable {
    private static final long serialVersionUID = 1L;

    private ArrayList<Book> books;
    private transient int staleMonths = 6;

    public void setStaleMonths(int staleMonths) {
        this.staleMonths = staleMonths;
    }

    public WareHouse(ArrayList<Book> books) {
        this.books = books;
    }

    public ArrayList<Book> getBooks() {
        return books;
    }

    public void setBooks(ArrayList<Book> books) {
        this.books = books;
    }

    public void addBook(Book a) {
        if (a==null){
            throw new IllegalArgumentException("Неправильно введена книга");
        }
        books.add(a);
        a.setStatus(true);
        a.setDateOfReceipt(LocalDate.now());
    }

    public boolean writeOffBook(String name) {
        if (name == null || name.isBlank()){
            throw new IllegalArgumentException("Неправильно введено название");
        }
        Book b = searchBook(name);
        if (b != null && b.isStatus()) {
            b.setStatus(false);
            return true;
        }

        return false;
    }

    public void writeOffBook(Book a) {
        if (a==null){
            throw new IllegalArgumentException("Неправильно введена книга");
        }
        for (Book b : books) {
            if (b == a) {
                a.setStatus(false);
            }
        }
    }

    public Book searchBook(String name) {
        for (Book b : books) {
            if (b.getName().equalsIgnoreCase(name)) {
                return b;
            }
        }
        return null;
    }

    public ArrayList<Book> sortedData() {
        ArrayList<Book> copy = new ArrayList<>(books);
        copy.sort(new SortByDataOfPublication());
        return copy;
    }

    public ArrayList<Book> sortedName() {
        ArrayList<Book> copy = new ArrayList<>(books);
        copy.sort(new SortByName());
        return copy;
    }

    public ArrayList<Book> sortedPrice() {
        ArrayList<Book> copy = new ArrayList<>(books);
        copy.sort(new SortByPrice());
        return copy;
    }

    public ArrayList<Book> sortedStatus() {
        ArrayList<Book> copy = new ArrayList<>(books);
        copy.sort(new SortByStatus());
        return copy;
    }

    public ArrayList<Book> oldBookByPrice() {
        ArrayList<Book> result = new ArrayList<>();
        LocalDate cutoff = LocalDate.now().minusMonths(staleMonths);
        for (Book book : books) {
            if (book.getDateOfReceipt() != null
                    && book.getDateOfReceipt().isBefore(cutoff)
                    && book.isStatus()) {
                result.add(book);
            }
        }
        result.sort(new SortByPrice());
        return result;
    }

    public ArrayList<Book> oldBookByData() {
        ArrayList<Book> result = new ArrayList<>();
        LocalDate cutoff = LocalDate.now().minusMonths(staleMonths);
        for (Book book : books) {
            if (book.getDateOfReceipt() != null
                    && book.getDateOfReceipt().isBefore(cutoff)
                    && book.isStatus()) {
                result.add(book);
            }
        }
        result.sort(new SortByDataOfReceipt());
        return result;
    }
}
