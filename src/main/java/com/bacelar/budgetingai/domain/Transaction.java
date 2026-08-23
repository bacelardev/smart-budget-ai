package com.bacelar.budgetingai.domain;

import java.time.LocalDateTime;
import java.util.Objects;

public class Transaction {
    private final TransactionId id;
    private final String description;
    private final long amountInCents;
    private final Category category;
    private final LocalDateTime createdAt;

    public Transaction(String description, long amountInCents, Category category) {
        this(new TransactionId(), description, amountInCents, category, LocalDateTime.now());
    }

    public Transaction(TransactionId id,
                       String description,
                       long amountInCents,
                       Category category,
                       LocalDateTime createdAt) {
        this.id = Objects.requireNonNull(id, "O id não pode ser nulo.");
        this.description = validateDescription(description);
        this.amountInCents = validateAmount(amountInCents);
        this.category = Objects.requireNonNull(category, "A categoria é obrigatória.");
        this.createdAt = Objects.requireNonNull(createdAt, "A data de criação é obrigatória.");
    }

    private String validateDescription(String description) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("A descrição da transação é obrigatória.");
        }
        return description.trim();
    }

    private long validateAmount(long amountInCents) {
        if (amountInCents <= 0) {
            throw new IllegalArgumentException("O valor da transação deve ser maior que zero.");
        }
        return amountInCents;
    }

    public TransactionId getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public long getAmountInCents() {
        return amountInCents;
    }

    public Category getCategory() {
        return category;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
