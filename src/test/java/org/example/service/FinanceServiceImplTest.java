package org.example.service;

import org.example.domain.BankAccount;
import org.example.domain.Category;
import org.example.domain.Operation;
import org.example.domain.OperationType;
import org.example.repository.Repository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FinanceServiceImplTest {

    @Mock
    private Repository<BankAccount, UUID> accountRepository;
    @Mock
    private Repository<Category, UUID> categoryRepository;
    @Mock
    private Repository<Operation, UUID> operationRepository;

    private FinanceServiceImpl financeService;

    private BankAccount testAccount;
    private Category testCategory;

    @BeforeEach
    void setUp() {
        financeService = new FinanceServiceImpl(accountRepository, categoryRepository, operationRepository);
        testAccount = new BankAccount("Test", new BigDecimal("100"));
        testCategory = new Category(OperationType.EXPENSE, "Food");
    }

    @Test
    void createOperation_success() {
        when(accountRepository.findById(testAccount.getId())).thenReturn(Optional.of(testAccount));
        when(categoryRepository.findById(testCategory.getId())).thenReturn(Optional.of(testCategory));

        Operation op = financeService.createOperation(testAccount.getId(), testCategory.getId(), new BigDecimal("50"),
                "Lunch");

        assertNotNull(op);
        assertEquals(new BigDecimal("50"), testAccount.getBalance()); // 100 - 50 = 50
        verify(operationRepository, times(1)).save(any(Operation.class));
        verify(accountRepository, times(1)).save(testAccount);
    }

    @Test
    void createOperation_negativeAmount_throwsException() {
        lenient().when(accountRepository.findById(testAccount.getId())).thenReturn(Optional.of(testAccount));
        lenient().when(categoryRepository.findById(testCategory.getId())).thenReturn(Optional.of(testCategory));

        assertThrows(IllegalArgumentException.class, () -> financeService.createOperation(testAccount.getId(),
                testCategory.getId(), new BigDecimal("-10"), "Invalid"));
    }

    @Test
    void recalculateBalance_success() {
        when(accountRepository.findById(testAccount.getId())).thenReturn(Optional.of(testAccount));

        Operation op1 = new Operation(OperationType.INCOME, testAccount.getId(), new BigDecimal("200"), null, null,
                testCategory.getId());
        Operation op2 = new Operation(OperationType.EXPENSE, testAccount.getId(), new BigDecimal("50"), null, null,
                testCategory.getId());

        when(operationRepository.findAll()).thenReturn(List.of(op1, op2));

        financeService.recalculateBalance(testAccount.getId());

        assertEquals(new BigDecimal("150"), testAccount.getBalance());
        verify(accountRepository, times(1)).save(testAccount);
    }
}
