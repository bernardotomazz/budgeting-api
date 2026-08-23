package project.budgeting.application.input;

import lombok.Getter;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import project.budgeting.domain.Category;

@Getter
public class PersistTransactionInput {
    private String description;
    private long amount;
    private Category category;

    public PersistTransactionInput(@ToolParam(description = "Descrição do gasto") String description,
                                   @ToolParam(description = "Valor do gasto") long amount,
                                   @ToolParam(description = "Categoria de um gasto") Category category) {
        this.description = description;
        this.amount = amount;
        this.category = category;
    }
}
