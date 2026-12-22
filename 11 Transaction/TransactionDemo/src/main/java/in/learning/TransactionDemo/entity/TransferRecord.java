package in.learning.TransactionDemo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor

public class TransferRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long fromAccount;

    private Long toAccount;

    private BigDecimal amount;

    private LocalDateTime transferredAt;


    public TransferRecord(Long fromAccount, Long toAccount, BigDecimal amount, LocalDateTime transferredAt) {
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.amount = amount;
        this.transferredAt = transferredAt;
    }
}
