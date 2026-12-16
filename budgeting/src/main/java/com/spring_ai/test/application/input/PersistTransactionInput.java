package com.spring_ai.test.application.input;

import com.spring_ai.test.domain.Category;

public record PersistTransactionInput(String description, long amount, Category category) {
}
