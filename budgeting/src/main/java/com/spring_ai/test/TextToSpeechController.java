package com.spring_ai.test;

import java.util.List;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentConfig;
import com.google.genai.types.PrebuiltVoiceConfig;
import com.google.genai.types.SpeechConfig;
import com.google.genai.types.VoiceConfig;

@RestController
@RequestMapping("/text-to-speech")
public class TextToSpeechController {

    private final Client genAiClient;

    public TextToSpeechController() {
        this.genAiClient = new Client();
    }

    @PostMapping(value = "/synthesize", produces = "audio/wav")
    public ResponseEntity<Resource> synthesize(@RequestBody SynthesizeRequest request) {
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

        var response = genAiClient.models.generateContent(
                "gemini-3.8-flash-lite-tts",
                "Leia em voz alta em português brasileiro: " + request.text(),
                config
        );

        byte[] audio = response.candidates().orElseThrow()
                .getFirst().content().orElseThrow()
                .parts().orElseThrow()
                .getFirst().inlineData().orElseThrow()
                .data().orElseThrow();

        var resource = new ByteArrayResource(audio);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        ContentDisposition.attachment()
                                .filename("output.wav")
                                .build()
                                .toString())
                .body(resource);
    }

    public record SynthesizeRequest(String text) {
    }
}
