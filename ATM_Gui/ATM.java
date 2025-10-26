// Program: ATM w/ GUI Interface
// Class: Java (CIT-215) w/ Professor Hoffman
// Author: Matthew Simone
// Due Date: 3/18/2025


// File: ATM.java

import java.text.NumberFormat;
import java.util.Locale;

public class ATM {
    private String accountHolderName;
    private int accountNumber;
    private double balance;
    private NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.US); // This provides formatting in the toString() method**

    // Constructor
    public ATM(String accountHolderName, int accountNumber, double initialBalance) {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    // Deposit method
    public String deposit(double amount) {
        if (amount <= 0) {
            return "Deposit failed: Amount must be positive.";
        }
        balance += amount;
        return "Deposit successful! New balance: " + currencyFormatter.format(balance);
    }

    // Withdraw method
    public String withdraw(double amount) {
        if (amount <= 0) {
            return "Withdrawal failed: Amount must be positive.";
        }
        if (amount > balance) {
            return "Withdrawal failed: Insufficient funds.";
        }
        balance -= amount;
        return "Withdrawal successful! New balance: " + currencyFormatter.format(balance);
    }

    // Getter for account holder's name
    public String getAccountHolderName() {
        return accountHolderName;
    }

    // Getter for account number
    public int getAccountNumber() {
        return accountNumber;
    }

    // Getter for balance
    public double getBalance() {
        return balance;
    }

    // toString method for account summary
    @Override
    public String toString() {
        return "Account Holder: " + accountHolderName + ", Account Number: " + accountNumber +
                ", Balance: " + currencyFormatter.format(balance);
    }
}