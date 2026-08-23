package com.bacelar.budgetingai.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TransactionTest {

    @Test
    void shouldCreateValidTransaction() {
        var transaction = new Transaction("Supermercado", 4590, Category.GROCERIES);

        assertEquals("Supermercado", transaction.getDescription());
        assertEquals(4590, transaction.getAmountInCents());
        assertEquals(Category.GROCERIES, transaction.getCategory());
        assertNotNull(transaction.getId());
        assertNotNull(transaction.getCreatedAt());
    }

    @Test
    void shouldRejectZeroOrNegativeAmount() {
        assertThrows(IllegalArgumentException.class,
                () -> new Transaction("Mercado", 0, Category.GROCERIES));

        assertThrows(IllegalArgumentException.class,
                () -> new Transaction("Mercado", -100, Category.GROCERIES));
    }

    @Test
    void shouldRejectBlankDescription() {
        assertThrows(IllegalArgumentException.class,
                () -> new Transaction("   ", 1000, Category.OTHER));
    }
}
