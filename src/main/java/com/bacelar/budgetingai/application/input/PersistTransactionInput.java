package com.bacelar.budgetingai.application.input;

import com.bacelar.budgetingai.domain.Category;
import org.springframework.ai.tool.annotation.ToolParam;

public record PersistTransactionInput(
        @ToolParam(description = "Descrição do gasto") String description,
        @ToolParam(description = "Valor do gasto em centavos. Exemplo: R$ 25,90 = 2590") long amountInCents,
        @ToolParam(description = "Categoria da transação") Category category) {
}
