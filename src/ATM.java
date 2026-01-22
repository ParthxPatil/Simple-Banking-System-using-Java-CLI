import java.util.*;

class ATM {
    final Scanner sc = new Scanner(System.in);
    private boolean execution = true;
    final ACCOUNT account = new ACCOUNT();

    public void run() {
        System.out.println("Welcome to REGIONAL BANK!!\n\nINSERT YOUR CARD");

        while (execution) {
            System.out.println("\nSELECT OPTION:");
            System.out.println("1. CHECK BALANCE\n2. WITHDRAW\n3. DEPOSIT\n4. VIEW TRANSACTION HISTORY\n5. EXIT");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> checkBalance();
                case 2 -> withdraw();
                case 3 -> deposit();
                case 4 -> viewTransactionHistory();
                case 5 -> exit();
                default -> System.out.println("INVALID CHOICE");
            }
        }
    }

    private void checkBalance() {
        if (validatePin()) {
            System.out.println("Your balance is: ₹" + account.balance);
        }
    }

    private void withdraw() {
        if (validatePin()) {
            System.out.print("Enter amount to withdraw: ");
            float amt = sc.nextFloat();
            if (amt > account.balance) {
                System.out.println("Insufficient funds.");
            } else {
                account.balance -= amt;
                account.transactions.add("Withdrawn: ₹" + amt);
                System.out.println("Withdrawn ₹" + amt + " successfully.");
                System.out.println("Account balance is: "+account.balance);
            }
        }
    }

    private void deposit() {
        if (validatePin()) {
            System.out.print("Enter amount to deposit: ");
            float amt = sc.nextFloat();
            account.balance += amt;
            account.transactions.add("Deposited: ₹" + amt);
            System.out.println("Deposited ₹" + amt + " successfully.");
            System.out.println("Account balance is: "+account.balance);
        }
    }

    private void viewTransactionHistory() {
        if (validatePin()) {
            System.out.println("Transaction History:");
            if (account.transactions.isEmpty()) {
                System.out.println("No transactions yet.");
            } else {
                for (String txn : account.transactions) {
                    System.out.println(txn);
                }
            }
        }
    }

    private boolean validatePin() {
        System.out.print("Enter your PIN: ");
        int enteredPin = sc.nextInt();
        if (enteredPin == account.pin) {
            return true;
        } else {
            System.out.println("Invalid PIN!");
            return false;
        }
    }

    private void exit() {
        System.out.println("Thanks for visiting REGIONAL BANK!");
        execution = false;
    }
}