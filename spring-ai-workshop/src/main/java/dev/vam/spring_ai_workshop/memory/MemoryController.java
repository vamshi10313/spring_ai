package dev.vam.spring_ai_workshop.memory;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.EventFilter;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MemoryController {

    private final ChatClient chatClient;

    public MemoryController(
            ChatClient.Builder builder,
            SessionService sessionService) {

        this.chatClient = builder
                .defaultAdvisors(
                        SessionAdvisors.builder(sessionService)
                                .memory(memory -> memory
                                        .eventFilter(EventFilter.lastN(20)))
                                .build())
                .build();
    }

    @GetMapping("/memory")
    public String memory(
            @RequestParam String message,
            @RequestParam String conversationId) {

        return chatClient.prompt()
                .user(message)
                .advisors(
                        SessionAdvisors.session(conversationId))
                .call()
                .content();
    }
}
