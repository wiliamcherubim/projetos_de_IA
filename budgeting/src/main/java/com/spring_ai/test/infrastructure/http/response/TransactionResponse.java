package com.spring_ai.test.infrastructure.http.response;

import com.spring_ai.test.application.output.TransactionOutput;

public record TransactionResponse(String id, String description, String category, double amount) {

    public static TransactionResponse from(TransactionOutput output) {
        return new TransactionResponse(
                output.id(),
                output.description(),
                output.category(),
                output.value()
        );
    }
}
