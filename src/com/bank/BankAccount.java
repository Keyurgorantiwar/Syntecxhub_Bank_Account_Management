package com.bank;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer's bank account.
 * Implements Serializable for local file storage.
 */
public class BankAccount implements Serializable {
    private static final long serialVersionUID = 1L;

    private int accountNumber;
    private String accountHolderName;
    private String mobileNumber;
    private double balance;
    private String accountType; // "Savings" or "Current"
    private ArrayList<Transaction> transactionHistory;

    /**
     * Constructor to initialize a new bank account.
     * 
     * @param accountNumber     Unique auto-generated account number
     * @param accountHolderName Name of the account holder
     * @param mobileNumber      10-digit mobile number
     * @param initialDeposit    Initial deposit amount
     * @param accountType       Savings or Current
     */
    public BankAccount(int accountNumber, String accountHolderName, String mobileNumber, double initialDeposit, String accountType) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.mobileNumber = mobileNumber;
        this.balance = initialDeposit;
        this.accountType = accountType;
        this.transactionHistory = new ArrayList<>();
        
        // Add initial deposit transaction to history
        addTransaction(new Transaction("INITIAL_DEPOSIT", initialDeposit, initialDeposit));
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountType() {
        return accountType;
    }

    public ArrayList<Transaction> getTransactionHistory() {
        return transactionHistory;
    }

    /**
     * Performs a deposit. Updates the balance and logs the transaction.
     * 
     * @param amount Positive deposit amount
     */
    public void deposit(double amount) {
        this.balance += amount;
        addTransaction(new Transaction("DEPOSIT", amount, this.balance));
    }

    /**
     * Performs a withdrawal. Updates the balance and logs the transaction.
     * 
     * @param amount Positive withdrawal amount
     */
    public void withdraw(double amount) {
        this.balance -= amount;
        addTransaction(new Transaction("WITHDRAWAL", amount, this.balance));
    }

    /**
     * Adds a transaction to the history.
     */
    public void addTransaction(Transaction transaction) {
        this.transactionHistory.add(transaction);
    }

    @Override
    public String toString() {
        return String.format("Account No: %-10d | Holder: %-20s | Mobile: %-12s | Type: %-8s | Balance: $%-10.2f", 
                accountNumber, accountHolderName, mobileNumber, accountType, balance);
    }
}
