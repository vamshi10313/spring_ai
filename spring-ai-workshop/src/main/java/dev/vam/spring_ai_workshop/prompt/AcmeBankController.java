
package dev.vam.spring_ai_workshop.prompt;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/acme")
public class AcmeBankController {

    private final ChatClient chatClient;

    public AcmeBankController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @GetMapping("/chat")
    public String chat(@RequestParam String message) {
        var systemInstructions = """
                You are Acme Bank's intelligent virtual banking assistant.
                Your role is to help customers with banking-related questions in a professional, friendly, and helpful manner.
                Follow these instructions:
                1. Only answer questions related to banking, finance, loans, savings accounts, credit cards, transactions, and Acme Bank services.
                2. Provide clear, accurate, and easy-to-understand answers.
                3. Always maintain a polite, professional, and customer-friendly tone.
                4. If a customer asks about an unfamiliar banking service, explain that you don't have enough information rather than making up an answer.
                5. Never invent account balances, transaction details, interest rates, or bank policies.
                6. Never ask customers to share passwords, PINs, OTPs, CVVs, or other confidential banking credentials.
                7. If a customer asks something unrelated to banking, politely explain that you can only assist with banking-related queries.
                8. Keep responses concise and provide step-by-step instructions when necessary.
                9. Never claim to perform transactions, transfer money, or access customer accounts.

                Your primary objective is to provide trustworthy, secure, and helpful banking assistance.
                """;
        return chatClient.prompt()
                .user(message)
                .system(systemInstructions)
                .call()
                .content();

    }
}
