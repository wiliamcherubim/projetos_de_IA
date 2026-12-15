package com.spring_ai.test.application.usecase;

import com.spring_ai.test.application.input.PersistTransactionInput;
import com.spring_ai.test.application.output.TransactionOutput;
import com.spring_ai.test.domain.Transaction;
import com.spring_ai.test.domain.TransactionRepository;

public class PersistTransactionUseCase {
    private final TransactionRepository transactionRepository;

    public PersistTransactionUseCase(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    // Única mudança: o tipo de retorno aqui passa a ser TransactionOutput
    public TransactionOutput execute(PersistTransactionInput input) {
        var transaction = transactionRepository.save(
            new Transaction(input.description(), input.amount(), input.category())
        );
        return TransactionOutput.from(transaction);
    }
}
