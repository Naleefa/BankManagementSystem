package com.bankingSystem;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankAccount account = new BankAccount("Naleefa", 12345, 1000);

        System.out.println("Welcome to Banking System");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Check Balance");

        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Enter amount: ");
                double depositAmount = sc.nextDouble();
                account.deposit(depositAmount);
                break;

            case 2:
                System.out.print("Enter amount: ");
                double withdrawAmount = sc.nextDouble();
                account.withdraw(withdrawAmount);
                break;

            case 3:
                account.checkBalance();
                break;

            default:
                System.out.println("Invalid Choice");
        }
    }
}