public class SavingsAccount extends Account {
    private static final double MIN_BALANCE = 1000.0;
    private final double interestRate;

    public SavingsAccount(String accountNumber, String holderName, double initialDeposit, double interestRate) {
        super(accountNumber, holderName, initialDeposit);
        if (initialDeposit < MIN_BALANCE) {
            throw new IllegalArgumentException("SavingsAccount requires a minimum initial deposit of ₹" + MIN_BALANCE);
        }
        if (interestRate < 0) {
            throw new IllegalArgumentException("Interest rate cannot be negative.");
        }
        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }
        if (getBalance() - amount < MIN_BALANCE) {
            throw new InsufficientBalanceException(
                "Withdrawal denied: SavingsAccount must maintain a minimum balance of ₹" + MIN_BALANCE
            );
        }
        super.withdraw(amount);
    }

    public void applyAnnualInterest() {
        double interest = getBalance() * (interestRate / 100.0);
        deposit(interest);
    }

    public double getInterestRate() {
        return interestRate;
    }
}
