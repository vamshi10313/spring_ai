package dev.vam.spring_ai_workshop.multimodal;

import java.util.Map;
import org.springframework.ai.image.ImageModel;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.web.bind.annotation.*;

@RestController
public class ImageGeneration {

    private final ImageModel imageModel;

    public ImageGeneration(ImageModel imageModel) {
        this.imageModel = imageModel;
    }

    @GetMapping("/generate-image")
    public Map<String, Object> generateImage(
            @RequestParam String prompt) {

        ImagePrompt imagePrompt = new ImagePrompt(prompt);

        var imageResponse = imageModel.call(imagePrompt);

        return Map.of("prompt", prompt, "imageResponse", imageResponse);
    }
}