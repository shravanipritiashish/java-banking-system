public class CurrentAccount extends Account {
    private final double overdraftLimit;

    public CurrentAccount(String accountNumber, String holderName, double initialDeposit, double overdraftLimit) {
        super(accountNumber, holderName, initialDeposit);
        if (overdraftLimit < 0) {
            throw new IllegalArgumentException("Overdraft limit cannot be negative.");
        }
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }
        double maxWithdrawable = getBalance() + overdraftLimit;
        if (amount > maxWithdrawable) {
            throw new InsufficientBalanceException(
                "Withdrawal of ₹" + amount + " exceeds balance + overdraft limit (₹" + maxWithdrawable + ")."
            );
        }
        if (amount <= getBalance()) {
            super.withdraw(amount);
        } else {
            double remaining = amount - getBalance();
            if (getBalance() > 0) {
                super.withdraw(getBalance());
            }
            System.out.println("Overdraft used: ₹" + remaining);
        }
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }
}
