package com.learning.bank;


public class SavingsAccounts extends BankAccount {

    private double minimumBalance;
    private double annualInterestRate;

    public SavingsAccounts(int accountNumber,
                           String accountHolderName,
                           double balance,
                           double minimumBalance,
                           double annualInterestRate) {

        super(accountNumber, accountHolderName, balance);
        this.minimumBalance = minimumBalance;
        this.annualInterestRate = annualInterestRate;
    }

    @Override
    public void withDrwawAmount(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Withdraw amount must be positive");
        }

        if (balance - amount < minimumBalance) {
            throw new IllegalArgumentException(
                    "Cannot withdraw. Minimum balance must be maintained: " + minimumBalance);
        }

        balance -= amount;
        transactionHistory.add(
                new Transaction(TransactionType.WITHDRAW, amount, balance)
        );
    }

    public void addMonthlyInterest() {
        double monthlyInterest = (balance * annualInterestRate) / 12 / 100;
        balance += monthlyInterest;
        transactionHistory.add(
                new Transaction(TransactionType.INTEREST,
                        monthlyInterest,
                        balance)
        );
    }
}
