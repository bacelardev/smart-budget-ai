package com.bacelar.budgetingai.infrastructure.persistence.repository;

import com.bacelar.budgetingai.domain.Category;
import com.bacelar.budgetingai.domain.Transaction;
import com.bacelar.budgetingai.domain.TransactionRepository;
import com.bacelar.budgetingai.infrastructure.persistence.entity.TransactionEntity;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JpaTransactionRepository implements TransactionRepository {
    private final TransactionEntityRepository entityRepository;

    public JpaTransactionRepository(TransactionEntityRepository entityRepository) {
        this.entityRepository = entityRepository;
    }

    @Override
    public Transaction save(Transaction transaction) {
        return entityRepository.save(TransactionEntity.from(transaction)).toDomain();
    }

    @Override
    public List<Transaction> findAll() {
        return entityRepository.findAll()
                .stream()
                .map(TransactionEntity::toDomain)
                .toList();
    }

    @Override
    public List<Transaction> findAllByCategory(Category category) {
        return entityRepository.findAllByCategory(category)
                .stream()
                .map(TransactionEntity::toDomain)
                .toList();
    }
}
