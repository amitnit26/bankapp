package com.learning.bank;

import java.util.HashMap;
import java.util.Map;

public class Bank {

    private Map<Integer, BankAccount> accounts = new HashMap<>();

    // Create Savings Account
    public void createSavingsAccount(int accountNumber,
                                     String name,
                                     double balance,
                                     double minimumBalance,
                                     double interestRate) {

        BankAccount account =
                new SavingsAccounts(accountNumber, name, balance,
                        minimumBalance, interestRate);

        accounts.put(accountNumber, account);

        System.out.println("Savings Account Created Successfully");
    }

    // Create Current Account
    public void createCurrentAccount(int accountNumber,
                                     String name,
                                     double balance,
                                     double overdraftLimit) {

        BankAccount account =
                new CurrentAccount(accountNumber, name,
                        balance, overdraftLimit);

        accounts.put(accountNumber, account);

        System.out.println("Current Account Created Successfully");
    }

    // Search Account
    public BankAccount getAccount(int accountNumber) {
        return accounts.get(accountNumber);
    }

    // Display All Accounts
    public void displayAllAccounts() {
        for (BankAccount acc : accounts.values()) {
            acc.display();
        }
    }
}
