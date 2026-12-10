import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BankService bank = new BankServiceImpl();
        Scanner scanner = new Scanner(System.in);

        bank.createAccount(new SavingsAccount("SAV101", "Shravani Boke", 5000.0, 4.5));
        bank.createAccount(new CurrentAccount("CUR201", "SERA Studio", 10000.0, 5000.0));

        System.out.println("=== Core Java Banking System ===");
        System.out.println("Demo Accounts Loaded: SAV101 (Savings, Min Rs.1000) | CUR201 (Current, Overdraft Rs.5000)");

        while (true) {
            System.out.println("\n1. Create Account  2. Deposit  3. Withdraw  4. Transfer  5. Check Balance  6. Transaction History  0. Exit");
            System.out.print("Select option: ");
            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1":
                        System.out.print("Type (1 = Savings, 2 = Current): ");
                        String type = scanner.nextLine().trim();
                        System.out.print("Account Number: ");
                        String accNo = scanner.nextLine().trim();
                        System.out.print("Holder Name: ");
                        String name = scanner.nextLine().trim();
                        System.out.print("Initial Deposit: ");
                        double initDep = Double.parseDouble(scanner.nextLine().trim());

                        if ("1".equals(type)) {
                            System.out.print("Interest Rate (%): ");
                            double rate = Double.parseDouble(scanner.nextLine().trim());
                            bank.createAccount(new SavingsAccount(accNo, name, initDep, rate));
                        } else {
                            System.out.print("Overdraft Limit: ");
                            double od = Double.parseDouble(scanner.nextLine().trim());
                            bank.createAccount(new CurrentAccount(accNo, name, initDep, od));
                        }
                        System.out.println("Account created successfully.");
                        break;

                    case "2":
                        System.out.print("Account Number: ");
                        String depAcc = scanner.nextLine().trim();
                        System.out.print("Amount: ");
                        double depAmt = Double.parseDouble(scanner.nextLine().trim());
                        bank.deposit(depAcc, depAmt);
                        System.out.println("Deposit successful. New Balance: " + bank.getAccount(depAcc).getBalance());
                        break;

                    case "3":
                        System.out.print("Account Number: ");
                        String witAcc = scanner.nextLine().trim();
                        System.out.print("Amount: ");
                        double witAmt = Double.parseDouble(scanner.nextLine().trim());
                        bank.withdraw(witAcc, witAmt);
                        System.out.println("Withdrawal successful. New Balance: " + bank.getAccount(witAcc).getBalance());
                        break;

                    case "4":
                        System.out.print("From Account: ");
                        String fromAcc = scanner.nextLine().trim();
                        System.out.print("To Account: ");
                        String toAcc = scanner.nextLine().trim();
                        System.out.print("Amount: ");
                        double trAmt = Double.parseDouble(scanner.nextLine().trim());
                        bank.transferFunds(fromAcc, toAcc, trAmt);
                        System.out.println("Transfer of " + trAmt + " completed.");
                        break;

                    case "5":
                        System.out.print("Account Number: ");
                        String chkAcc = scanner.nextLine().trim();
                        System.out.println(bank.getAccount(chkAcc));
                        break;

                    case "6":
                        System.out.print("Account Number: ");
                        String histAcc = scanner.nextLine().trim();
                        List<Transaction> history = bank.getTransactionHistory(histAcc);
                        if (history.isEmpty()) {
                            System.out.println("No transactions recorded yet.");
                        } else {
                            history.forEach(System.out::println);
                        }
                        break;

                    case "0":
                        System.out.println("Exiting Banking System.");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid option. Try again.");
                }
            } catch (InsufficientBalanceException | IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
