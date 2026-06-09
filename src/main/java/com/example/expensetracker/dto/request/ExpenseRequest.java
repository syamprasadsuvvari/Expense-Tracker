package com.example.expensetracker.dto.request;

import com.example.expensetracker.enums.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ExpenseRequest(

        @NotBlank
        String title,

        @Positive
        BigDecimal amount,

        @NotNull
        LocalDate expenseDate,

        @NotNull
        Category category,

        String description,

        @NotNull
        Long userId
) {
}
