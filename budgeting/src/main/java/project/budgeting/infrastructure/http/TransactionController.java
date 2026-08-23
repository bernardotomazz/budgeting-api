package project.budgeting.infrastructure.http;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.content.Media;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import project.budgeting.application.ListTransactionByCategoryUseCase;
import project.budgeting.application.PersistTransactionUseCase;
import project.budgeting.domain.Category;
import project.budgeting.infrastructure.http.request.TransactionRequest;
import project.budgeting.infrastructure.http.response.TransactionResponse;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
    private final PersistTransactionUseCase persistTransactionUseCase;
    private final ListTransactionByCategoryUseCase listTransactionByCategoryUseCase;
    private final ChatClient chatClient;

    public TransactionController(PersistTransactionUseCase persistTransactionUseCase,
                                 ListTransactionByCategoryUseCase listTransactionByCategoryUseCase,
                                 ChatClient.Builder chatClient) {
        this.persistTransactionUseCase = persistTransactionUseCase;
        this.listTransactionByCategoryUseCase = listTransactionByCategoryUseCase;
        this.chatClient = chatClient
                .defaultSystem("""
                Você é um assistente financeiro.

                Ao receber um áudio:
                - transcreva o conteúdo em português brasileiro;
                - extraia descrição, valor e categoria;
                - escolha uma categoria entre GROCERIES, PHARMA e AUTO;
                - use a ferramenta persist-transaction para salvar a transação;
                - informe ao usuário o que foi salvo.

                Nunca invente dados que não estejam no áudio.
                """)
                .defaultTools(persistTransactionUseCase, listTransactionByCategoryUseCase)
                .build();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransactionResponse createTransaction(@RequestBody TransactionRequest request) {
        var transaction = persistTransactionUseCase.execute(request.toInput());
        return TransactionResponse.from(transaction);
    }

    @GetMapping("/{category}")
    @ResponseStatus(HttpStatus.OK)
    public List<TransactionResponse> readTransactions(@PathVariable Category category) {
        return listTransactionByCategoryUseCase.execute(category).stream()
                .map(TransactionResponse::from).toList();
    }

    @PostMapping(value = "/ai", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String transcribe(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            throw new IllegalArgumentException("O arquivo de áudio não pode estar vazio");
        }
        var contentType = file.getContentType() != null
                ? file.getContentType()
                : "audio/mp4";
        return chatClient.prompt()
                .user(user -> user
                        .text("Registre a transação presente neste áudio.")
                        .media(new Media(
                                MimeTypeUtils.parseMimeType(contentType),
                                file.getResource()
                        )))
                .call()
                .content();
    }
}
