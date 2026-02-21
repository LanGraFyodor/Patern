package org.example.service;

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
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AnalyticsServiceImplTest {

    @Mock
    private Repository<Operation, UUID> operationRepository;
    @Mock
    private Repository<Category, UUID> categoryRepository;

    private AnalyticsServiceImpl analyticsService;

    private UUID testAccountId;
    private Category incomeCategory;
    private Category expenseCategory;

    @BeforeEach
    void setUp() {
        analyticsService = new AnalyticsServiceImpl(operationRepository, categoryRepository);
        testAccountId = UUID.randomUUID();
        incomeCategory = new Category(OperationType.INCOME, "Salary");
        expenseCategory = new Category(OperationType.EXPENSE, "Food");
    }

    @Test
    void calculateDifference_success() {
        LocalDateTime now = LocalDateTime.now();
        Operation op1 = new Operation(OperationType.INCOME, testAccountId, new BigDecimal("1000"), now, null,
                incomeCategory.getId());
        Operation op2 = new Operation(OperationType.EXPENSE, testAccountId, new BigDecimal("300"), now, null,
                expenseCategory.getId());
        Operation op3 = new Operation(OperationType.EXPENSE, testAccountId, new BigDecimal("100"), now, null,
                expenseCategory.getId());

        when(operationRepository.findAll()).thenReturn(List.of(op1, op2, op3));

        BigDecimal diff = analyticsService.calculateDifference(testAccountId, now.minusDays(1), now.plusDays(1));

        assertEquals(new BigDecimal("600"), diff); // 1000 - 300 - 100
    }

    @Test
    void groupByCategory_success() {
        LocalDateTime now = LocalDateTime.now();
        Operation op1 = new Operation(OperationType.INCOME, testAccountId, new BigDecimal("1000"), now, null,
                incomeCategory.getId());
        Operation op2 = new Operation(OperationType.EXPENSE, testAccountId, new BigDecimal("300"), now, null,
                expenseCategory.getId());
        Operation op3 = new Operation(OperationType.EXPENSE, testAccountId, new BigDecimal("100"), now, null,
                expenseCategory.getId());

        when(operationRepository.findAll()).thenReturn(List.of(op1, op2, op3));
        when(categoryRepository.findById(incomeCategory.getId())).thenReturn(Optional.of(incomeCategory));
        when(categoryRepository.findById(expenseCategory.getId())).thenReturn(Optional.of(expenseCategory));

        Map<String, BigDecimal> grouped = analyticsService.groupByCategory(testAccountId, now.minusDays(1),
                now.plusDays(1));

        assertEquals(new BigDecimal("1000"), grouped.get("Salary"));
        assertEquals(new BigDecimal("400"), grouped.get("Food"));
    }
}
