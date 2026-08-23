package project.budgeting;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;


@SpringBootTest
@EnabledIfEnvironmentVariable(
        named = "GEMINI_API_KEY",
        matches = ".+"
)
public class ToolCallingIT {
    @Autowired
    private ChatModel chatModel;

    static class MathTools {
        @Tool(description = "soma dois números, a e b")
        public int sum(int a, int b) {
            return a + b;
        }
        @Tool(description = "substrai dois números, a e b")
        public int diff(int a, int b) {
            return a - b;
        }
    }

    @Test
    void shouldExecuteSumWhenPrompt(){
        var chatClient = ChatClient.builder(chatModel)
                .defaultSystem("Você é um matemático")
                .defaultTools(new MathTools())
                .build();

        var response = chatClient
                .prompt("Some 10 mais 20 depois subtraia 30 do resultado anterior. Depois mostre o resultado final sem explicação")

                .call().content();

        assertThat(response).contains("0");
        System.out.println(response);
    }
}
