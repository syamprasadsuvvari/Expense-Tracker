package com.example.expensetracker.dto.response;

import com.example.expensetracker.enums.Category;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record ExpenseResponse(
        Long id,
        String title,
        BigDecimal amount,
        LocalDate expenseDate,
        Category category,
        String description,
        LocalDateTime createdAt,
        Long userId
) {
}
