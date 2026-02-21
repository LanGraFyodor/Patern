package org.example.service;

import org.example.domain.BankAccount;
import org.example.domain.Category;
import org.example.domain.Operation;
import org.example.domain.OperationType;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface FinanceService {
    BankAccount createAccount(String name, BigDecimal initialBalance);

    Category createCategory(String name, OperationType type);

    Operation createOperation(UUID accountId, UUID categoryId, BigDecimal amount, String description);

    void updateAccountName(UUID id, String newName);

    void deleteAccount(UUID id);

    void updateCategoryName(UUID id, String newName);

    void deleteCategory(UUID id);

    void deleteOperation(UUID id);

    void recalculateBalance(UUID accountId);

    List<BankAccount> getAllAccounts();

    List<Category> getAllCategories();

    List<Operation> getAllOperations();
}
