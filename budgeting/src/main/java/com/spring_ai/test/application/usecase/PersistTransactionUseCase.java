package com.spring_ai.test.application.usecase;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import com.spring_ai.test.application.input.PersistTransactionInput;
import com.spring_ai.test.application.output.TransactionOutput;
import com.spring_ai.test.domain.Transaction;
import com.spring_ai.test.domain.TransactionRepository;

@Service

public class PersistTransactionUseCase {

    private final TransactionRepository transactionRepository;

    public PersistTransactionUseCase(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

@Tool(name = "persistTransaction", description = "Persiste uma nova transação financeira")
public TransactionOutput execute(PersistTransactionInput input) {
    var transaction = transactionRepository.save(
            new Transaction(input.description(), input.amount(), input.category())
    );
    return TransactionOutput.from(transaction);
}
}
