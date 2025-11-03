package ma.emsi.bichroujalaleddine.tp3_bichroujalaleddine.llm;

import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.service.AiServices;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class LlmClientForGuideTouristique {

    private final GuideTouristique guide;

    public LlmClientForGuideTouristique() {
        String apiKey = System.getenv("GEMINIKEY");
        ChatModel model = GoogleAiGeminiChatModel.builder()
                .apiKey(apiKey)
                .modelName("gemini-2.5-flash")
                .temperature(0.7)
                .build();
        ChatMemory memory = MessageWindowChatMemory.withMaxMessages(8);

        this.guide = AiServices.builder(GuideTouristique.class)
                .chatModel(model)
                .chatMemory(memory)
                .build();
    }

    public InfosTouristiques envoyer(String lieu, int nb) {
        return guide.chat(lieu, nb);
    }
}