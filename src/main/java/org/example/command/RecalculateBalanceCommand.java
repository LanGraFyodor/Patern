package org.example.command;

import org.example.facade.BankAccountFacade;

import java.util.UUID;

public class RecalculateBalanceCommand implements Command<Void> {
    private final BankAccountFacade bankAccountFacade;
    private final UUID accountId;

    public RecalculateBalanceCommand(BankAccountFacade bankAccountFacade, UUID accountId) {
        this.bankAccountFacade = bankAccountFacade;
        this.accountId = accountId;
    }

    @Override
    public Void execute() {
        bankAccountFacade.recalculateBalance(accountId);
        return null;
    }
}
