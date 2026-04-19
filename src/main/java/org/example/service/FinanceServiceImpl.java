package org.example.service;

import com.google.inject.Inject;
import org.example.domain.BankAccount;
import org.example.domain.Category;
import org.example.domain.Operation;
import org.example.domain.OperationType;
import org.example.factory.BankAccountFactory;
import org.example.factory.CategoryFactory;
import org.example.factory.DefaultBankAccountFactory;
import org.example.factory.DefaultCategoryFactory;
import org.example.factory.DefaultOperationFactory;
import org.example.factory.OperationFactory;
import org.example.repository.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class FinanceServiceImpl implements FinanceService {
    private final Repository<BankAccount, UUID> accountRepository;
    private final Repository<Category, UUID> categoryRepository;
    private final Repository<Operation, UUID> operationRepository;
    private final BankAccountFactory bankAccountFactory;
    private final CategoryFactory categoryFactory;
    private final OperationFactory operationFactory;

    @Inject
    public FinanceServiceImpl(
            Repository<BankAccount, UUID> accountRepository,
            Repository<Category, UUID> categoryRepository,
            Repository<Operation, UUID> operationRepository,
            BankAccountFactory bankAccountFactory,
            CategoryFactory categoryFactory,
            OperationFactory operationFactory) {
        this.accountRepository = accountRepository;
        this.categoryRepository = categoryRepository;
        this.operationRepository = operationRepository;
        this.bankAccountFactory = bankAccountFactory;
        this.categoryFactory = categoryFactory;
        this.operationFactory = operationFactory;
    }

    public FinanceServiceImpl(
            Repository<BankAccount, UUID> accountRepository,
            Repository<Category, UUID> categoryRepository,
            Repository<Operation, UUID> operationRepository) {
        this(accountRepository, categoryRepository, operationRepository,
                new DefaultBankAccountFactory(), new DefaultCategoryFactory(), new DefaultOperationFactory());
    }

    @Override
    public BankAccount createAccount(String name, BigDecimal initialBalance) {
        BankAccount account = bankAccountFactory.create(name, initialBalance);
        return accountRepository.save(account);
    }

    @Override
    public Category createCategory(String name, OperationType type) {
        Category category = categoryFactory.create(name, type);
        return categoryRepository.save(category);
    }

    @Override
    public Operation createOperation(UUID accountId, UUID categoryId, BigDecimal amount, String description) {
        BankAccount account = accountRepository.findById(accountId)
                .orElseThrow(() -> new IllegalArgumentException("Счет не найден"));
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new IllegalArgumentException("Категория не найдена"));

        Operation operation = operationFactory.create(category.getType(), accountId, categoryId, amount, description);
        operationRepository.save(operation);

        if (category.getType() == OperationType.INCOME) {
            account.setBalance(account.getBalance().add(amount));
        } else {
            account.setBalance(account.getBalance().subtract(amount));
        }
        accountRepository.save(account);

        return operation;
    }

    @Override
    public void updateAccountName(UUID id, String newName) {
        BankAccount account = accountRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Счет не найден"));
        account.setName(newName);
        accountRepository.save(account);
    }

    @Override
    public void deleteAccount(UUID id) {
        accountRepository.deleteById(id);
    }

    @Override
    public void updateCategoryName(UUID id, String newName) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Категория не найдена"));
        category.setName(newName);
        categoryRepository.save(category);
    }

    @Override
    public void deleteCategory(UUID id) {
        categoryRepository.deleteById(id);
    }

    @Override
    public void deleteOperation(UUID id) {
        Operation operation = operationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Операция не найдена"));

        BankAccount account = accountRepository.findById(operation.getBankAccountId()).orElse(null);
        if (account != null) {
            if (operation.getType() == OperationType.INCOME) {
                account.setBalance(account.getBalance().subtract(operation.getAmount()));
            } else {
                account.setBalance(account.getBalance().add(operation.getAmount()));
            }
            accountRepository.save(account);
        }
        operationRepository.deleteById(id);
    }

    @Override
    public void recalculateBalance(UUID accountId) {
        BankAccount account = accountRepository.findById(accountId)
                .orElseThrow(() -> new IllegalArgumentException("Счет не найден"));

        List<Operation> accountOperations = operationRepository.findAll().stream()
                .filter(op -> op.getBankAccountId().equals(accountId))
                .collect(Collectors.toList());

        BigDecimal currentBalance = BigDecimal.ZERO;
        for (Operation op : accountOperations) {
            if (op.getType() == OperationType.INCOME) {
                currentBalance = currentBalance.add(op.getAmount());
            } else {
                currentBalance = currentBalance.subtract(op.getAmount());
            }
        }

        account.setBalance(currentBalance);
        accountRepository.save(account);
    }

    @Override
    public List<BankAccount> getAllAccounts() {
        return accountRepository.findAll();
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public List<Operation> getAllOperations() {
        return operationRepository.findAll();
    }
}
