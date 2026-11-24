package model;

import java.time.LocalDate;

public class Request {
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
        this.id = this.nextid;
    }

    public Request(int id, Book book, LocalDate date, boolean closed, int count) {
        this.book = book;
        this.date = date;
        this.count = count;
        this.closed = closed;
        this.id = id;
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

    public void setId(int id) {
        this.id = id;
    }

    public void setClosed(boolean closed) {
        this.closed = closed;
    }

    public int getId() {
        return this.id;
    }
}