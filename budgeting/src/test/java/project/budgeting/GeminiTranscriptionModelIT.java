package project.budgeting;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.content.Media;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;
import org.springframework.util.MimeTypeUtils;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@EnabledIfEnvironmentVariable(
        named = "GEMINI_API_KEY",
        matches = ".+"
)
public class GeminiTranscriptionModelIT {

    private final ChatClient chatClient;

    @Autowired
    public GeminiTranscriptionModelIT(ChatModel chatModel) {
        this.chatClient = ChatClient.builder(chatModel).build();
    }

    @ParameterizedTest
    @CsvSource({
            "audio1.m4a, 80 reais",
            "audio2.m4a, 40 reais",
            "audio3.m4a, 120 reais",
            "audio4.m4a, 90 reais",
            "audio5.m4a, 200 reais",
            "audio6.m4a, 60 reais"
    })
    void shouldContainExpectedKeywordsWhenAudioFilesAreProcessed(
            String audioFileName,
            String expectedKeyword) {

        var recording = new ClassPathResource("audio/" + audioFileName);

        var response = chatClient.prompt()
                .user(user -> user
                        .text("""
                                Transcreva este áudio em português brasileiro.
                                Retorne somente o texto transcrito.
                                """)
                        .media(new Media(
                                MimeTypeUtils.parseMimeType("audio/mp4"),
                                recording
                        )))
                .call()
                .content();

        System.out.println(response);

        assertThat(response)
                .isNotBlank()
                .containsIgnoringCase(expectedKeyword);
    }
}
