package com.bacelar.budgetingai.application;

import com.bacelar.budgetingai.domain.Category;
import com.bacelar.budgetingai.domain.Transaction;
import com.bacelar.budgetingai.support.InMemoryTransactionRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GetCategorySummaryUseCaseTest {

    @Test
    void shouldCalculateCategorySummary() {
        var repository = new InMemoryTransactionRepository();
        repository.save(new Transaction("Almoço", 3000, Category.FOOD));
        repository.save(new Transaction("Café", 1250, Category.FOOD));
        repository.save(new Transaction("Uber", 2000, Category.TRANSPORT));

        var useCase = new GetCategorySummaryUseCase(repository);
        var summary = useCase.execute(Category.FOOD);

        assertEquals("FOOD", summary.category());
        assertEquals(2, summary.transactionCount());
        assertEquals(new BigDecimal("42.50"), summary.totalAmount());
    }
}
