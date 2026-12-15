package view;

import model.Book;
import model.ReaderFrom;
import model.Shop;
import model.WareHouse;
import model.WriterFrom;

import java.io.IOException;
import java.time.LocalDate;

public class BookActions {

    private final Shop shop;
    private final WareHouse warehouse;
    private final ConsoleInput input;
    private final Printer printer;
    private final ReaderFrom reader;
    private final WriterFrom writer;

    public BookActions(
            Shop shop,
            WareHouse warehouse,
            ConsoleInput input,
            Printer printer,
            ReaderFrom reader,
            WriterFrom writer
    ) {
        this.shop = shop;
        this.warehouse = warehouse;
        this.input = input;
        this.printer = printer;
        this.reader = reader;
        this.writer = writer;
    }

    public void addBook() {
        String name = input.readRequiredLine("Название книги: ");
        Book existing = warehouse.searchBook(name);

        if (existing != null) {
            shop.addBookInShop(existing);
            printer.message("Книга снова в наличии");
            return;
        }

        String author = input.readRequiredLine("Автор: ");
        String description = input.readRequiredLine("Описание: ");
        int price = input.readInt("Цена: ");

        if (price < 0) {
            throw new IllegalArgumentException(
                    "Цена не может быть отрицательной"
            );
        }

        LocalDate publicationDate =
                input.readDate("Дата издания гггг-мм-дд: ");

        Book book = new Book(name, true);
        book.setAuthor(author);
        book.setDescription(description);
        book.setPrice(price);
        book.setDateOfPublication(publicationDate);

        shop.addBookInShop(book);
        printer.message("Книга добавлена на склад");
    }

    public void writeOffBook() {
        String name = input.readRequiredLine("Название книги для списания: ");

        if (!warehouse.writeOffBook(name)) {
            throw new IllegalStateException(
                    "Книга не найдена или уже отсутствует"
            );
        }

        printer.message("Книга списана");
    }

    public void showDetails() {
        String name = input.readRequiredLine("Название книги: ");
        Book book = warehouse.searchBook(name);

        if (book == null) {
            throw new IllegalArgumentException("Книга не найдена");
        }

        printer.printBookDetails(book);
    }

    public void exportBooks() {
        String path = input.readRequiredLine("Путь к CSV-файлу: ");

        try {
            writer.writeInBook(path);
            printer.message("Книги экспортированы");
        } catch (IOException e) {
            throw new IllegalStateException(
                    "Не удалось записать файл книг: " + e.getMessage(), e
            );
        }
    }

    public void importBooks() {
        String path = input.readRequiredLine("Путь к CSV-файлу: ");

        try {
            reader.readInBook(path);
            printer.message("Книги импортированы");
        } catch (IOException e) {
            throw new IllegalStateException(
                    "Не удалось прочитать файл книг: " + e.getMessage(), e
            );
        }
    }

    public void sortedName() {
        printer.printBooks(warehouse.sortedName());
    }

    public void sortedData() {
        printer.printBooks(warehouse.sortedData());
    }

    public void sortedPrice() {
        printer.printBooks(warehouse.sortedPrice());
    }

    public void sortedStatus() {
        printer.printBooks(warehouse.sortedStatus());
    }

    public void oldBookByData() {
        printer.printBooks(warehouse.oldBookByData());
    }

    public void oldBookByPrice() {
        printer.printBooks(warehouse.oldBookByPrice());
    }
}
