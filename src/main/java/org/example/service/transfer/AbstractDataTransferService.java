package org.example.service.transfer;

import org.example.domain.BankAccount;
import org.example.domain.Category;
import org.example.domain.Operation;
import org.example.repository.Repository;
import org.example.service.DataTransferService;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

public abstract class AbstractDataTransferService implements DataTransferService {
    protected final Repository<BankAccount, UUID> accountRepository;
    protected final Repository<Category, UUID> categoryRepository;
    protected final Repository<Operation, UUID> operationRepository;

    protected AbstractDataTransferService(
            Repository<BankAccount, UUID> accountRepository,
            Repository<Category, UUID> categoryRepository,
            Repository<Operation, UUID> operationRepository) {
        this.accountRepository = accountRepository;
        this.categoryRepository = categoryRepository;
        this.operationRepository = operationRepository;
    }

    @Override
    public void exportData(String directoryPath) throws IOException {
        File dir = ensureDirectory(directoryPath);
        writeAccounts(new File(dir, EntityFile.ACCOUNTS.fileName(extension())), accountRepository.findAll());
        writeCategories(new File(dir, EntityFile.CATEGORIES.fileName(extension())), categoryRepository.findAll());
        writeOperations(new File(dir, EntityFile.OPERATIONS.fileName(extension())), operationRepository.findAll());
    }

    @Override
    public void importData(String directoryPath) throws IOException {
        File dir = existingDirectory(directoryPath);
        File accountsFile = new File(dir, EntityFile.ACCOUNTS.fileName(extension()));
        if (accountsFile.exists()) {
            accountRepository.deleteAll();
            readAccounts(accountsFile).forEach(accountRepository::save);
        }

        File categoriesFile = new File(dir, EntityFile.CATEGORIES.fileName(extension()));
        if (categoriesFile.exists()) {
            categoryRepository.deleteAll();
            readCategories(categoriesFile).forEach(categoryRepository::save);
        }

        File operationsFile = new File(dir, EntityFile.OPERATIONS.fileName(extension()));
        if (operationsFile.exists()) {
            operationRepository.deleteAll();
            readOperations(operationsFile).forEach(operationRepository::save);
        }
    }

    protected abstract String extension();

    protected abstract void writeAccounts(File file, List<BankAccount> values) throws IOException;

    protected abstract void writeCategories(File file, List<Category> values) throws IOException;

    protected abstract void writeOperations(File file, List<Operation> values) throws IOException;

    protected abstract List<BankAccount> readAccounts(File file) throws IOException;

    protected abstract List<Category> readCategories(File file) throws IOException;

    protected abstract List<Operation> readOperations(File file) throws IOException;

    protected File ensureDirectory(String directoryPath) {
        File dir = new File(directoryPath);
        if (!dir.exists() && !dir.mkdirs()) {
            throw new IllegalArgumentException("Не удалось создать директорию: " + directoryPath);
        }
        return dir;
    }

    protected File existingDirectory(String directoryPath) {
        File dir = new File(directoryPath);
        if (!dir.exists() || !dir.isDirectory()) {
            throw new IllegalArgumentException("Директория не существует: " + directoryPath);
        }
        return dir;
    }
}
