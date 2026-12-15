package com.spring_ai.test;

import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentConfig;
import com.google.genai.types.PrebuiltVoiceConfig;
import com.google.genai.types.SpeechConfig;
import com.google.genai.types.VoiceConfig;

@EnabledIfEnvironmentVariable(named = "GEMINI_API_KEY", matches = ".+")
public class GeminiAiSpeechModelIT {

    @Test
    public void should_produceAudio_when_textIsProvided() throws IOException {
        // O Client lê automaticamente a variável de ambiente GEMINI_API_KEY
        var client = new Client();

        var config = GenerateContentConfig.builder()
                .responseModalities(List.of("AUDIO"))
                .speechConfig(SpeechConfig.builder()
                        .voiceConfig(VoiceConfig.builder()
                                .prebuiltVoiceConfig(PrebuiltVoiceConfig.builder()
                                        .voiceName("Aoede")
                                        .build())
                                .build())
                        .build())
                .build();

        var response = client.models.generateContent(
                "gemini-3.8-flash-lite-tts",
                "Leia em voz alta em português brasileiro: O valor do litro de leite é de R$ 6,00",
                config
        );

        byte[] audioBytes = response.candidates().orElseThrow()
                .getFirst().content().orElseThrow()
                .parts().orElseThrow()
                .getFirst().inlineData().orElseThrow()
                .data().orElseThrow();

        assertThat(audioBytes).hasSizeGreaterThan(1024);

        var tempFile = Files.createTempFile("AUDIO_", ".wav");
        Files.write(tempFile, audioBytes);
        System.out.println("Áudio gerado em: " + tempFile.toAbsolutePath());
    }
}
