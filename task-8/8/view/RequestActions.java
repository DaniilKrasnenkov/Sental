package view;

import di.Inject;

import model.ReaderFrom;
import model.Request;
import model.Shop;
import model.WriterFrom;

import java.io.IOException;

public class RequestActions {

    @Inject
    private Printer printer;
    @Inject
    private Shop shop;
    @Inject
    private ConsoleInput input;
    @Inject
    private ReaderFrom reader;
    @Inject
    private WriterFrom writer;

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
            printer.message("Запросы экспортированы");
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
            printer.message("Запросы импортированы");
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
