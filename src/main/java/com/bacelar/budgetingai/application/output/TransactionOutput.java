package com.bacelar.budgetingai.application.output;

import com.bacelar.budgetingai.domain.Transaction;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

public record TransactionOutput(
        String id,
        String description,
        String category,
        BigDecimal amount,
        LocalDateTime createdAt) {

    public static TransactionOutput from(Transaction transaction) {
        return new TransactionOutput(
                transaction.getId().value().toString(),
                transaction.getDescription(),
                transaction.getCategory().name(),
                toReais(transaction.getAmountInCents()),
                transaction.getCreatedAt());
    }

    private static BigDecimal toReais(long cents) {
        return BigDecimal.valueOf(cents)
                .movePointLeft(2)
                .setScale(2, RoundingMode.HALF_UP);
    }
}
