package com.bacelar.budgetingai.infrastructure.http.response;

import com.bacelar.budgetingai.application.output.TransactionOutput;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransactionResponse(
        String id,
        String description,
        String category,
        BigDecimal amount,
        LocalDateTime createdAt) {

    public static TransactionResponse from(TransactionOutput output) {
        return new TransactionResponse(
                output.id(),
                output.description(),
                output.category(),
                output.amount(),
                output.createdAt());
    }
}
