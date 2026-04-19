package org.example.command;

import org.example.facade.BankAccountFacade;

import java.util.UUID;

public class RenameAccountCommand implements Command<Void> {
    private final BankAccountFacade bankAccountFacade;
    private final UUID accountId;
    private final String newName;

    public RenameAccountCommand(BankAccountFacade bankAccountFacade, UUID accountId, String newName) {
        this.bankAccountFacade = bankAccountFacade;
        this.accountId = accountId;
        this.newName = newName;
    }

    @Override
    public Void execute() {
        bankAccountFacade.rename(accountId, newName);
        return null;
    }
}
