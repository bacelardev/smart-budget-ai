package com.bacelar.budgetingai.domain;

import java.util.Objects;
import java.util.UUID;

public record TransactionId(UUID value) {
    public TransactionId {
        Objects.requireNonNull(value, "O id da transação não pode ser nulo.");
    }

    public TransactionId() {
        this(UUID.randomUUID());
    }
}
