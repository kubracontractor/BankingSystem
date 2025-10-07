package com.example.bank;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Account {
    private String accountNumber;
    private double balance;
    private User owner;
    private List<Observer> observers;

    public Account(User owner) {
        this.accountNumber = UUID.randomUUID().toString().substring(0, 8);
        this.balance = 0.0;
        this.owner = owner;
        this.observers = new ArrayList<>();
        addObserver(owner); // automatically make the account owner an observer
    }

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    private void notifyObservers(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public User getOwner() {
        return owner;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
            notifyObservers("Deposit of $" + amount + " made. New balance: $" + balance);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: $" + amount);
            notifyObservers("Withdrawal of $" + amount + " made. New balance: $" + balance);
        } else {
            System.out.println("Invalid withdrawal amount or insufficient funds.");
        }
    }

    @Override
    public String toString() {
        return "Account{" +
                "accountNumber='" + accountNumber + '\'' +
                ", balance=" + balance +
                ", owner=" + owner.getUsername() +
                '}';
    }
}
