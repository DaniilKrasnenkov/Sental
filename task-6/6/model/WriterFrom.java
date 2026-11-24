package model;

import java.io.File;
import java.io.IOException;

public interface WriterFrom {
    void writeInOrder(String filePath) throws IOException;

    void writeInRequest(String filePath) throws IOException;

    void writeInBook(String filePath) throws IOException;
}
