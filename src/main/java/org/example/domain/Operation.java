package org.example.domain;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class Operation {
    private final UUID id;
    private final OperationType type;
    private final UUID bankAccountId;
    private final BigDecimal amount;
    private final LocalDateTime date;
    private final String description;
    private final UUID categoryId;

    @JsonCreator
    public Operation(
            @JsonProperty("id") UUID id,
            @JsonProperty("type") OperationType type,
            @JsonProperty("bankAccountId") UUID bankAccountId,
            @JsonProperty("amount") BigDecimal amount,
            @JsonProperty("date") LocalDateTime date,
            @JsonProperty("description") String description,
            @JsonProperty("categoryId") UUID categoryId) {
        this.id = id;
        this.type = type;
        this.bankAccountId = bankAccountId;
        this.amount = amount;
        this.date = date;
        this.description = description;
        this.categoryId = categoryId;
    }

    public Operation(OperationType type, UUID bankAccountId, BigDecimal amount, LocalDateTime date, String description,
            UUID categoryId) {
        this(UUID.randomUUID(), type, bankAccountId, amount, date, description, categoryId);
    }

    public UUID getId() {
        return id;
    }

    public OperationType getType() {
        return type;
    }

    public UUID getBankAccountId() {
        return bankAccountId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    public UUID getCategoryId() {
        return categoryId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Operation operation = (Operation) o;
        return Objects.equals(id, operation.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Операция [ID: %s, Тип: %s, Счет: %s, Сумма: %s, Категория: %s, Дата: %s]",
                id.toString().substring(0, 8),
                type,
                bankAccountId.toString().substring(0, 8),
                amount,
                categoryId.toString().substring(0, 8),
                date);
    }
}
