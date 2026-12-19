package com.shravani.banking.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Entity
@DiscriminatorValue("SAVINGS")
@NoArgsConstructor
public class SavingsAccount extends Account {

    public static final BigDecimal MIN_BALANCE = new BigDecimal("1000.00");

    public SavingsAccount(String accountNumber, String holderName, BigDecimal initialBalance) {
        super(accountNumber, holderName, initialBalance);
    }

    @Override
    public void validateWithdrawal(BigDecimal amount) {
        if (getBalance().subtract(amount).compareTo(MIN_BALANCE) < 0) {
            throw new IllegalArgumentException(
                "Savings account must maintain a minimum balance of ₹" + MIN_BALANCE
            );
        }
    }
}
