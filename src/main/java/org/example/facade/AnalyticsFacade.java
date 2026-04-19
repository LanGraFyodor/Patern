package org.example.facade;

import org.example.service.AnalyticsService;

import com.google.inject.Inject;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

public class AnalyticsFacade {
    private final AnalyticsService analyticsService;

    @Inject
    public AnalyticsFacade(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    public BigDecimal calculateDifference(UUID accountId, LocalDateTime from, LocalDateTime to) {
        return analyticsService.calculateDifference(accountId, from, to);
    }

    public Map<String, BigDecimal> groupByCategory(UUID accountId, LocalDateTime from, LocalDateTime to) {
        return analyticsService.groupByCategory(accountId, from, to);
    }
}
