package org.example.factory;

import org.example.domain.BankAccount;
import org.example.domain.Category;
import org.example.domain.Operation;
import org.example.domain.OperationType;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DefaultFactoryTest {
    @Test
    void accountFactoryCreatesValidatedAccount() {
        BankAccountFactory factory = new DefaultBankAccountFactory();

        BankAccount account = factory.create("  Main  ", new BigDecimal("100.00"));

        assertEquals("Main", account.getName());
        assertEquals(new BigDecimal("100.00"), account.getBalance());
    }

    @Test
    void categoryFactoryRejectsEmptyName() {
        CategoryFactory factory = new DefaultCategoryFactory();

        assertThrows(IllegalArgumentException.class, () -> factory.create(" ", OperationType.INCOME));
    }

    @Test
    void operationFactoryCreatesOperationWithRequestedType() {
        OperationFactory factory = new DefaultOperationFactory();
        UUID accountId = UUID.randomUUID();
        UUID categoryId = UUID.randomUUID();

        Operation operation = factory.create(OperationType.EXPENSE, accountId, categoryId, new BigDecimal("10"),
                "Lunch");

        assertEquals(OperationType.EXPENSE, operation.getType());
        assertEquals(accountId, operation.getBankAccountId());
        assertEquals(categoryId, operation.getCategoryId());
    }
}
