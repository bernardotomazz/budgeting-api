package project.budgeting.application;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;
import project.budgeting.application.input.PersistTransactionInput;
import project.budgeting.application.output.TransactionOutput;
import project.budgeting.domain.Transaction;
import project.budgeting.domain.TransactionRepository;

@Service

public class PersistTransactionUseCase {
    private final TransactionRepository transactionRepository;
    public PersistTransactionUseCase(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }
    @Tool(name = "persist-transaction",description = "Persiste uma nova transação financeira")
    public TransactionOutput execute(PersistTransactionInput persistTransactionInput) {
        var transaction = transactionRepository.save(new Transaction(persistTransactionInput.getDescription(), persistTransactionInput.getAmount(), persistTransactionInput.getCategory()));
        return TransactionOutput.from(transaction);
    }
}
