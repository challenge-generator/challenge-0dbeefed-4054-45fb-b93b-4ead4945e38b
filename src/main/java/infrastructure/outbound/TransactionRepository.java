package infrastructure.outbound;

import domain.model.Transaction;
import domain.port.out.TransactionRepositoryPort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long>, TransactionRepositoryPort {
    @Override
    default Transaction save(Transaction transaction) {
        return save(transaction);
    }

    @Override
    default Optional<Transaction> findById(Long id) {
        return findById(id);
    }

    @Override
    default List<Transaction> findAll() {
        return findAll();
    }

    @Override
    default void deleteById(Long id) {
        deleteById(id);
    }
}