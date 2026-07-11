package com.bank;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Service class that handles the core banking logic and manages the database of accounts.
 */
public class BankService {
    private Map<Integer, BankAccount> accounts;
    private int nextAccountNumber;

    // Custom Exceptions for robust banking logic
    public static class BankException extends Exception {
        public BankException(String message) {
            super(message);
        }
    }

    public static class AccountNotFoundException extends BankException {
        public AccountNotFoundException(int accNum) {
            super("Account number " + accNum + " does not exist.");
        }
    }

    public static class InsufficientFundsException extends BankException {
        public InsufficientFundsException(int accNum, double current, double requested) {
            super("Insufficient funds in account " + accNum + ". Balance: $" + String.format("%.2f", current) + ", Requested: $" + String.format("%.2f", requested));
        }
    }

    public static class InvalidAmountException extends BankException {
        public InvalidAmountException(String message) {
            super(message);
        }
    }

    /**
     * Constructor for BankService. Loads accounts from storage and calculates the next account number.
     */
    public BankService() {
        loadData();
    }

    /**
     * Creates a new bank account.
     * 
     * @param name           Holder name (validated in Main)
     * @param mobile         10-digit mobile number (validated in Main)
     * @param initialDeposit Initial balance
     * @param accountType    Savings or Current
     * @return The newly created BankAccount
     * @throws InvalidAmountException If initial deposit is less than 0
     */
    public BankAccount createAccount(String name, String mobile, double initialDeposit, String accountType) throws InvalidAmountException {
        if (initialDeposit < 0) {
            throw new InvalidAmountException("Initial deposit cannot be negative.");
        }
        
        int accNum = nextAccountNumber++;
        BankAccount newAccount = new BankAccount(accNum, name, mobile, initialDeposit, accountType);
        accounts.put(accNum, newAccount);
        
        // Auto-save on account creation
        saveData();
        return newAccount;
    }

    /**
     * Deposits money into an account.
     * 
     * @param accNum Account number
     * @param amount Amount to deposit
     * @throws AccountNotFoundException If account does not exist
     * @throws InvalidAmountException    If deposit amount is non-positive
     */
    public void deposit(int accNum, double amount) throws AccountNotFoundException, InvalidAmountException {
        BankAccount account = getAccount(accNum);
        if (amount <= 0) {
            throw new InvalidAmountException("Deposit amount must be greater than zero.");
        }
        account.deposit(amount);
        saveData();
    }

    /**
     * Withdraws money from an account.
     * 
     * @param accNum Account number
     * @param amount Amount to withdraw
     * @throws AccountNotFoundException    If account does not exist
     * @throws InsufficientFundsException If withdrawal exceeds current balance
     * @throws InvalidAmountException     If withdrawal amount is non-positive
     */
    public void withdraw(int accNum, double amount) throws AccountNotFoundException, InsufficientFundsException, InvalidAmountException {
        BankAccount account = getAccount(accNum);
        if (amount <= 0) {
            throw new InvalidAmountException("Withdrawal amount must be greater than zero.");
        }
        if (account.getBalance() < amount) {
            throw new InsufficientFundsException(accNum, account.getBalance(), amount);
        }
        account.withdraw(amount);
        saveData();
    }

    /**
     * Deletes a bank account.
     * 
     * @param accNum Account number
     * @return True if deleted, false otherwise
     * @throws AccountNotFoundException If account does not exist
     */
    public void deleteAccount(int accNum) throws AccountNotFoundException {
        if (!accounts.containsKey(accNum)) {
            throw new AccountNotFoundException(accNum);
        }
        accounts.remove(accNum);
        saveData();
    }

    /**
     * Retrieves a bank account by account number.
     * 
     * @param accNum Account number
     * @return BankAccount object
     * @throws AccountNotFoundException If account does not exist
     */
    public BankAccount getAccount(int accNum) throws AccountNotFoundException {
        BankAccount account = accounts.get(accNum);
        if (account == null) {
            throw new AccountNotFoundException(accNum);
        }
        return account;
    }

    /**
     * Returns a list of all accounts.
     */
    public List<BankAccount> getAllAccounts() {
        return new ArrayList<>(accounts.values());
    }

    /**
     * Saves the current accounts database to storage.
     */
    public void saveData() {
        FileManager.saveAccounts(accounts);
    }

    /**
     * Loads the accounts database from storage and computes the next account number sequence.
     */
    public void loadData() {
        this.accounts = FileManager.loadAccounts();
        
        // Determine the next account number dynamically
        int maxAccountNumber = 10000; // Base starting point is 10001
        for (int accNum : accounts.keySet()) {
            if (accNum > maxAccountNumber) {
                maxAccountNumber = accNum;
            }
        }
        this.nextAccountNumber = maxAccountNumber + 1;
    }

    /**
     * Generates and prints summary reports.
     */
    public void printReports() {
        System.out.println("\n=============================================");
        System.out.println("            BANK SYSTEM REPORTS              ");
        System.out.println("=============================================");
        
        int totalAccounts = accounts.size();
        System.out.printf("Total Active Accounts: %d\n", totalAccounts);
        
        if (totalAccounts == 0) {
            System.out.println("Total Bank Balance:   $0.00");
            System.out.println("Highest Balance Acc:  N/A");
            System.out.println("Lowest Balance Acc:   N/A");
            System.out.println("=============================================");
            return;
        }

        double totalBalance = 0;
        BankAccount highestBalAcc = null;
        BankAccount lowestBalAcc = null;

        for (BankAccount acc : accounts.values()) {
            totalBalance += acc.getBalance();
            
            if (highestBalAcc == null || acc.getBalance() > highestBalAcc.getBalance()) {
                highestBalAcc = acc;
            }
            if (lowestBalAcc == null || acc.getBalance() < lowestBalAcc.getBalance()) {
                lowestBalAcc = acc;
            }
        }

        System.out.printf("Total Bank Balance:   $%,.2f\n", totalBalance);
        System.out.printf("Highest Balance Acc:  #%d (%s) - $%,.2f\n", 
                highestBalAcc.getAccountNumber(), highestBalAcc.getAccountHolderName(), highestBalAcc.getBalance());
        System.out.printf("Lowest Balance Acc:   #%d (%s) - $%,.2f\n", 
                lowestBalAcc.getAccountNumber(), lowestBalAcc.getAccountHolderName(), lowestBalAcc.getBalance());
        System.out.println("=============================================");
    }
}
