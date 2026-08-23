package com.bacelar.budgetingai.application;

import com.bacelar.budgetingai.application.input.PersistTransactionInput;
import com.bacelar.budgetingai.domain.Category;
import com.bacelar.budgetingai.support.InMemoryTransactionRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PersistTransactionUseCaseTest {

    @Test
    void shouldPersistTransactionAndConvertCentsToReais() {
        var repository = new InMemoryTransactionRepository();
        var useCase = new PersistTransactionUseCase(repository);

        var output = useCase.execute(
                new PersistTransactionInput("Almoço", 3590, Category.FOOD));

        assertEquals("Almoço", output.description());
        assertEquals(Category.FOOD.name(), output.category());
        assertEquals(new BigDecimal("35.90"), output.amount());
        assertEquals(1, repository.findAll().size());
    }
}
