package com.bacelar.budgetingai.infrastructure.persistence.entity;

import com.bacelar.budgetingai.domain.Category;
import com.bacelar.budgetingai.domain.Transaction;
import com.bacelar.budgetingai.domain.TransactionId;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "transactions")
public class TransactionEntity {
    @Id
    private UUID id;

    @Column(nullable = false, length = 180)
    private String description;

    @Column(nullable = false)
    private long amountInCents;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private Category category;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    protected TransactionEntity() {
    }

    public TransactionEntity(UUID id,
                             String description,
                             long amountInCents,
                             Category category,
                             LocalDateTime createdAt) {
        this.id = id;
        this.description = description;
        this.amountInCents = amountInCents;
        this.category = category;
        this.createdAt = createdAt;
    }

    public static TransactionEntity from(Transaction transaction) {
        return new TransactionEntity(
                transaction.getId().value(),
                transaction.getDescription(),
                transaction.getAmountInCents(),
                transaction.getCategory(),
                transaction.getCreatedAt());
    }

    public Transaction toDomain() {
        return new Transaction(
                new TransactionId(id),
                description,
                amountInCents,
                category,
                createdAt);
    }

    public Category getCategory() {
        return category;
    }
}
