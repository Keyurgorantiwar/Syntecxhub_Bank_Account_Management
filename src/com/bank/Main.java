package com.bank;

import java.util.List;
import java.util.Scanner;

/**
 * Controller class containing the main method. Handles console interactions,
 * user authentication, input validations, and menus.
 */
public class Main {
    private static final String ADMIN_USER = "admin";
    private static final String ADMIN_PASS = "admin123";
    private static final int MAX_ATTEMPTS = 3;

    private static BankService bankService = new BankService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println(" Welcome to the Bank Account Management System   ");
        System.out.println("=================================================");
        
        // Admin Login Process
        if (!performAdminLogin()) {
            System.out.println("\n[Security Alert] Access denied. Too many failed attempts. Terminating program.");
            System.exit(0);
        }

        System.out.println("\n[Success] Access granted. Welcome, Admin!");

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readIntChoice("Enter your choice (1-11): ");
            
            switch (choice) {
                case 1:
                    handleCreateAccount();
                    break;
                case 2:
                    handleDeposit();
                    break;
                case 3:
                    handleWithdraw();
                    break;
                case 4:
                    handleBalanceInquiry();
                    break;
                case 5:
                    handleSearchAccount();
                    break;
                case 6:
                    handleViewAllAccounts();
                    break;
                case 7:
                    handleDeleteAccount();
                    break;
                case 8:
                    handleTransactionHistory();
                    break;
                case 9:
                    bankService.printReports();
                    break;
                case 10:
                    bankService.saveData();
                    break;
                case 11:
                    System.out.println("\nSaving data before exiting...");
                    bankService.saveData();
                    System.out.println("Thank you for using the Bank Account Management System. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("\n[Error] Invalid choice! Please select an option between 1 and 11.");
            }
        }
        scanner.close();
    }

    /**
     * Admin login validation. Allows up to 3 attempts.
     */
    private static boolean performAdminLogin() {
        System.out.println("\n--- ADMIN LOGIN ---");
        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            System.out.print("Enter Username: ");
            String username = scanner.nextLine().trim();
            System.out.print("Enter Password: ");
            String password = scanner.nextLine().trim();

            if (ADMIN_USER.equals(username) && ADMIN_PASS.equals(password)) {
                return true;
            } else {
                int remaining = MAX_ATTEMPTS - attempt;
                System.out.printf("[Error] Invalid credentials! %d attempt(s) remaining.\n\n", remaining);
            }
        }
        return false;
    }

    /**
     * Prints the primary console menu.
     */
    private static void printMainMenu() {
        System.out.println("\n===== BANK ACCOUNT MANAGEMENT SYSTEM =====");
        System.out.println("1. Create Account");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Balance Inquiry");
        System.out.println("5. Search Account");
        System.out.println("6. View All Accounts");
        System.out.println("7. Delete Account");
        System.out.println("8. Transaction History");
        System.out.println("9. Reports");
        System.out.println("10. Save Data");
        System.out.println("11. Exit");
        System.out.println("===========================================");
    }

    /**
     * Menu choice reader with error checking.
     */
    private static int readIntChoice(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("[Error] Please enter a valid number.");
            }
        }
    }

    /**
     * 1. Action to Create a New Account.
     */
    private static void handleCreateAccount() {
        System.out.println("\n--- Create New Account ---");
        
        String name = readValidName("Enter Account Holder Name: ");
        String mobile = readValidMobile("Enter 10-digit Mobile Number: ");
        
        System.out.println("Select Account Type:");
        System.out.println("1. Savings");
        System.out.println("2. Current");
        int typeChoice = readIntChoice("Enter choice (1-2): ");
        String type = (typeChoice == 2) ? "Current" : "Savings";
        if (typeChoice != 1 && typeChoice != 2) {
            System.out.println("[System Info] Invalid choice. Defaulting to Savings Account.");
        }

        double initialDeposit = readValidDouble("Enter Initial Deposit Amount: $", true);

        try {
            BankAccount account = bankService.createAccount(name, mobile, initialDeposit, type);
            System.out.println("\n[Success] Account created successfully!");
            System.out.println("Generated Account Details:");
            System.out.println("---------------------------------------------");
            System.out.println("Account Number : " + account.getAccountNumber());
            System.out.println("Holder Name    : " + account.getAccountHolderName());
            System.out.println("Mobile Number  : " + account.getMobileNumber());
            System.out.println("Account Type   : " + account.getAccountType());
            System.out.printf("Current Balance: $%,.2f\n", account.getBalance());
            System.out.println("---------------------------------------------");
        } catch (BankService.InvalidAmountException e) {
            System.out.println("\n[Error] Failed to create account: " + e.getMessage());
        }
    }

    /**
     * 2. Action to Deposit Money.
     */
    private static void handleDeposit() {
        System.out.println("\n--- Deposit Money ---");
        int accNum = readIntChoice("Enter Account Number: ");
        double amount = readValidDouble("Enter Deposit Amount: $", true);

        try {
            bankService.deposit(accNum, amount);
            BankAccount account = bankService.getAccount(accNum);
            System.out.println("\n[Success] Deposit successful!");
            System.out.printf("Deposited: $%,.2f | New Balance: $%,.2f\n", amount, account.getBalance());
        } catch (BankService.BankException e) {
            System.out.println("\n[Error] Deposit failed: " + e.getMessage());
        }
    }

    /**
     * 3. Action to Withdraw Money.
     */
    private static void handleWithdraw() {
        System.out.println("\n--- Withdraw Money ---");
        int accNum = readIntChoice("Enter Account Number: ");
        double amount = readValidDouble("Enter Withdrawal Amount: $", true);

        try {
            bankService.withdraw(accNum, amount);
            BankAccount account = bankService.getAccount(accNum);
            System.out.println("\n[Success] Withdrawal successful!");
            System.out.printf("Withdrew: $%,.2f | New Balance: $%,.2f\n", amount, account.getBalance());
        } catch (BankService.BankException e) {
            System.out.println("\n[Error] Withdrawal failed: " + e.getMessage());
        }
    }

    /**
     * 4. Action for Balance Inquiry.
     */
    private static void handleBalanceInquiry() {
        System.out.println("\n--- Balance Inquiry ---");
        int accNum = readIntChoice("Enter Account Number: ");

        try {
            BankAccount account = bankService.getAccount(accNum);
            System.out.println("\n--- Account Details ---");
            System.out.println("Account Number : " + account.getAccountNumber());
            System.out.println("Holder Name    : " + account.getAccountHolderName());
            System.out.println("Account Type   : " + account.getAccountType());
            System.out.printf("Current Balance: $%,.2f\n", account.getBalance());
        } catch (BankService.BankException e) {
            System.out.println("\n[Error] " + e.getMessage());
        }
    }

    /**
     * 5. Action to Search Account.
     */
    private static void handleSearchAccount() {
        System.out.println("\n--- Search Account ---");
        int accNum = readIntChoice("Enter Account Number: ");

        try {
            BankAccount account = bankService.getAccount(accNum);
            System.out.println("\nAccount Found:");
            System.out.println("---------------------------------------------");
            System.out.println("Account Number : " + account.getAccountNumber());
            System.out.println("Holder Name    : " + account.getAccountHolderName());
            System.out.println("Mobile Number  : " + account.getMobileNumber());
            System.out.println("Account Type   : " + account.getAccountType());
            System.out.printf("Current Balance: $%,.2f\n", account.getBalance());
            System.out.println("---------------------------------------------");
        } catch (BankService.BankException e) {
            System.out.println("\n[Error] " + e.getMessage());
        }
    }

    /**
     * 6. Action to View All Accounts in Tabular format.
     */
    private static void handleViewAllAccounts() {
        List<BankAccount> allAccounts = bankService.getAllAccounts();
        
        System.out.println("\n==========================================================================================");
        System.out.println("                                      ALL CUSTOMERS LIST                                  ");
        System.out.println("==========================================================================================");
        System.out.printf("%-12s | %-22s | %-12s | %-12s | %-18s\n", 
                "Account No", "Holder Name", "Mobile No", "Type", "Balance");
        System.out.println("------------------------------------------------------------------------------------------");
        
        if (allAccounts.isEmpty()) {
            System.out.println("                           No bank accounts found in the system.                          ");
        } else {
            for (BankAccount account : allAccounts) {
                System.out.printf("%-12d | %-22s | %-12s | %-12s | $%,-17.2f\n",
                        account.getAccountNumber(),
                        account.getAccountHolderName(),
                        account.getMobileNumber(),
                        account.getAccountType(),
                        account.getBalance());
            }
        }
        System.out.println("==========================================================================================");
    }

    /**
     * 7. Action to Delete Account.
     */
    private static void handleDeleteAccount() {
        System.out.println("\n--- Delete Account ---");
        int accNum = readIntChoice("Enter Account Number: ");

        try {
            BankAccount account = bankService.getAccount(accNum);
            System.out.printf("[Warning] Are you sure you want to delete the account for '%s' (Acc No: %d)?\n",
                    account.getAccountHolderName(), account.getAccountNumber());
            System.out.print("Type 'CONFIRM' to delete, or press Enter to cancel: ");
            String confirmation = scanner.nextLine().trim();

            if ("CONFIRM".equalsIgnoreCase(confirmation)) {
                bankService.deleteAccount(accNum);
                System.out.println("\n[Success] Account deleted successfully.");
            } else {
                System.out.println("\n[System Info] Account deletion cancelled.");
            }
        } catch (BankService.BankException e) {
            System.out.println("\n[Error] Account deletion failed: " + e.getMessage());
        }
    }

    /**
     * 8. Action to Display Transaction History.
     */
    private static void handleTransactionHistory() {
        System.out.println("\n--- View Transaction History ---");
        int accNum = readIntChoice("Enter Account Number: ");

        try {
            BankAccount account = bankService.getAccount(accNum);
            List<Transaction> txns = account.getTransactionHistory();
            
            System.out.println("\n===============================================================================");
            System.out.printf("   TRANSACTION HISTORY FOR ACCOUNT: #%d (%s)\n", 
                    account.getAccountNumber(), account.getAccountHolderName());
            System.out.println("===============================================================================");
            System.out.printf("%-15s | %-19s | %-15s | %-12s | %-12s\n", 
                    "Transaction ID", "Timestamp", "Type", "Amount", "Post Balance");
            System.out.println("-------------------------------------------------------------------------------");
            
            if (txns == null || txns.isEmpty()) {
                System.out.println("                     No transaction records found.                             ");
            } else {
                for (Transaction txn : txns) {
                    System.out.printf("%-15s | %-19s | %-15s | $%-11.2f | $%-11.2f\n",
                            txn.getTransactionId(),
                            txn.getTimestamp(),
                            txn.getType(),
                            txn.getAmount(),
                            txn.getPostBalance());
                }
            }
            System.out.println("===============================================================================");
        } catch (BankService.BankException e) {
            System.out.println("\n[Error] " + e.getMessage());
        }
    }

    // Input Validation Helpers

    /**
     * Validates and reads double amounts. Enforces positive checks if requested.
     */
    private static double readValidDouble(String prompt, boolean mustBePositive) {
        while (true) {
            System.out.print(prompt);
            try {
                double val = Double.parseDouble(scanner.nextLine().trim());
                if (mustBePositive && val <= 0) {
                    System.out.println("[Error] Amount must be greater than zero.");
                    continue;
                }
                return val;
            } catch (NumberFormatException e) {
                System.out.println("[Error] Please enter a valid decimal number.");
            }
        }
    }

    /**
     * Validates name containing alphabets and spaces only.
     */
    private static String readValidName(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("[Error] Name cannot be empty.");
                continue;
            }
            // Alphabets and spaces, length 2 to 50
            if (input.matches("^[a-zA-Z\\s]{2,50}$")) {
                return input;
            } else {
                System.out.println("[Error] Invalid name! Use only letters and spaces (2-50 characters).");
            }
        }
    }

    /**
     * Validates a 10-digit mobile number.
     */
    private static String readValidMobile(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.matches("^\\d{10}$")) {
                return input;
            } else {
                System.out.println("[Error] Invalid mobile number! Must be exactly 10 digits (e.g. 9876543210).");
            }
        }
    }
}
