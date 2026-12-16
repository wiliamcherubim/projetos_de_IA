package com.spring_ai.test.infrastructure.http;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.spring_ai.test.application.ListTransactionsByCategoryUseCase;
import com.spring_ai.test.application.usecase.PersistTransactionUseCase;
import com.spring_ai.test.domain.Category;
import com.spring_ai.test.infrastructure.http.request.TransactionRequest;
import com.spring_ai.test.infrastructure.http.response.TransactionResponse;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final PersistTransactionUseCase persistTransactionUseCase;
    private final ListTransactionsByCategoryUseCase listTransactionsByCategoryUseCase;
    private final ChatClient chatClient;

    public TransactionController(
            PersistTransactionUseCase persistTransactionUseCase,
            ChatClient.Builder chatClientBuilder,
            ListTransactionsByCategoryUseCase listTransactionsByCategoryUseCase,
            @Value("classpath:/prompts/system-message.st") Resource systemPrompt) {
        this.persistTransactionUseCase = persistTransactionUseCase;
        this.listTransactionsByCategoryUseCase = listTransactionsByCategoryUseCase;
        this.chatClient = chatClientBuilder
                .defaultSystem(systemPrompt)
                .defaultTools(persistTransactionUseCase, listTransactionsByCategoryUseCase)
                .build();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransactionResponse createTransaction(@RequestBody TransactionRequest request) {
        var transaction = persistTransactionUseCase.execute(request.toInput());
        return TransactionResponse.from(transaction);
    }

    @GetMapping("/{category}")
    public List<TransactionResponse> readTransactions(@PathVariable Category category) {
        return listTransactionsByCategoryUseCase.execute(category)
                .stream()
                .map(TransactionResponse::from)
                .toList();
    }

    @PostMapping(value = "/ai", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String transcribe(@RequestParam("file") MultipartFile file) {
        String contentType = file.getContentType();
        if (contentType == null || contentType.contains("opus") || contentType.equals("application/octet-stream")) {
            contentType = "audio/ogg";
        }
        final String mimeType = contentType;

        return chatClient.prompt()
                .user(u -> u.text("Processe a transação financeira deste áudio:")
                        .media(MimeTypeUtils.parseMimeType(mimeType), file.getResource()))
                .call()
                .content();
    }
}
