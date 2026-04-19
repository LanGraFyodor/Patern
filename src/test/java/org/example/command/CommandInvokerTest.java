package org.example.command;

import org.example.domain.BankAccount;
import org.example.facade.BankAccountFacade;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CommandInvokerTest {
    @Test
    void invokerRunsCreateAccountCommand() {
        BankAccount account = new BankAccount("Main", BigDecimal.ZERO);
        BankAccountFacade facade = new BankAccountFacade(null) {
            @Override
            public BankAccount create(String name, BigDecimal initialBalance) {
                return account;
            }
        };

        BankAccount result = new CommandInvoker().run(new CreateAccountCommand(facade, "Main", BigDecimal.ZERO));

        assertEquals(account, result);
    }
}
