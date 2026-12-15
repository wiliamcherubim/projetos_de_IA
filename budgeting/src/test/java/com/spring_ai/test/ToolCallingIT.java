package com.spring_ai.test;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@EnabledIfEnvironmentVariable(named = "GEMINI_API_KEY", matches = ".+")
public class ToolCallingIT {

    @Autowired
    GoogleGenAiChatModel geminiAiChatModel;

    static class MathTools {
        @Tool(description = "Soma dois números inteiros")
        public int sum(int a, int b) {
            System.out.println("Executando ferramenta SUM: " + a + " + " + b);
            return a + b;
        }

        @Tool(description = "Subtrai dois números inteiros")
        public int diff(int a, int b) {
            System.out.println("Executando ferramenta DIFF: " + a + " - " + b);
            return a - b;
        }
    }

    @Test
    void should_executeSum_when_prompted() {
        var chatClient = ChatClient.builder(geminiAiChatModel)
                .defaultSystem("Você é um matemático. Use sempre as ferramentas disponíveis para calcular.")
                .defaultTools(new MathTools())
                .build();

        var response = chatClient.prompt("Soma 10 mais 20. Depois subtraia 30 do resultado anterior. Exiba sem mais explicações.")
                .call()
                .content();

        assertThat(response).contains("0");
        System.out.println("Resposta final: " + response);
    }
}
