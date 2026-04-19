package org.example.factory;

import org.example.domain.BankAccount;

import java.math.BigDecimal;

public class DefaultBankAccountFactory implements BankAccountFactory {
    @Override
    public BankAccount create(String name, BigDecimal initialBalance) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название счета не может быть пустым");
        }
        if (initialBalance == null) {
            throw new IllegalArgumentException("Начальный баланс обязателен");
        }
        return new BankAccount(name.trim(), initialBalance);
    }
}
