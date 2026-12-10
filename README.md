# Java Banking System

A console-based Object-Oriented Banking Application built in Core Java demonstrating clean domain modeling, custom exception handling, polymorphic account behavior, and in-memory transaction auditing.

## Architecture & OOP Design

- **Encapsulation:** Sensitive fields (`balance`, `accountNumber`) are `private` with no raw balance setter; state changes occur strictly through validated `deposit()` and `withdraw()` methods.
- **Inheritance & Runtime Polymorphism:** `SavingsAccount` (enforces ₹1,000 minimum balance and annual interest calculation) and `CurrentAccount` (supports configurable overdraft limits) override `withdraw()` cleanly.
- **Abstraction & Collections:** `BankService` decouples business operations from `BankServiceImpl`, which uses `HashMap<String, Account>` for O(1) account lookup and `ArrayList<Transaction>` for timestamped audit logs.
- **Custom Exceptions:** Domain-specific checked exception `InsufficientBalanceException` isolates business-rule violations from system errors.

## How to Run Locally

    git clone https://github.com/shravanipritiashish/java-banking-system.git
    cd java-banking-system
    javac *.java
    java Main
