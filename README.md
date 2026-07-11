# Bank Account Management System

A professional, console-based Bank Account Management System built in Core Java using the Collections Framework (HashMap, ArrayList), Exception Handling, and Serialization.

This project is structured specifically to meet internship-level standards, showcasing clean object-oriented design, robust data persistence, validation patterns, and detailed administrative reports.

---

## 🌟 Features

1. **Admin Authentication**: Secure login system with a maximum of 3 authentication attempts.
2. **Create New Account**: Automatically generates unique, sequential account numbers starting from `10001`. Captures the holder's name, mobile number, account type (Savings/Current), and initial deposit.
3. **Deposit Money**: Deposit any positive amount into an existing account with instant balance updates.
4. **Withdraw Money**: Safely withdraw money while verifying the account exists and contains sufficient funds to prevent negative balances.
5. **Balance Inquiry**: View specific account profiles along with their current balance.
6. **Account Search**: Instantly lookup account profiles using the Account Number.
7. **View All Accounts**: Display a formatted tabular registry of all customers currently in the bank.
8. **Delete Account**: Delete accounts from the database after explicit confirmation (`CONFIRM`).
9. **Transaction History**: Automatically tracks every single deposit, withdrawal, and initial setup in an ordered ledger with unique transaction IDs and timestamps.
10. **Data Persistence**: Automatically serializes account data to a local file (`bank_data.ser`) upon any successful transaction, and loads it back seamlessly at application startup.
11. **Administrative Reports**: Generate high-level financial metrics, including:
    - Total active accounts
    - Total combined bank assets
    - Holder with the highest balance
    - Holder with the lowest balance

---

## 📂 Project Structure

```text
bank-account-management-system/
├── compile_and_run.bat   # Windows executable script to compile and run
├── bank_data.ser         # Database file (automatically generated)
└── src/
    └── com/
        └── bank/
            ├── Transaction.java     # Model: Individual ledger transaction entries
            ├── BankAccount.java     # Model: Customer account details and transactions list
            ├── BankService.java     # Service: Core financial calculations and custom exceptions
            ├── FileManager.java     # Utility: Serialization read/write logic
            └── Main.java            # Controller: Menu loops, auth, and regex validation
```

---

## 🚀 Getting Started

### Prerequisites
- Java JDK 8 or higher installed.
- Git (optional, for pushing to repository).

### Running on Windows (Easiest)
1. Clone or download this project to your local machine.
2. Double-click the `compile_and_run.bat` file in the root folder, or execute it in your terminal:
   ```powershell
   .\compile_and_run.bat
   ```

### Running Manually via Command Line
1. **Compile the source files**:
   ```bash
   javac -d bin src/com/bank/*.java
   ```
2. **Run the application**:
   ```bash
   java -cp bin com.bank.Main
   ```

---

## 🔒 Administrative Login Credentials

Upon starting the program, you will be prompted for security credentials:
- **Username**: `admin`
- **Password**: `admin123`

*Note: The application will automatically exit after 3 failed login attempts.*

---

## 🧩 OOP and Engineering Concepts Used

- **Encapsulation**: Critical member fields (such as `balance` and `transactions`) are marked `private` to prevent external modification, accessed solely via secure public methods.
- **Abstraction**: Complex processes such as File I/O serialization and database lookups are abstracted behind simple service interfaces (`BankService` & `FileManager`).
- **Data Persistence**: Utilizes Java **Serialization** (`ObjectOutputStream` & `ObjectInputStream`) to store state in `bank_data.ser`, keeping the ledger intact across execution restarts.
- **Collection Framework**:
  - `HashMap<Integer, BankAccount>`: Provides O(1) time complexity search times for retrieving bank accounts.
  - `ArrayList<Transaction>`: Maintains an ordered history of transactions for each account.
- **Checked Custom Exceptions**: Implements nested subclasses of `Exception` (e.g., `InsufficientFundsException`, `AccountNotFoundException`) for structured error propagation.
