package model;

import java.io.IOException;

public interface WriterFrom {
    void writeInCustomer(String filePath) throws IOException;

    void writeInOrder(String filePath) throws IOException;

    void writeInRequest(String filePath) throws IOException;

    void writeInBook(String filePath) throws IOException;
}
