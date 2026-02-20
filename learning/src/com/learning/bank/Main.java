package com.learning.bank;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Bank bank = new Bank();
        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Current Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Transfer");
            System.out.println("6. Display Account");
            System.out.println("7. Exit");

            System.out.print("Choose option: ");
            int choice = scanner.nextInt();

            try {

                switch (choice) {

                    case 1:
                        System.out.print("Account Number: ");
                        int sAccNo = scanner.nextInt();
                        System.out.print("Name: ");
                        String sName = scanner.next();
                        System.out.print("Balance: ");
                        double sBalance = scanner.nextDouble();
                        System.out.print("Minimum Balance: ");
                        double minBal = scanner.nextDouble();
                        System.out.print("Interest Rate: ");
                        double rate = scanner.nextDouble();

                        bank.createSavingsAccount(
                                sAccNo, sName, sBalance, minBal, rate);
                        break;

                    case 2:
                        System.out.print("Account Number: ");
                        int cAccNo = scanner.nextInt();
                        System.out.print("Name: ");
                        String cName = scanner.next();
                        System.out.print("Balance: ");
                        double cBalance = scanner.nextDouble();
                        System.out.print("Overdraft Limit: ");
                        double limit = scanner.nextDouble();

                        bank.createCurrentAccount(
                                cAccNo, cName, cBalance, limit);
                        break;

                    case 3:
                        System.out.print("Account Number: ");
                        int depAcc = scanner.nextInt();
                        System.out.print("Amount: ");
                        double depAmt = scanner.nextDouble();

                        bank.getAccount(depAcc).deposit(depAmt);
                        break;

                    case 4:
                        System.out.print("Account Number: ");
                        int witAcc = scanner.nextInt();
                        System.out.print("Amount: ");
                        double witAmt = scanner.nextDouble();

                        bank.getAccount(witAcc).withDrwawAmount(witAmt);
                        break;

                    case 5:
                        System.out.print("From Account: ");
                        int from = scanner.nextInt();
                        System.out.print("To Account: ");
                        int to = scanner.nextInt();
                        System.out.print("Amount: ");
                        double amount = scanner.nextDouble();

                        BankAccount fromAcc = bank.getAccount(from);
                        BankAccount toAcc = bank.getAccount(to);

                        fromAcc.transfer(toAcc, amount);
                        break;

                    case 6:
                        System.out.print("Account Number: ");
                        int accNo = scanner.nextInt();

                        BankAccount account = bank.getAccount(accNo);
                        account.display();
                        account.printTransactionHistory();
                        break;

                    case 7:
                        System.out.println("Exiting...");
                        System.exit(0);

                    default:
                        System.out.println("Invalid Option");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
