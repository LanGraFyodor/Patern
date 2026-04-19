package org.example.command;

import org.example.domain.Operation;
import org.example.facade.OperationFacade;

import java.math.BigDecimal;
import java.util.UUID;

public class CreateOperationCommand implements Command<Operation> {
    private final OperationFacade operationFacade;
    private final UUID accountId;
    private final UUID categoryId;
    private final BigDecimal amount;
    private final String description;

    public CreateOperationCommand(
            OperationFacade operationFacade,
            UUID accountId,
            UUID categoryId,
            BigDecimal amount,
            String description) {
        this.operationFacade = operationFacade;
        this.accountId = accountId;
        this.categoryId = categoryId;
        this.amount = amount;
        this.description = description;
    }

    @Override
    public Operation execute() {
        return operationFacade.create(accountId, categoryId, amount, description);
    }
}
