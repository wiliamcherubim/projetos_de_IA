package com.spring_ai.test.application;

import java.util.List;

import org.springframework.stereotype.Service;

import com.spring_ai.test.application.output.TransactionOutput;
import com.spring_ai.test.domain.Category;
import com.spring_ai.test.domain.TransactionRepository;

@Service
public class ListTransactionsByCategoryUseCase {

    private final TransactionRepository transactionRepository;

    public ListTransactionsByCategoryUseCase(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public List<TransactionOutput> execute(Category category) {
        return transactionRepository.findAllByCategory(category)
                .stream()
                .map(TransactionOutput::from)
                .toList();
    }
}
