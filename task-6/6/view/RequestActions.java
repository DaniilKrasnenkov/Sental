package view;

import model.ReaderFrom;
import model.Request;
import model.Shop;
import model.WriterFrom;

import java.io.IOException;

public class RequestActions {

    private final Printer printer;
    private final Shop shop;
    private final ConsoleInput input;
    private final ReaderFrom reader;
    private final WriterFrom writer;

    public RequestActions(
            Shop shop,
            ConsoleInput input,
            Printer printer,
            ReaderFrom reader,
            WriterFrom writer
    ) {
        this.shop = shop;
        this.printer = printer;
        this.input = input;
        this.reader = reader;
        this.writer = writer;
    }

    public void leaveRequest() {
        String name = input.readRequiredLine("Название книги: ");

        Request request = shop.leaveRequest(name);

        printer.message(
                "Запрос оформлен. Количество запросов на книгу: "
                        + request.getCount()
        );
    }

    public void exportRequests() {
        String path = input.readRequiredLine("Путь к CSV-файлу: ");

        try {
            writer.writeInRequest(path);
            printer.message("Запросы экспортированы.");
        } catch (IOException e) {
            throw new IllegalStateException(
                    "Не удалось записать файл запросов: " + e.getMessage(), e
            );
        }
    }

    public void importRequests() {
        String path = input.readRequiredLine("Путь к CSV-файлу: ");

        try {
            reader.readInRequest(path);
            printer.message("Запросы импортированы.");
        } catch (IOException e) {
            throw new IllegalStateException(
                    "Не удалось прочитать файл запросов: " + e.getMessage(), e
            );
        }
    }

    public void sortRequestsByCount() {
        printer.printRequests(shop.sortRequestsByCount());
    }

    public void sortRequestsByAlphabet() {
        printer.printRequests(shop.sortRequestsByAlphabet());
    }
}
