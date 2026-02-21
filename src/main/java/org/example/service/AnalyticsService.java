package org.example.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

public interface AnalyticsService {
    BigDecimal calculateDifference(UUID accountId, LocalDateTime from, LocalDateTime to);

    Map<String, BigDecimal> groupByCategory(UUID accountId, LocalDateTime from, LocalDateTime to);
}
