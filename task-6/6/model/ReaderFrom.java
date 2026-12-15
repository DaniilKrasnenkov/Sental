package model;

import java.io.IOException;

public interface ReaderFrom {
    void readInCustomer(String filePath) throws IOException;

    void readInOrder(String filePath) throws IOException;

    void readInRequest(String filePath) throws IOException;

    void readInBook(String filePath) throws IOException;
}
