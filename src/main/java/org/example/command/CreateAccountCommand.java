package org.example.command;

import org.example.domain.BankAccount;
import org.example.facade.BankAccountFacade;

import java.math.BigDecimal;

public class CreateAccountCommand implements Command<BankAccount> {
    private final BankAccountFacade bankAccountFacade;
    private final String name;
    private final BigDecimal initialBalance;

    public CreateAccountCommand(BankAccountFacade bankAccountFacade, String name, BigDecimal initialBalance) {
        this.bankAccountFacade = bankAccountFacade;
        this.name = name;
        this.initialBalance = initialBalance;
    }

    @Override
    public BankAccount execute() {
        return bankAccountFacade.create(name, initialBalance);
    }
}
