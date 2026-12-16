package com.spring_ai.test.infrastructure.persistance.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.spring_ai.test.domain.Category;
import com.spring_ai.test.domain.Transaction;
import com.spring_ai.test.domain.TransactionRepository;
import com.spring_ai.test.infrastructure.persistance.entity.TransactionEntity;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class JpaTransactionRepository implements TransactionRepository {

    private final TransactionEntityRepository transactionEntityRepository;

    @Override
    public Transaction save(Transaction transaction) {
        var entity = TransactionEntity.from(transaction);
        return transactionEntityRepository.save(entity).toDomain();
    }

    @Override
    public List<Transaction> findAllByCategory(Category category) {
        return transactionEntityRepository.findAllByCategory(category.name())
                .stream()
                .map(TransactionEntity::toDomain)
                .toList();
    }
}
