package com.bacelar.budgetingai.infrastructure.http.request;

import com.bacelar.budgetingai.application.input.PersistTransactionInput;
import com.bacelar.budgetingai.domain.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record TransactionRequest(
        @NotBlank(message = "A descrição é obrigatória.") String description,
        @NotNull(message = "A categoria é obrigatória.") Category category,
        @Positive(message = "O valor deve ser maior que zero.") long amountInCents) {

    public PersistTransactionInput toInput() {
        return new PersistTransactionInput(description, amountInCents, category);
    }
}
