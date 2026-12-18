package dev.vam.spring_ai_workshop.rag;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rag")
public class ModelsController {

    private final ChatClient chatClient;

    public ModelsController(ChatClient.Builder builder, VectorStore vectorstore) {
        this.chatClient = builder
                .defaultAdvisors(QuestionAnswerAdvisor.builder(vectorstore).build())
                .build();
    }

    @GetMapping("/ask")
    public Models faq(
            @RequestParam(value = "message", defaultValue = "Give me a list of models from OpenAi along with their context window") String question) {

        return chatClient
                .prompt()
                .user(question)
                .call()
                .entity(Models.class);
    }
}
