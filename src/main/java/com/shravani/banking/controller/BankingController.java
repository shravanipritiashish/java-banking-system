package com.shravani.banking.controller;

import com.shravani.banking.entity.Account;
import com.shravani.banking.entity.TransactionAudit;
import com.shravani.banking.service.BankingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class BankingController {

    private final BankingService bankingService;

    @PostMapping
    public ResponseEntity<Account> createAccount(@RequestBody CreateAccountRequest req) {
        Account created = bankingService.createAccount(
                req.type(), req.accountNumber(), req.holderName(),
                req.initialBalance(), req.overdraftLimit()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{accountNumber}")
    public ResponseEntity<Account> getAccount(@PathVariable String accountNumber) {
        return ResponseEntity.ok(bankingService.getAccount(accountNumber));
    }

    @GetMapping("/{accountNumber}/history")
    public ResponseEntity<List<TransactionAudit>> getHistory(@PathVariable String accountNumber) {
        return ResponseEntity.ok(bankingService.getHistory(accountNumber));
    }

    @PostMapping("/{accountNumber}/deposit")
    public ResponseEntity<Account> deposit(@PathVariable String accountNumber,
                                           @RequestBody AmountRequest req) {
        return ResponseEntity.ok(bankingService.deposit(accountNumber, req.amount()));
    }

    @PostMapping("/{accountNumber}/withdraw")
    public ResponseEntity<Account> withdraw(@PathVariable String accountNumber,
                                            @RequestBody AmountRequest req) {
        return ResponseEntity.ok(bankingService.withdraw(accountNumber, req.amount()));
    }

    @PostMapping("/transfer")
    public ResponseEntity<MessageResponse> transfer(@RequestBody TransferRequest req) {
        bankingService.transfer(req.fromAccountNumber(), req.toAccountNumber(), req.amount());
        return ResponseEntity.ok(new MessageResponse("Transfer successful"));
    }

    public record CreateAccountRequest(
            String type,
            String accountNumber,
            String holderName,
            BigDecimal initialBalance,
            BigDecimal overdraftLimit
    ) {}

    public record AmountRequest(BigDecimal amount) {}

    public record TransferRequest(
            String fromAccountNumber,
            String toAccountNumber,
            BigDecimal amount
    ) {}

    public record MessageResponse(String message) {}
}
