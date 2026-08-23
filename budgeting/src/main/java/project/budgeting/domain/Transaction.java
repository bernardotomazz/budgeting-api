package project.budgeting.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;
@AllArgsConstructor
@Getter
public class Transaction {
    private UUID id;
    private String description;
    private long amount;
    private Category category;

    public Transaction(String description, long amount, Category category) {
        this.id = UUID.randomUUID();
        this.description = description;
        this.amount = amount;
        this.category = category;
    }
}
