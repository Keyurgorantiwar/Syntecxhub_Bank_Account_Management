package com.bank;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Utility class to handle file operations (Serialization and Deserialization)
 * for the Bank Account Management System.
 */
public class FileManager {
    private static final String DATA_FILE = "bank_data.ser";

    /**
     * Saves the entire map of bank accounts to a file.
     * 
     * @param accounts Map containing all active bank accounts
     */
    public static void saveAccounts(Map<Integer, BankAccount> accounts) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(accounts);
            System.out.println("\n[System] Data saved successfully to '" + DATA_FILE + "'.");
        } catch (IOException e) {
            System.err.println("\n[Error] Failed to save accounts data: " + e.getMessage());
        }
    }

    /**
     * Loads the map of bank accounts from the file.
     * 
     * @return Map of account numbers to BankAccount objects, or an empty Map if file not found or empty
     */
    @SuppressWarnings("unchecked")
    public static Map<Integer, BankAccount> loadAccounts() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            System.out.println("\n[System] No existing data file found. Starting with an empty system.");
            return new HashMap<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            Object data = ois.readObject();
            if (data instanceof Map) {
                System.out.println("\n[System] Accounts data loaded successfully from '" + DATA_FILE + "'.");
                return (Map<Integer, BankAccount>) data;
            }
        } catch (FileNotFoundException e) {
            System.out.println("\n[System] No existing data file found. Starting with an empty system.");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("\n[Error] Failed to load data file. It may be corrupted. Starting with an empty system.");
            System.err.println("[Details] " + e.getMessage());
        }
        return new HashMap<>();
    }
}
