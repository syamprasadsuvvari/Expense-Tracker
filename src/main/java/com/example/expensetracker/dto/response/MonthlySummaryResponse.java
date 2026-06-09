package com.example.expensetracker.dto.response;

import com.example.expensetracker.enums.Category;

import java.math.BigDecimal;
import java.util.Map;

public record MonthlySummaryResponse(
        BigDecimal totalAmount,
        long expenseCount,
        Map<Category,BigDecimal> categoryBreakdown
) {
}
