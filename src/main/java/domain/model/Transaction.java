package domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Transaction(
    Long id,
    String accountId,
    BigDecimal amount,
    TransactionType type,
    TransactionStatus status,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {
    public enum TransactionType {
        DEPOSIT, WITHDRAWAL, TRANSFER
    }

    public enum TransactionStatus {
        PENDING, COMPLETED, FAILED, REVERSED
    }
}