package com.bacelar.budgetingai.application.output;

import com.bacelar.budgetingai.domain.Category;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record CategorySummaryOutput(
        String category,
        long transactionCount,
        BigDecimal totalAmount) {

    public static CategorySummaryOutput of(Category category, long count, long totalInCents) {
        var total = BigDecimal.valueOf(totalInCents)
                .movePointLeft(2)
                .setScale(2, RoundingMode.HALF_UP);
        return new CategorySummaryOutput(category.name(), count, total);
    }
}
