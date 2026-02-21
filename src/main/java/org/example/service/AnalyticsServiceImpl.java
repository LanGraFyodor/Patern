package org.example.service;

import com.google.inject.Inject;
import org.example.domain.Category;
import org.example.domain.Operation;
import org.example.domain.OperationType;
import org.example.repository.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

public class AnalyticsServiceImpl implements AnalyticsService {
    private final Repository<Operation, UUID> operationRepository;
    private final Repository<Category, UUID> categoryRepository;

    @Inject
    public AnalyticsServiceImpl(
            Repository<Operation, UUID> operationRepository,
            Repository<Category, UUID> categoryRepository) {
        this.operationRepository = operationRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public BigDecimal calculateDifference(UUID accountId, LocalDateTime from, LocalDateTime to) {
        List<Operation> ops = getOperations(accountId, from, to);

        BigDecimal income = ops.stream()
                .filter(op -> op.getType() == OperationType.INCOME)
                .map(Operation::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal expense = ops.stream()
                .filter(op -> op.getType() == OperationType.EXPENSE)
                .map(Operation::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return income.subtract(expense);
    }

    @Override
    public Map<String, BigDecimal> groupByCategory(UUID accountId, LocalDateTime from, LocalDateTime to) {
        List<Operation> ops = getOperations(accountId, from, to);

        return ops.stream()
                .collect(Collectors.groupingBy(
                        op -> {
                            Category cat = categoryRepository.findById(op.getCategoryId()).orElse(null);
                            return cat != null ? cat.getName() : "Unknown";
                        },
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                Operation::getAmount,
                                BigDecimal::add)));
    }

    private List<Operation> getOperations(UUID accountId, LocalDateTime from, LocalDateTime to) {
        return operationRepository.findAll().stream()
                .filter(op -> op.getBankAccountId().equals(accountId))
                .filter(op -> !op.getDate().isBefore(from) && !op.getDate().isAfter(to))
                .collect(Collectors.toList());
    }
}
