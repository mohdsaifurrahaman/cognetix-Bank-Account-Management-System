import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * TASK 2 - Bank Account Management System
 * Cognetix Technology - Java Developer Internship (Foundational Stage)
 *
 * Console app to create and manage multiple bank accounts with deposit,
 * withdraw, balance check, and account view operations.
 */
public class BankAccountSystem {

    // Holds a single bank account
    static class Account {
        String accountNo;
        String holderName;
        double balance;

        Account(String accountNo, String holderName, double balance) {
            this.accountNo = accountNo;
            this.holderName = holderName;
            this.balance = balance;
        }
    }

    private static final List<Account> accounts = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("=================================================");
        System.out.println("       BANK ACCOUNT MANAGEMENT SYSTEM");
        System.out.println("=================================================");

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    createAccount();
                    break;
                case "2":
                    deposit();
                    break;
                case "3":
                    withdraw();
                    break;
                case "4":
                    checkBalance();
                    break;
                case "5":
                    viewAccountDetails();
                    break;
                case "6":
                    listAllAccounts();
                    break;
                case "7":
                    running = false;
                    System.out.println("\nThank you for using Bank Account Management System. Goodbye!");
                    break;
                default:
                    System.out.println("\nInvalid choice. Please select a number between 1 and 7.\n");
            }
        }
        scanner.close();
    }

    // MENU 
    private static void printMenu() {
        System.out.println("\n-------------------------------------------------");
        System.out.println("1. Create Account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Check Balance");
        System.out.println("5. View Account Details");
        System.out.println("6. View All Accounts");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }

    //  CREATE ACCOUNT 
    private static void createAccount() {
        System.out.println("\n--- Create New Account ---");

        String accountNo;
        while (true) {
            System.out.print("Enter Account Number: ");
            accountNo = scanner.nextLine().trim();
            if (accountNo.isEmpty()) {
                System.out.println("Account number cannot be empty. Try again.");
                continue;
            }
            if (findAccount(accountNo) != null) {
                System.out.println("An account with this number already exists. Try a different number.");
                continue;
            }
            break;
        }

        String holderName;
        while (true) {
            System.out.print("Enter Account Holder Name: ");
            holderName = scanner.nextLine().trim();
            if (!holderName.isEmpty()) break;
            System.out.println("Name cannot be empty. Try again.");
        }

        double initialBalance;
        while (true) {
            System.out.print("Enter Initial Balance: ");
            String input = scanner.nextLine().trim();
            try {
                initialBalance = Double.parseDouble(input);
                if (initialBalance < 0) {
                    System.out.println("Initial balance cannot be negative. Try again.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount. Please enter a numeric value.");
            }
        }

        Account account = new Account(accountNo, holderName, initialBalance);
        accounts.add(account);

        System.out.println("\nAccount created successfully!");
        displayAccount(account);
    }

    // DEPOSIT 
    private static void deposit() {
        Account account = selectAccount("\n--- Deposit ---");
        if (account == null) return;

        double amount;
        while (true) {
            System.out.print("Enter amount to deposit: ");
            String input = scanner.nextLine().trim();
            try {
                amount = Double.parseDouble(input);
                if (amount <= 0) {
                    System.out.println("Deposit amount must be positive. Try again.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount. Please enter a numeric value.");
            }
        }

        account.balance += amount;
        System.out.println("\nDeposit successful! New Balance: " + formatMoney(account.balance));
    }

    // WITHDRAW 
    private static void withdraw() {
        Account account = selectAccount("\n--- Withdraw ---");
        if (account == null) return;

        double amount;
        while (true) {
            System.out.print("Enter amount to withdraw: ");
            String input = scanner.nextLine().trim();
            try {
                amount = Double.parseDouble(input);
                if (amount <= 0) {
                    System.out.println("Withdrawal amount must be positive. Try again.");
                    continue;
                }
                if (amount > account.balance) {
                    System.out.println("Insufficient funds. Current balance: " + formatMoney(account.balance));
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount. Please enter a numeric value.");
            }
        }

        account.balance -= amount;
        System.out.println("\nWithdrawal successful! New Balance: " + formatMoney(account.balance));
    }

    // ---------- CHECK BALANCE ----------
    private static void checkBalance() {
        Account account = selectAccount("\n--- Check Balance ---");
        if (account == null) return;

        System.out.println("\nAccount Holder: " + account.holderName);
        System.out.println("Current Balance: " + formatMoney(account.balance));
    }

    // ---------- VIEW ACCOUNT DETAILS ----------
    private static void viewAccountDetails() {
        Account account = selectAccount("\n--- View Account Details ---");
        if (account == null) return;

        displayAccount(account);
    }

    // LIST ALL SAIFUR RAHMAN
    private static void listAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("\nNo accounts found. Please create an account first.");
            return;
        }

        System.out.println("\n############### ALL BANK ACCOUNTS ###############");
        for (Account account : accounts) {
            displayAccount(account);
        }
        System.out.println("Total Accounts: " + accounts.size());
    }

    // HELPERS 
    private static Account selectAccount(String header) {
        if (accounts.isEmpty()) {
            System.out.println("\nNo accounts found. Please create an account first.");
            return null;
        }

        System.out.println(header);
        System.out.print("Enter Account Number: ");
        String accountNo = scanner.nextLine().trim();

        Account account = findAccount(accountNo);
        if (account == null) {
            System.out.println("No account found with number: " + accountNo);
        }
        return account;
    }

    private static Account findAccount(String accountNo) {
        for (Account account : accounts) {
            if (account.accountNo.equalsIgnoreCase(accountNo)) {
                return account;
            }
        }
        return null;
    }

    private static void displayAccount(Account account) {
        System.out.println("\n=================================================");
        System.out.println("Account No   : " + account.accountNo);
        System.out.println("Holder Name  : " + account.holderName);
        System.out.println("Balance      : " + formatMoney(account.balance));
        System.out.println("=================================================");
    }

    private static String formatMoney(double amount) {
        return String.format("%.2f", amount);
    }
}
