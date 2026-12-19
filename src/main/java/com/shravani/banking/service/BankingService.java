package com.shravani.banking.service;

import com.shravani.banking.entity.Account;
import com.shravani.banking.entity.CurrentAccount;
import com.shravani.banking.entity.SavingsAccount;
import com.shravani.banking.entity.TransactionAudit;
import com.shravani.banking.exception.AccountNotFoundException;
import com.shravani.banking.repository.AccountRepository;
import com.shravani.banking.repository.TransactionAuditRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BankingService {

    private final AccountRepository accountRepository;
    private final TransactionAuditRepository auditRepository;

    @Transactional
    public Account createAccount(String type, String accountNumber, String holderName,
                                 BigDecimal initialBalance, BigDecimal overdraftLimit) {
        if (accountRepository.existsByAccountNumber(accountNumber)) {
            throw new IllegalArgumentException("Account number already exists: " + accountNumber);
        }
        Account account = switch (type.toUpperCase()) {
            case "SAVINGS" -> new SavingsAccount(accountNumber, holderName, initialBalance);
            case "CURRENT" -> new CurrentAccount(accountNumber, holderName, initialBalance, overdraftLimit);
            default -> throw new IllegalArgumentException("Invalid account type. Use SAVINGS or CURRENT.");
        };
        return accountRepository.save(account);
    }

    public Account getAccount(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found: " + accountNumber));
    }

    public List<TransactionAudit> getHistory(String accountNumber) {
        getAccount(accountNumber);
        return auditRepository.findBySourceAccountNumberOrTargetAccountNumberOrderByTimestampDesc(
                accountNumber, accountNumber
        );
    }

    @Transactional
    public Account deposit(String accountNumber, BigDecimal amount) {
        validatePositiveAmount(amount);
        Account account = getAccount(accountNumber);
        account.setBalance(account.getBalance().add(amount));
        auditRepository.save(new TransactionAudit("DEPOSIT", null, accountNumber, amount));
        return accountRepository.save(account);
    }

    @Transactional
    public Account withdraw(String accountNumber, BigDecimal amount) {
        validatePositiveAmount(amount);
        Account account = getAccount(accountNumber);
        account.validateWithdrawal(amount);
        account.setBalance(account.getBalance().subtract(amount));
        auditRepository.save(new TransactionAudit("WITHDRAWAL", accountNumber, null, amount));
        return accountRepository.save(account);
    }

    @Transactional
    public void transfer(String fromAccountNumber, String toAccountNumber, BigDecimal amount) {
        validatePositiveAmount(amount);
        if (fromAccountNumber.equals(toAccountNumber)) {
            throw new IllegalArgumentException("Source and target accounts must be different.");
        }
        Account source = getAccount(fromAccountNumber);
        Account target = getAccount(toAccountNumber);

        source.validateWithdrawal(amount);
        source.setBalance(source.getBalance().subtract(amount));
        target.setBalance(target.getBalance().add(amount));

        accountRepository.save(source);
        accountRepository.save(target);
        auditRepository.save(new TransactionAudit("TRANSFER", fromAccountNumber, toAccountNumber, amount));
    }

    private void validatePositiveAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
    }
}
