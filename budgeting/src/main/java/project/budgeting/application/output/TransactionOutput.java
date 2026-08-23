package project.budgeting.application.output;


import project.budgeting.domain.Transaction;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record TransactionOutput(String id, String description, double amount, String category) {
    public static TransactionOutput from(Transaction transaction) {
        return new TransactionOutput(transaction.getId().toString(),
                transaction.getDescription(),
                BigDecimal.valueOf(transaction.getAmount()).setScale(2, RoundingMode.HALF_UP).doubleValue(),
                transaction.getCategory().name());
    }
}
