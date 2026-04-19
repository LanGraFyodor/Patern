package org.example.command;

import org.example.facade.OperationFacade;

import java.util.UUID;

public class DeleteOperationCommand implements Command<Void> {
    private final OperationFacade operationFacade;
    private final UUID operationId;

    public DeleteOperationCommand(OperationFacade operationFacade, UUID operationId) {
        this.operationFacade = operationFacade;
        this.operationId = operationId;
    }

    @Override
    public Void execute() {
        operationFacade.delete(operationId);
        return null;
    }
}
