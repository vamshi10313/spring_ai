package dev.vam.spring_ai_workshop.audio;

import org.springframework.ai.audio.tts.TextToSpeechModel;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AudioGeneration {

    private final TextToSpeechModel speechModel;

    public AudioGeneration(TextToSpeechModel speechModel) {
        this.speechModel = speechModel;
    }

    @GetMapping("/speak")
    public ResponseEntity<byte[]> generateSpeech(
            @RequestParam(defaultValue = "It's a great time to be a Java and Spring Developer") String text) {

        // Generate audio using Gemini
        byte[] audioBytes = speechModel.call(text);

        // Return generated audio
        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=speech.wav")
                .contentType(
                        MediaType.parseMediaType("audio/wav"))
                .body(audioBytes);
    }
}
