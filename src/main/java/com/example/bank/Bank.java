package com.example.bank;

import java.util.ArrayList;
import java.util.List;

public class Bank {

    // Step 1: Create a private static instance of Bank (only one will exist)
    private static Bank instance;

    // Step 2: Store all users and accounts
    private List<User> users;
    private List<Account> accounts;

    // Step 3: Private constructor (prevents others from using new Bank())
    private Bank() {
        users = new ArrayList<>();
        accounts = new ArrayList<>();
    }

    // Step 4: Public method to get the single instance
    public static Bank getInstance() {
        if (instance == null) {
            instance = new Bank();  // create if not already created
        }
        return instance;  // return the only instance
    }

    // Step 5: Methods to manage users and accounts
    public User registerUser(String username, String password) {
        User newUser = new User(username, password);
        users.add(newUser);
        System.out.println("User registered: " + username);
        return newUser;
    }

    public Account createAccount(User user) {
        Account newAccount = new Account(user);
        accounts.add(newAccount);
        System.out.println("Account created for: " + user.getUsername());
        return newAccount;
    }

    public List<User> getAllUsers() {
        return users;
    }

    public List<Account> getAllAccounts() {
        return accounts;
    }

    public User login(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.checkPassword(password)) {
                System.out.println("Login successful for " + username);
                return user;
            }
        }
        System.out.println("Invalid username or password.");
        return null;
    }

}
