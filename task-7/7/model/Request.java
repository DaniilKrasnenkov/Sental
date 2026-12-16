package model;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

import java.time.LocalDate;

public class Request implements Serializable {
    private static final long serialVersionUID = 1L;

    private static int nextid=1;
    private int id;
    private Book book;
    private LocalDate date;
    private boolean closed;
    int count;

    public Request(Book book) {
        this.book = book;
        this.date = LocalDate.now();
        this.count=1;
        this.id = nextid++;
    }

    public Request(int id, Book book, LocalDate date, boolean closed, int count) {
        this.book = book;
        this.date = date;
        this.count = count;
        this.closed = closed;
        this.id = id;
        nextid = Math.max(nextid, id + 1);
    }

    public Book getBook() { return book; }
    public LocalDate getDate() { return date; }
    public boolean isClosed() { return closed; }
    public void close() { closed = true; }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public void inc(){
        count++;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }


    public void setClosed(boolean closed) {
        this.closed = closed;
    }

    public int getId() {
        return this.id;
    }

    private void readObject(ObjectInputStream input) throws IOException, ClassNotFoundException {
        input.defaultReadObject();
        nextid = Math.max(nextid, id + 1);
    }

}