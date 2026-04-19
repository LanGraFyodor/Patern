package org.example.command;

import org.example.service.transfer.DataFormat;
import org.example.service.transfer.DataTransferFacade;

import java.io.IOException;

public class ExportDataCommand implements Command<Void> {
    private final DataTransferFacade dataTransferFacade;
    private final String directoryPath;
    private final DataFormat format;

    public ExportDataCommand(DataTransferFacade dataTransferFacade, String directoryPath, DataFormat format) {
        this.dataTransferFacade = dataTransferFacade;
        this.directoryPath = directoryPath;
        this.format = format;
    }

    @Override
    public Void execute() {
        try {
            dataTransferFacade.exportData(directoryPath, format);
            return null;
        } catch (IOException e) {
            throw new IllegalStateException("Не удалось экспортировать данные", e);
        }
    }
}
