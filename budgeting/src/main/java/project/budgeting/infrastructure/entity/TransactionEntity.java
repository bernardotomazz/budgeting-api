package project.budgeting.infrastructure.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import project.budgeting.domain.Category;
import project.budgeting.domain.Transaction;

import java.util.UUID;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionEntity {
    @Id
    private UUID id;
    private String description;
    private long amount;
    @Enumerated(EnumType.STRING)
    private Category category;

    public static TransactionEntity from(Transaction transaction) {
        return new TransactionEntity(transaction.getId(), transaction.getDescription(), transaction.getAmount(), transaction.getCategory());
    }

    public Transaction toDomain() {
        return new Transaction(this.id, this.description, this.amount, this.category);
    }
}
