package com.learning.bank;

import java.util.ArrayList;
import java.util.List;

public abstract class BankAccount {
    protected int accountNumber;
    protected String accountHolderName;
    protected double balance;
    protected List<Transaction> transactionHistory;
    //protected double annualInterestRate;


    public BankAccount(int accountNumber, String accountHolderName, Double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.transactionHistory = new ArrayList<>();
    }

    public void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Amount must be positive");
        } else {
            balance = balance + amount;
            transactionHistory.add(
                    new Transaction(TransactionType.DEPOSIT, amount, balance)
            );

        }
    }


    public abstract void withDrwawAmount(double amount);

    public void display() {
        System.out.println("Balance is:" + balance);
    }

    public void printTransactionHistory() {

        System.out.println("Transaction History for Account: " + accountNumber);

        for (Transaction t : transactionHistory) {
            t.printTransaction();
        }
    }

    public double getBalance() {
        return balance;
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "accountNumber=" + accountNumber +
                ", accountHolderName='" + accountHolderName + '\'' +
                ", balance=" + balance +
                '}';
    }


    public void transfer(BankAccount target, double amount) throws InvalidAmountException {

        if (amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive");
        }

        // Withdraw from source
        this.withDrwawAmount(amount);

        // Deposit to target
        target.deposit(amount);

        // Add transfer OUT record in source
        this.transactionHistory.add(
                new Transaction(TransactionType.TRANSFER_OUT,
                        amount,
                        this.balance,
                        target.accountNumber)
        );

        // Add transfer IN record in target
        target.transactionHistory.add(
                new Transaction(TransactionType.TRANSFER_IN,
                        amount,
                        target.balance,
                        this.accountNumber)
        );
    }


}