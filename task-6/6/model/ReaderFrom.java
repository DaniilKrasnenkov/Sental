package model;

import java.io.IOException;

public interface ReaderFrom {
    void readInOrder(String filePath) throws IOException;

    void readInRequest(String filePath) throws IOException;

    void readInBook(String filePath) throws IOException;
}
