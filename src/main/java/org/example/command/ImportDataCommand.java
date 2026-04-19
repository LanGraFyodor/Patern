package org.example.command;

import org.example.service.transfer.DataFormat;
import org.example.service.transfer.DataTransferFacade;

import java.io.IOException;

public class ImportDataCommand implements Command<Void> {
    private final DataTransferFacade dataTransferFacade;
    private final String directoryPath;
    private final DataFormat format;

    public ImportDataCommand(DataTransferFacade dataTransferFacade, String directoryPath, DataFormat format) {
        this.dataTransferFacade = dataTransferFacade;
        this.directoryPath = directoryPath;
        this.format = format;
    }

    @Override
    public Void execute() {
        try {
            dataTransferFacade.importData(directoryPath, format);
            return null;
        } catch (IOException e) {
            throw new IllegalStateException("Не удалось импортировать данные", e);
        }
    }
}
