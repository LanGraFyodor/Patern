package org.example.factory;

import org.example.domain.BankAccount;

import java.math.BigDecimal;

public interface BankAccountFactory {
    BankAccount create(String name, BigDecimal initialBalance);
}
