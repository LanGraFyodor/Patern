package org.example.facade;

import org.example.domain.Operation;
import org.example.service.FinanceService;

import com.google.inject.Inject;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class OperationFacade {
    private final FinanceService financeService;

    @Inject
    public OperationFacade(FinanceService financeService) {
        this.financeService = financeService;
    }

    public Operation create(UUID accountId, UUID categoryId, BigDecimal amount, String description) {
        return financeService.createOperation(accountId, categoryId, amount, description);
    }

    public void delete(UUID operationId) {
        financeService.deleteOperation(operationId);
    }

    public List<Operation> findAll() {
        return financeService.getAllOperations();
    }
}
