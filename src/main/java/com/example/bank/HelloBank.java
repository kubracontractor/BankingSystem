package com.example.bank;

public class HelloBank {
    public static void main(String[] args) {
        System.out.println("Welcome to Banking System with Notifications!");

        Bank bank = Bank.getInstance();

        // Register a user
        User user1 = bank.registerUser("Alice", "password123");

        // Create account for Alice
        Account acc1 = bank.createAccount(user1);

        // Test transactions
        acc1.deposit(300);
        acc1.withdraw(100);
        acc1.withdraw(500); // should fail, no notification
    }
}
