package org.example.factory;

import org.example.domain.Operation;
import org.example.domain.OperationType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class DefaultOperationFactory implements OperationFactory {
    @Override
    public Operation create(OperationType type, UUID accountId, UUID categoryId, BigDecimal amount, String description) {
        if (type == null) {
            throw new IllegalArgumentException("Тип операции обязателен");
        }
        if (accountId == null || categoryId == null) {
            throw new IllegalArgumentException("Счет и категория обязательны");
        }
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Сумма должна быть положительной");
        }
        return new Operation(type, accountId, amount, LocalDateTime.now(), description, categoryId);
    }
}
