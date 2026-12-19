package com.shravani.banking.entity;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;

@Entity
@DiscriminatorValue("CURRENT")
@Getter
@Setter
@NoArgsConstructor
public class CurrentAccount extends Account {

    @Column(precision = 15, scale = 2)
    private BigDecimal overdraftLimit = new BigDecimal("5000.00");

    public CurrentAccount(String accountNumber, String holderName, BigDecimal initialBalance, BigDecimal overdraftLimit) {
        super(accountNumber, holderName, initialBalance);
        if (overdraftLimit != null) {
            this.overdraftLimit = overdraftLimit;
        }
    }

    @Override
    public void validateWithdrawal(BigDecimal amount) {
        BigDecimal projected = getBalance().subtract(amount);
        if (projected.compareTo(overdraftLimit.negate()) < 0) {
            throw new IllegalArgumentException(
                "Withdrawal exceeds overdraft limit of ₹" + overdraftLimit
            );
        }
    }
}
