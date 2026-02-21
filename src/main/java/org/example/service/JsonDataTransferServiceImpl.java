package org.example.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.google.inject.Inject;
import org.example.domain.BankAccount;
import org.example.domain.Category;
import org.example.domain.Operation;
import org.example.repository.Repository;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

public class JsonDataTransferServiceImpl implements DataTransferService {

    private final Repository<BankAccount, UUID> accountRepository;
    private final Repository<Category, UUID> categoryRepository;
    private final Repository<Operation, UUID> operationRepository;
    private final ObjectMapper objectMapper;

    @Inject
    public JsonDataTransferServiceImpl(
            Repository<BankAccount, UUID> accountRepository,
            Repository<Category, UUID> categoryRepository,
            Repository<Operation, UUID> operationRepository) {
        this.accountRepository = accountRepository;
        this.categoryRepository = categoryRepository;
        this.operationRepository = operationRepository;

        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
    }

    @Override
    public void exportData(String directoryPath) throws IOException {
        File dir = new File(directoryPath);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        objectMapper.writeValue(new File(dir, "accounts.json"), accountRepository.findAll());
        objectMapper.writeValue(new File(dir, "categories.json"), categoryRepository.findAll());
        objectMapper.writeValue(new File(dir, "operations.json"), operationRepository.findAll());
    }

    @Override
    public void importData(String directoryPath) throws IOException {
        File dir = new File(directoryPath);
        if (!dir.exists() || !dir.isDirectory()) {
            throw new IllegalArgumentException("Directory does not exist");
        }

        File accountsFile = new File(dir, "accounts.json");
        if (accountsFile.exists()) {
            List<BankAccount> accounts = objectMapper.readValue(accountsFile, new TypeReference<List<BankAccount>>() {
            });
            accountRepository.deleteAll();
            accounts.forEach(accountRepository::save);
        }

        File categoriesFile = new File(dir, "categories.json");
        if (categoriesFile.exists()) {
            List<Category> categories = objectMapper.readValue(categoriesFile, new TypeReference<List<Category>>() {
            });
            categoryRepository.deleteAll();
            categories.forEach(categoryRepository::save);
        }

        File operationsFile = new File(dir, "operations.json");
        if (operationsFile.exists()) {
            List<Operation> operations = objectMapper.readValue(operationsFile, new TypeReference<List<Operation>>() {
            });
            operationRepository.deleteAll();
            operations.forEach(operationRepository::save);
        }
    }
}
