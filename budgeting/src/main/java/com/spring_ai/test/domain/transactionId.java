package com.spring_ai.test.domain;

import java.util.UUID;

public record transactionId(UUID uuid) {
    public TransactionId() {
        this(UUID.randomUUID());
    }   
    

}
