package org.example.service.transfer;

import com.google.inject.Inject;
import com.opencsv.CSVReaderHeaderAware;
import com.opencsv.CSVWriter;
import com.opencsv.exceptions.CsvValidationException;
import org.example.domain.BankAccount;
import org.example.domain.Category;
import org.example.domain.Operation;
import org.example.domain.OperationType;
import org.example.repository.Repository;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class CsvDataTransferServiceImpl extends AbstractDataTransferService {
    @Inject
    public CsvDataTransferServiceImpl(
            Repository<BankAccount, UUID> accountRepository,
            Repository<Category, UUID> categoryRepository,
            Repository<Operation, UUID> operationRepository) {
        super(accountRepository, categoryRepository, operationRepository);
    }

    @Override
    protected String extension() {
        return "csv";
    }

    @Override
    protected void writeAccounts(File file, List<BankAccount> values) throws IOException {
        try (CSVWriter writer = new CSVWriter(new FileWriter(file))) {
            writer.writeNext(new String[] { "id", "name", "balance" });
            for (BankAccount account : values) {
                writer.writeNext(new String[] {
                        account.getId().toString(),
                        account.getName(),
                        account.getBalance().toPlainString()
                });
            }
        }
    }

    @Override
    protected void writeCategories(File file, List<Category> values) throws IOException {
        try (CSVWriter writer = new CSVWriter(new FileWriter(file))) {
            writer.writeNext(new String[] { "id", "type", "name" });
            for (Category category : values) {
                writer.writeNext(new String[] {
                        category.getId().toString(),
                        category.getType().name(),
                        category.getName()
                });
            }
        }
    }

    @Override
    protected void writeOperations(File file, List<Operation> values) throws IOException {
        try (CSVWriter writer = new CSVWriter(new FileWriter(file))) {
            writer.writeNext(new String[] { "id", "type", "bankAccountId", "amount", "date", "description",
                    "categoryId" });
            for (Operation operation : values) {
                writer.writeNext(new String[] {
                        operation.getId().toString(),
                        operation.getType().name(),
                        operation.getBankAccountId().toString(),
                        operation.getAmount().toPlainString(),
                        operation.getDate() == null ? "" : operation.getDate().toString(),
                        operation.getDescription() == null ? "" : operation.getDescription(),
                        operation.getCategoryId().toString()
                });
            }
        }
    }

    @Override
    protected List<BankAccount> readAccounts(File file) throws IOException {
        List<BankAccount> result = new ArrayList<>();
        for (Map<String, String> row : readRows(file)) {
            result.add(new BankAccount(
                    UUID.fromString(row.get("id")),
                    row.get("name"),
                    new BigDecimal(row.get("balance"))));
        }
        return result;
    }

    @Override
    protected List<Category> readCategories(File file) throws IOException {
        List<Category> result = new ArrayList<>();
        for (Map<String, String> row : readRows(file)) {
            result.add(new Category(
                    UUID.fromString(row.get("id")),
                    OperationType.valueOf(row.get("type")),
                    row.get("name")));
        }
        return result;
    }

    @Override
    protected List<Operation> readOperations(File file) throws IOException {
        List<Operation> result = new ArrayList<>();
        for (Map<String, String> row : readRows(file)) {
            String date = row.get("date");
            result.add(new Operation(
                    UUID.fromString(row.get("id")),
                    OperationType.valueOf(row.get("type")),
                    UUID.fromString(row.get("bankAccountId")),
                    new BigDecimal(row.get("amount")),
                    date == null || date.isBlank() ? null : LocalDateTime.parse(date),
                    row.get("description"),
                    UUID.fromString(row.get("categoryId"))));
        }
        return result;
    }

    private List<Map<String, String>> readRows(File file) throws IOException {
        try (CSVReaderHeaderAware reader = new CSVReaderHeaderAware(new FileReader(file))) {
            List<Map<String, String>> rows = new ArrayList<>();
            Map<String, String> row;
            while ((row = reader.readMap()) != null) {
                rows.add(row);
            }
            return rows;
        } catch (CsvValidationException e) {
            throw new IOException("Ошибка чтения CSV: " + file.getName(), e);
        }
    }
}
