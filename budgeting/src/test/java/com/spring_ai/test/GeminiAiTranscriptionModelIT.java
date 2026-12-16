package com.spring_ai.test;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;
import org.springframework.util.MimeTypeUtils;

@SpringBootTest
@EnabledIfEnvironmentVariable(named = "GEMINI_API_KEY", matches = ".+")
public class GeminiAiTranscriptionModelIT {

    @Autowired
    GoogleGenAiChatModel geminiAiChatModel;

@ParameterizedTest
@CsvSource({
    "padaria, pão",
    "supermercado, leite",
    "Loja_de_roupas, roupa"
})

    public void should_containExpectedKeywords_when_audioFilesAreProcessed(String fileName, String expectedWord) {
        var chatClient = ChatClient.builder(geminiAiChatModel)
                .defaultSystem("Você é um transcritor de áudio. O áudio está em português brasileiro e tem contexto de compras e gastos financeiros. Transcreva exatamente o que foi dito, sem comentários adicionais.")
                .build();

        var recording = new ClassPathResource("audio/" + fileName + ".opus");

        var response = chatClient.prompt()
                .user(u -> u.text("Transcreva o áudio:")
                            .media(MimeTypeUtils.parseMimeType("audio/ogg"), recording))
                .call()
                .content();

        assertThat(response).isNotEmpty();
        assertThat(response).containsIgnoringCase(expectedWord);
        System.out.println("Transcrição (" + fileName + "): " + response);
    }
}
