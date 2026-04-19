package org.example.service.transfer;

import org.example.service.DataTransferService;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class DataTransferFacadeTest {
    @Test
    void delegatesExportToRequestedFormat() throws IOException {
        DataTransferService json = mock(DataTransferService.class);
        DataTransferService yaml = mock(DataTransferService.class);
        DataTransferService csv = mock(DataTransferService.class);
        DataTransferFacade facade = new DataTransferFacade(json, yaml, csv);

        facade.exportData("./out", DataFormat.YAML);

        verify(yaml).exportData("./out");
    }
}
