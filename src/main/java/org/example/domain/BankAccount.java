package org.example.domain;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

public class BankAccount {
    private final UUID id;
    private String name;
    private BigDecimal balance;

    @JsonCreator
    public BankAccount(
            @JsonProperty("id") UUID id,
            @JsonProperty("name") String name,
            @JsonProperty("balance") BigDecimal balance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public BankAccount(String name, BigDecimal balance) {
        this(UUID.randomUUID(), name, balance);
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        BankAccount account = (BankAccount) o;
        return Objects.equals(id, account.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Счет [ID: %s, Название: '%s', Баланс: %s]", id.toString().substring(0, 8), name, balance);
    }
}
