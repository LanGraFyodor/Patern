package org.example.facade;

import org.example.domain.BankAccount;
import org.example.service.FinanceService;

import com.google.inject.Inject;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class BankAccountFacade {
    private final FinanceService financeService;

    @Inject
    public BankAccountFacade(FinanceService financeService) {
        this.financeService = financeService;
    }

    public BankAccount create(String name, BigDecimal initialBalance) {
        return financeService.createAccount(name, initialBalance);
    }

    public void rename(UUID accountId, String newName) {
        financeService.updateAccountName(accountId, newName);
    }

    public void delete(UUID accountId) {
        financeService.deleteAccount(accountId);
    }

    public void recalculateBalance(UUID accountId) {
        financeService.recalculateBalance(accountId);
    }

    public List<BankAccount> findAll() {
        return financeService.getAllAccounts();
    }
}
