package com.bacelar.budgetingai.infrastructure.persistence.repository;

import com.bacelar.budgetingai.domain.Category;
import com.bacelar.budgetingai.infrastructure.persistence.entity.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TransactionEntityRepository extends JpaRepository<TransactionEntity, UUID> {
    List<TransactionEntity> findAllByCategory(Category category);
}
