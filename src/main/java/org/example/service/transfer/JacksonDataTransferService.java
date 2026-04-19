package org.example.service.transfer;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.example.domain.BankAccount;
import org.example.domain.Category;
import org.example.domain.Operation;
import org.example.repository.Repository;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

public abstract class JacksonDataTransferService extends AbstractDataTransferService {
    private final ObjectMapper objectMapper;
    private final String extension;

    protected JacksonDataTransferService(
            Repository<BankAccount, UUID> accountRepository,
            Repository<Category, UUID> categoryRepository,
            Repository<Operation, UUID> operationRepository,
            JsonFactory jsonFactory,
            String extension) {
        super(accountRepository, categoryRepository, operationRepository);
        this.objectMapper = new ObjectMapper(jsonFactory);
        this.objectMapper.registerModule(new JavaTimeModule());
        this.extension = extension;
    }

    @Override
    protected String extension() {
        return extension;
    }

    @Override
    protected void writeAccounts(File file, List<BankAccount> values) throws IOException {
        objectMapper.writeValue(file, values);
    }

    @Override
    protected void writeCategories(File file, List<Category> values) throws IOException {
        objectMapper.writeValue(file, values);
    }

    @Override
    protected void writeOperations(File file, List<Operation> values) throws IOException {
        objectMapper.writeValue(file, values);
    }

    @Override
    protected List<BankAccount> readAccounts(File file) throws IOException {
        return objectMapper.readValue(file, new TypeReference<List<BankAccount>>() {
        });
    }

    @Override
    protected List<Category> readCategories(File file) throws IOException {
        return objectMapper.readValue(file, new TypeReference<List<Category>>() {
        });
    }

    @Override
    protected List<Operation> readOperations(File file) throws IOException {
        return objectMapper.readValue(file, new TypeReference<List<Operation>>() {
        });
    }
}
