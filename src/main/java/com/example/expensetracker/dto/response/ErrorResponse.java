package com.example.expensetracker.dto.response;

import java.time.LocalDateTime;

public record ErrorResponse(
        LocalDateTime timeStamp,
        int status,
        String message
) {
}
