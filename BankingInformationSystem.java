import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class BankingInformationSystem {

    static class Account {
        private final String accountNumber;
        private String name;
        private double balance;

        Account(String accountNumber, String name, double openingBalance) {
            this.accountNumber = accountNumber;
            this.name = name;
            this.balance = openingBalance;
        }

        String getAccountNumber() {
            return accountNumber;
        }

        String getName() {
            return name;
        }

        double getBalance() {
            return balance;
        }

        void setName(String name) {
            this.name = name;
        }

        void deposit(double amount) {
            balance += amount;
        }

        boolean withdraw(double amount) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
                return true;
            }
            return false;
        }
    }

    private static final Map<String, Account> accounts = new HashMap<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            showMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    depositMoney();
                    break;
                case 3:
                    withdrawMoney();
                    break;
                case 4:
                    transferMoney();
                    break;
                case 5:
                    checkBalance();
                    break;
                case 6:
                    displayAccount();
                    break;
                case 7:
                    updateAccountName();
                    break;
                case 8:
                    listAccounts();
                    break;
                case 9:
                    System.out.println("Thank you for using the Banking Information System.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please select 1-9.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n========== BANKING INFORMATION SYSTEM ==========");
        System.out.println("1. Create Account");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Transfer Money");
        System.out.println("5. Check Balance");
        System.out.println("6. Display Account Details");
        System.out.println("7. Update Account Name");
        System.out.println("8. List All Accounts");
        System.out.println("9. Exit");
        System.out.println("================================================");
    }

    private static void createAccount() {
        String accountNumber = readNonEmpty("Enter account number: ");

        if (accounts.containsKey(accountNumber)) {
            System.out.println("An account with this number already exists.");
            return;
        }

        String name = readNonEmpty("Enter account holder name: ");
        double openingBalance = readNonNegativeDouble("Enter opening balance: ");

        accounts.put(accountNumber, new Account(accountNumber, name, openingBalance));
        System.out.println("Account created successfully.");
    }

    private static void depositMoney() {
        Account account = findAccount();
        if (account == null) return;

        double amount = readPositiveDouble("Enter deposit amount: ");
        account.deposit(amount);
        System.out.printf("Deposit successful. New balance: %.2f%n", account.getBalance());
    }

    private static void withdrawMoney() {
        Account account = findAccount();
        if (account == null) return;

        double amount = readPositiveDouble("Enter withdrawal amount: ");

        if (account.withdraw(amount)) {
            System.out.printf("Withdrawal successful. New balance: %.2f%n", account.getBalance());
        } else {
            System.out.println("Withdrawal failed. Check the amount and available balance.");
        }
    }

    private static void transferMoney() {
        System.out.print("Enter sender account number: ");
        String senderNumber = scanner.nextLine().trim();

        Account sender = accounts.get(senderNumber);
        if (sender == null) {
            System.out.println("Sender account not found.");
            return;
        }

        System.out.print("Enter receiver account number: ");
        String receiverNumber = scanner.nextLine().trim();

        Account receiver = accounts.get(receiverNumber);
        if (receiver == null) {
            System.out.println("Receiver account not found.");
            return;
        }

        if (senderNumber.equals(receiverNumber)) {
            System.out.println("Sender and receiver accounts must be different.");
            return;
        }

        double amount = readPositiveDouble("Enter transfer amount: ");

        if (sender.withdraw(amount)) {
            receiver.deposit(amount);
            System.out.printf("Transfer successful. Sender balance: %.2f%n",
                    sender.getBalance());
        } else {
            System.out.println("Transfer failed. Insufficient balance or invalid amount.");
        }
    }

    private static void checkBalance() {
        Account account = findAccount();
        if (account == null) return;

        System.out.printf("Current balance: %.2f%n", account.getBalance());
    }

    private static void displayAccount() {
        Account account = findAccount();
        if (account == null) return;

        System.out.println("\n--------- ACCOUNT DETAILS ---------");
        System.out.println("Account Number : " + account.getAccountNumber());
        System.out.println("Account Holder : " + account.getName());
        System.out.printf("Balance        : %.2f%n", account.getBalance());
        System.out.println("-----------------------------------");
    }

    private static void updateAccountName() {
        Account account = findAccount();
        if (account == null) return;

        String newName = readNonEmpty("Enter new account holder name: ");
        account.setName(newName);
        System.out.println("Account name updated successfully.");
    }

    private static void listAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts are available.");
            return;
        }

        System.out.println("\n------------- ALL ACCOUNTS -------------");
        for (Account account : accounts.values()) {
            System.out.printf("Account: %s | Holder: %s | Balance: %.2f%n",
                    account.getAccountNumber(),
                    account.getName(),
                    account.getBalance());
        }
        System.out.println("-----------------------------------------");
    }

    private static Account findAccount() {
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine().trim();

        Account account = accounts.get(accountNumber);
        if (account == null) {
            System.out.println("Account not found.");
        }
        return account;
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static double readPositiveDouble(String prompt) {
        while (true) {
            double value = readDouble(prompt);
            if (value > 0) return value;
            System.out.println("Amount must be greater than zero.");
        }
    }

    private static double readNonNegativeDouble(String prompt) {
        while (true) {
            double value = readDouble(prompt);
            if (value >= 0) return value;
            System.out.println("Amount cannot be negative.");
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }

    private static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) return input;
            System.out.println("This field cannot be empty.");
        }
    }
}
