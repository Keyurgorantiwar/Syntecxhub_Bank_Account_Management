package com.bank;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

/**
 * Represents a financial transaction (Deposit or Withdrawal) in the bank system.
 * Implements Serializable to allow storing in a file.
 */
public class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String transactionId;
    private final String timestamp;
    private final String type;
    private final double amount;
    private final double postBalance;

    /**
     * Constructor for creating a new Transaction.
     * Generates a unique transaction ID and captures the current time.
     * 
     * @param type        The type of transaction (DEPOSIT or WITHDRAWAL)
     * @param amount      The transaction amount
     * @param postBalance The balance after this transaction is completed
     */
    public Transaction(String type, double amount, double postBalance) {
        this.transactionId = "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        this.type = type;
        this.amount = amount;
        this.postBalance = postBalance;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public double getPostBalance() {
        return postBalance;
    }

    @Override
    public String toString() {
        return String.format("%-15s | %-19s | %-12s | $%-11.2f | $%-11.2f", 
                transactionId, timestamp, type, amount, postBalance);
    }
}
