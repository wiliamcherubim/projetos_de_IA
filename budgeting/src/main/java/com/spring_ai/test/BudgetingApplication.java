package com.spring_ai.test;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.spring_ai.test.application.usecase.PersistTransactionUseCase;
import com.spring_ai.test.domain.TransactionRepository;

@SpringBootApplication
public class BudgetingApplication {

	@Bean
	ChatClient chatClient(ChatClient.Builder builder) {
		return builder.build();
	}

	@Bean
	PersistTransactionUseCase persistTransactionUseCase(TransactionRepository repository) {
		return new PersistTransactionUseCase(repository);
	}

	public static void main(String[] args) {
		SpringApplication.run(BudgetingApplication.class, args);
	}
}
