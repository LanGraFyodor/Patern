package org.example.service.transfer;

import org.example.domain.BankAccount;
import org.example.domain.Category;
import org.example.domain.Operation;
import org.example.domain.OperationType;
import org.example.repository.InMemoryBankAccountRepository;
import org.example.repository.InMemoryCategoryRepository;
import org.example.repository.InMemoryOperationRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CsvDataTransferServiceImplTest {
    @TempDir
    Path tempDir;

    @Test
    void exportsAndImportsCsvSnapshot() throws IOException {
        InMemoryBankAccountRepository accountRepository = new InMemoryBankAccountRepository();
        InMemoryCategoryRepository categoryRepository = new InMemoryCategoryRepository();
        InMemoryOperationRepository operationRepository = new InMemoryOperationRepository();
        CsvDataTransferServiceImpl service = new CsvDataTransferServiceImpl(accountRepository, categoryRepository,
                operationRepository);

        BankAccount account = accountRepository.save(new BankAccount("Main", new BigDecimal("100")));
        Category category = categoryRepository.save(new Category(OperationType.EXPENSE, "Food"));
        operationRepository.save(new Operation(OperationType.EXPENSE, account.getId(), new BigDecimal("30"),
                LocalDateTime.now(), "Dinner", category.getId()));

        service.exportData(tempDir.toString());
        accountRepository.deleteAll();
        categoryRepository.deleteAll();
        operationRepository.deleteAll();

        service.importData(tempDir.toString());

        assertEquals(1, accountRepository.findAll().size());
        assertEquals(1, categoryRepository.findAll().size());
        assertEquals(1, operationRepository.findAll().size());
    }
}
