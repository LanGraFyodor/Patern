package org.example.factory;

import org.example.domain.Operation;
import org.example.domain.OperationType;

import java.math.BigDecimal;
import java.util.UUID;

public interface OperationFactory {
    Operation create(OperationType type, UUID accountId, UUID categoryId, BigDecimal amount, String description);
}
