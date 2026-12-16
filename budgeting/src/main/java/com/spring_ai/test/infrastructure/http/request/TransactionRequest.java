package com.spring_ai.test.infrastructure.http.request;

import com.spring_ai.test.application.input.PersistTransactionInput;
import com.spring_ai.test.domain.Category;

public record TransactionRequest(String description, Category category, long amount) {

    public PersistTransactionInput toInput() {
        return new PersistTransactionInput(this.description, this.amount, this.category);
    }
}
