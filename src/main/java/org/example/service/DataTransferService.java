package org.example.service;

import java.io.IOException;

public interface DataTransferService {
    void exportData(String directoryPath) throws IOException;

    void importData(String directoryPath) throws IOException;
}
