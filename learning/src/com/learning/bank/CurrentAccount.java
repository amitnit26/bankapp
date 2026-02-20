package com.learning.bank;

public class CurrentAccount extends BankAccount {

    private double overdraftLimit;

    public CurrentAccount(int accountNumber,
                          String accountHolderName,
                          double balance,
                          double overdraftLimit) {

        super(accountNumber, accountHolderName, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withDrwawAmount(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Withdraw amount must be positive");
        }

        if (balance - amount < -overdraftLimit) {
            throw new IllegalArgumentException(
                    "Overdraft limit exceeded. Limit: " + overdraftLimit);
        }

        balance -= amount;
        transactionHistory.add(
                new Transaction(TransactionType.WITHDRAW, amount, balance)
        );
    }
}
