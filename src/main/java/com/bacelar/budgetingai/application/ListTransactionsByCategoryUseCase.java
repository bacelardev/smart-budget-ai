package com.bacelar.budgetingai.application;

import com.bacelar.budgetingai.application.output.TransactionOutput;
import com.bacelar.budgetingai.domain.Category;
import com.bacelar.budgetingai.domain.TransactionRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListTransactionsByCategoryUseCase {
    private final TransactionRepository transactionRepository;

    public ListTransactionsByCategoryUseCase(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Tool(name = "list-transactions-by-category", description = "Lista transações financeiras de uma categoria.")
    public List<TransactionOutput> execute(
            @ToolParam(description = "Categoria que será consultada") Category category) {
        if (category == null) {
            throw new IllegalArgumentException("A categoria é obrigatória.");
        }

        return transactionRepository.findAllByCategory(category)
                .stream()
                .map(TransactionOutput::from)
                .toList();
    }
}
