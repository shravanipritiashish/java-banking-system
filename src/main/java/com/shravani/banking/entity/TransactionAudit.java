package com.shravani.banking.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "transaction_audit")
@Getter
@NoArgsConstructor
public class TransactionAudit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, updatable = false)
    private String transactionId;

    @Column(nullable = false, updatable = false)
    private String type; // DEPOSIT, WITHDRAWAL, TRANSFER

    @Column(updatable = false)
    private String sourceAccountNumber;

    @Column(updatable = false)
    private String targetAccountNumber;

    @Column(nullable = false, precision = 15, scale = 2, updatable = false)
    private BigDecimal amount;

    @Column(nullable = false, updatable = false)
    private LocalDateTime timestamp;

    public TransactionAudit(String type, String sourceAccountNumber, String targetAccountNumber, BigDecimal amount) {
        this.transactionId = UUID.randomUUID().toString();
        this.type = type;
        this.sourceAccountNumber = sourceAccountNumber;
        this.targetAccountNumber = targetAccountNumber;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
    }
}
