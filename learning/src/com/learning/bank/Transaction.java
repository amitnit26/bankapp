package com.learning.bank;

import java.time.LocalDateTime;

public class Transaction {

    private static int counter = 1;
    private int relatedAccountNumber;

    private int transactionId;
    private TransactionType type;
    private double amount;
    private double balanceAfterTransaction;
    private LocalDateTime timestamp;

    public Transaction(TransactionType type,
                       double amount,
                       double balanceAfterTransaction,
                       int relatedAccountNumber) {

        this.transactionId = counter++;
        this.type = type;
        this.amount = amount;
        this.balanceAfterTransaction = balanceAfterTransaction;
        this.timestamp = LocalDateTime.now();
        this.relatedAccountNumber = relatedAccountNumber;
    }


    public void printTransaction() {
        System.out.println(
                "ID: " + transactionId +
                        " | Type: " + type +
                        " | Amount: " + amount +
                        " | Balance After: " + balanceAfterTransaction +
                        " | Time: " + timestamp
        );
    }

    public Transaction(TransactionType type,
                       double amount,
                       double balanceAfterTransaction) {

        this(type, amount, balanceAfterTransaction, -1);
    }

}
