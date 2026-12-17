
package dev.vam.spring_ai_workshop.multimodal;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ImageDetection {

    private final ChatClient chatClient;

    @Value("classpath:/images/nature.png")
    private Resource sampleImage;

    public ImageDetection(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @GetMapping("/image-to-text")
    public String imageToText() {

        return chatClient.prompt()
                .user(u -> {
                    u.text("Can you please describe the image provided?");
                    u.media(MimeTypeUtils.IMAGE_PNG, sampleImage);
                })
                .call()
                .content();
    }
}
