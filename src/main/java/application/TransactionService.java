// TODO(reto): archivo stubbeado; implementa los cuerpos.
package application;

import domain.model.Transaction;
import domain.model.TransactionRequest;
import domain.port.in.TransactionServicePort;
import domain.port.out.TransactionRepositoryPort;

import java.time.LocalDateTime;
import java.util.List;

public class TransactionService implements TransactionServicePort {

    private final TransactionRepositoryPort transactionRepository;

    public TransactionService(TransactionRepositoryPort transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Override
    public Transaction createTransaction(TransactionRequest request) {
      throw new UnsupportedOperationException("TODO(reto): createTransaction");
    }

    @Override
    public Transaction getTransactionById(Long id) {
      throw new UnsupportedOperationException("TODO(reto): getTransactionById");
    }

    @Override
    public List<Transaction> getAllTransactions() {
      throw new UnsupportedOperationException("TODO(reto): getAllTransactions");
    }

    @Override
    public void deleteTransaction(Long id) {
      throw new UnsupportedOperationException("TODO(reto): deleteTransaction");
    }

    @Override
    public Transaction updateTransactionFull(Long id, TransactionRequest request) {
      throw new UnsupportedOperationException("TODO(reto): updateTransactionFull");
    }

    @Override
    public Transaction updateTransactionPartial(Long id, TransactionRequest request) {
      throw new UnsupportedOperationException("TODO(reto): updateTransactionPartial");
    }

    private void validateRequest(TransactionRequest request) {
      throw new UnsupportedOperationException("TODO(reto): validateRequest");
    }

    public static class TransactionNotFoundException extends RuntimeException {
        public TransactionNotFoundException(String message) {
            super(message);
        }
    }

    public static class ValidationException extends RuntimeException {
        public ValidationException(String message) {
            super(message);
        }
    }
}