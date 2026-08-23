package com.bacelar.budgetingai.application;

import com.bacelar.budgetingai.application.output.TransactionOutput;
import com.bacelar.budgetingai.domain.TransactionRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListAllTransactionsUseCase {
    private final TransactionRepository transactionRepository;

    public ListAllTransactionsUseCase(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Tool(name = "list-all-transactions", description = "Lista todas as transações financeiras cadastradas.")
    public List<TransactionOutput> execute() {
        return transactionRepository.findAll()
                .stream()
                .map(TransactionOutput::from)
                .toList();
    }
}
