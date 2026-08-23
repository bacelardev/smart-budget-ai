package com.bacelar.budgetingai.application;

import com.bacelar.budgetingai.application.output.CategorySummaryOutput;
import com.bacelar.budgetingai.domain.Category;
import com.bacelar.budgetingai.domain.Transaction;
import com.bacelar.budgetingai.domain.TransactionRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

@Service
public class GetCategorySummaryUseCase {
    private final TransactionRepository transactionRepository;

    public GetCategorySummaryUseCase(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Tool(
            name = "get-category-summary",
            description = "Calcula quantidade de transações e total gasto em uma categoria."
    )
    public CategorySummaryOutput execute(
            @ToolParam(description = "Categoria que será resumida") Category category) {
        if (category == null) {
            throw new IllegalArgumentException("A categoria é obrigatória.");
        }

        var transactions = transactionRepository.findAllByCategory(category);
        long totalInCents = transactions.stream()
                .mapToLong(Transaction::getAmountInCents)
                .sum();

        return CategorySummaryOutput.of(category, transactions.size(), totalInCents);
    }
}
