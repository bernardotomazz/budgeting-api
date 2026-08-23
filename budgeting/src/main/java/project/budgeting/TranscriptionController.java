package project.budgeting;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.content.Media;
import org.springframework.http.MediaType;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
public class TranscriptionController {

    private final ChatClient chatClient;

    public TranscriptionController(ChatModel chatModel) {
        this.chatClient = ChatClient.builder(chatModel).build();
    }

    @PostMapping(
            value = "/transacoes",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public String transcribe(@RequestParam("file") MultipartFile file) {

        var mediaType = file.getContentType() != null
                ? MimeTypeUtils.parseMimeType(file.getContentType())
                : MimeTypeUtils.parseMimeType("audio/mp4");

        return chatClient.prompt()
                .user(user -> user
                        .text("""
                              Transcreva este áudio em português brasileiro.
                              Retorne somente o texto transcrito.
                              """)
                        .media(new Media(mediaType, file.getResource())))
                .call()
                .content();
    }
}