package com.spring_ai.test;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.MediaType;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
public class TranscriptionController {

    private final ChatClient chatClient;

    public TranscriptionController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @PostMapping(value = "/transcribe", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String transcribe(@RequestParam("file") MultipartFile file) {
        var resource = file.getResource();
        
        // Ajusta .opus do WhatsApp para audio/ogg, ou usa o Content-Type enviado na requisição
        String contentType = file.getContentType();
        if (contentType == null || contentType.contains("opus") || contentType.equals("application/octet-stream")) {
            contentType = "audio/ogg";
        }
        final String mimeType = contentType;

        return this.chatClient.prompt()
                .system("Você é um transcritor de áudio. O áudio está em português brasileiro e tem contexto de compras e gastos financeiros. Transcreva exatamente o que foi dito, sem comentários adicionais.")
                .user(u -> u.text("Transcreva o áudio:")
                            .media(MimeTypeUtils.parseMimeType(mimeType), resource))
                .call()
                .content();
    }
}
