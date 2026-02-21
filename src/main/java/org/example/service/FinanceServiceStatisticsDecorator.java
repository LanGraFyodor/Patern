package org.example.service;

import org.example.domain.BankAccount;
import org.example.domain.Category;
import org.example.domain.Operation;
import org.example.domain.OperationType;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.logging.Logger;

public class FinanceServiceStatisticsDecorator implements FinanceService {
    private final FinanceService delegate;
    private static final Logger LOGGER = Logger.getLogger(FinanceServiceStatisticsDecorator.class.getName());

    public FinanceServiceStatisticsDecorator(FinanceService delegate) {
        this.delegate = delegate;
    }

    @Override
    public BankAccount createAccount(String name, BigDecimal initialBalance) {
        long start = System.currentTimeMillis();
        BankAccount result = delegate.createAccount(name, initialBalance);
        long end = System.currentTimeMillis();
        LOGGER.info(String.format("Создание счета '%s' заняло: %d мс", name, (end - start)));
        return result;
    }

    @Override
    public Category createCategory(String name, OperationType type) {
        long start = System.currentTimeMillis();
        Category result = delegate.createCategory(name, type);
        long end = System.currentTimeMillis();
        LOGGER.info(String.format("Создание категории '%s' заняло: %d мс", name, (end - start)));
        return result;
    }

    @Override
    public Operation createOperation(UUID accountId, UUID categoryId, BigDecimal amount, String description) {
        long start = System.currentTimeMillis();
        Operation result = delegate.createOperation(accountId, categoryId, amount, description);
        long end = System.currentTimeMillis();
        LOGGER.info(String.format("Создание операции на сумму %s заняло: %d мс", amount, (end - start)));
        return result;
    }

    @Override
    public void updateAccountName(UUID id, String newName) {
        long start = System.currentTimeMillis();
        delegate.updateAccountName(id, newName);
        long end = System.currentTimeMillis();
        LOGGER.info(String.format("Обновление названия счета заняло: %d мс", (end - start)));
    }

    @Override
    public void deleteAccount(UUID id) {
        long start = System.currentTimeMillis();
        delegate.deleteAccount(id);
        long end = System.currentTimeMillis();
        LOGGER.info(String.format("Удаление счета заняло: %d мс", (end - start)));
    }

    @Override
    public void updateCategoryName(UUID id, String newName) {
        long start = System.currentTimeMillis();
        delegate.updateCategoryName(id, newName);
        long end = System.currentTimeMillis();
        LOGGER.info(String.format("Обновление категории заняло: %d мс", (end - start)));
    }

    @Override
    public void deleteCategory(UUID id) {
        long start = System.currentTimeMillis();
        delegate.deleteCategory(id);
        long end = System.currentTimeMillis();
        LOGGER.info(String.format("Удаление категории заняло: %d мс", (end - start)));
    }

    @Override
    public void deleteOperation(UUID id) {
        long start = System.currentTimeMillis();
        delegate.deleteOperation(id);
        long end = System.currentTimeMillis();
        LOGGER.info(String.format("Удаление операции заняло: %d мс", (end - start)));
    }

    @Override
    public void recalculateBalance(UUID accountId) {
        long start = System.currentTimeMillis();
        delegate.recalculateBalance(accountId);
        long end = System.currentTimeMillis();
        LOGGER.info(String.format("Пересчет баланса для счета %s занял: %d мс", accountId, (end - start)));
    }

    @Override
    public List<BankAccount> getAllAccounts() {
        return delegate.getAllAccounts();
    }

    @Override
    public List<Category> getAllCategories() {
        return delegate.getAllCategories();
    }

    @Override
    public List<Operation> getAllOperations() {
        return delegate.getAllOperations();
    }
}
