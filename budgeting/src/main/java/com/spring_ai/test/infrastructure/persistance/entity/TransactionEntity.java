package com.spring_ai.test.infrastructure.persistance.entity;

import java.util.UUID;

import com.spring_ai.test.domain.Category;
import com.spring_ai.test.domain.Transaction;
import com.spring_ai.test.domain.TransactionId;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionEntity {

    @Id
    private UUID id;
    private String description;
    private long amount;
    private String category;

    public static TransactionEntity from(Transaction transaction) {
        return new TransactionEntity(
                transaction.getId().uuid(),
                transaction.getDescription(),
                transaction.getAmount(),
                transaction.getCategory().name()
        );
    }

    public Transaction toDomain() {
        return new Transaction(
                new TransactionId(this.id),
                this.description,
                this.amount,
                Category.valueOf(this.category)
        );
    }
}
