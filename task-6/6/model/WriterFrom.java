package model;

import java.io.File;

public interface WriterFrom {
    void writeInOrder(String filePath);

    void writeInRequest(String filePath);

    void writeInBook(String filePath);
}
