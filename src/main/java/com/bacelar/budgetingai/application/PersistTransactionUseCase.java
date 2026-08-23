package com.bacelar.budgetingai.application;

import com.bacelar.budgetingai.application.input.PersistTransactionInput;
import com.bacelar.budgetingai.application.output.TransactionOutput;
import com.bacelar.budgetingai.domain.Transaction;
import com.bacelar.budgetingai.domain.TransactionRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
public class PersistTransactionUseCase {
    private final TransactionRepository transactionRepository;

    public PersistTransactionUseCase(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Tool(
            name = "persist-transaction",
            description = "Registra uma nova transação financeira. O valor deve ser informado em centavos."
    )
    public TransactionOutput execute(PersistTransactionInput input) {
        if (input == null) {
            throw new IllegalArgumentException("Os dados da transação são obrigatórios.");
        }

        var transaction = new Transaction(
                input.description(),
                input.amountInCents(),
                input.category());

        return TransactionOutput.from(transactionRepository.save(transaction));
    }
}
