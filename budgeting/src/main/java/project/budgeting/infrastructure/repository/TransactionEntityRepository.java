package project.budgeting.infrastructure.repository;

import org.springframework.data.repository.CrudRepository;
import project.budgeting.domain.Category;
import project.budgeting.infrastructure.entity.TransactionEntity;

import java.util.List;
import java.util.UUID;

public interface TransactionEntityRepository extends CrudRepository<TransactionEntity, UUID> {
    List<TransactionEntity> findAllByCategory(Category category);
}
