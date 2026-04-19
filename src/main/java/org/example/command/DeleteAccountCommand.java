package org.example.command;

import org.example.facade.BankAccountFacade;

import java.util.UUID;

public class DeleteAccountCommand implements Command<Void> {
    private final BankAccountFacade bankAccountFacade;
    private final UUID accountId;

    public DeleteAccountCommand(BankAccountFacade bankAccountFacade, UUID accountId) {
        this.bankAccountFacade = bankAccountFacade;
        this.accountId = accountId;
    }

    @Override
    public Void execute() {
        bankAccountFacade.delete(accountId);
        return null;
    }
}
