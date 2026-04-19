package org.example.service.transfer;

import org.example.service.DataTransferService;

import java.io.IOException;
import java.util.EnumMap;
import java.util.Map;

public class DataTransferFacade {
    private final Map<DataFormat, DataTransferService> services;

    public DataTransferFacade(
            DataTransferService jsonService,
            DataTransferService yamlService,
            DataTransferService csvService) {
        this.services = new EnumMap<>(DataFormat.class);
        services.put(DataFormat.JSON, jsonService);
        services.put(DataFormat.YAML, yamlService);
        services.put(DataFormat.CSV, csvService);
    }

    public void exportData(String directoryPath, DataFormat format) throws IOException {
        service(format).exportData(directoryPath);
    }

    public void importData(String directoryPath, DataFormat format) throws IOException {
        service(format).importData(directoryPath);
    }

    private DataTransferService service(DataFormat format) {
        DataTransferService service = services.get(format);
        if (service == null) {
            throw new IllegalArgumentException("Неподдерживаемый формат: " + format);
        }
        return service;
    }
}
