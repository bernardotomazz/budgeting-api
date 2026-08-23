package project.budgeting.infrastructure.http.request;

import project.budgeting.application.input.PersistTransactionInput;
import project.budgeting.domain.Category;

public record TransactionRequest(String description,long amount, Category category) {
    public PersistTransactionInput toInput() {
        return new PersistTransactionInput(description, amount, category);
    }
}
