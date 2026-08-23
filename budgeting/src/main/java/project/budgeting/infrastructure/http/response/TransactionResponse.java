package project.budgeting.infrastructure.http.response;

import project.budgeting.application.output.TransactionOutput;

public record TransactionResponse(String id, String description,double amount, String category) {
    public static TransactionResponse from(TransactionOutput transaction) {
        return new TransactionResponse(transaction.id(), transaction.description(), transaction.amount(), transaction.category());
    }
}
