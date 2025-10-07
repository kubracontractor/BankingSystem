package com.example.bank;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;

public class User implements Observer {
    private String id;
    private String username;
    private String passwordHash; // store hashed password instead

    public User(String username, String password) {
        this.id = UUID.randomUUID().toString();
        this.username = username;
        this.passwordHash = hashPassword(password);
    }

    // Hash the password using SHA-256
    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashedBytes = md.digest(password.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : hashedBytes) {
                sb.append(String.format("%02x", b)); // convert byte to hex
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Hashing algorithm not found");
        }
    }

    // Validate login attempt
    public boolean checkPassword(String password) {
        String attemptHash = hashPassword(password);
        return attemptHash.equals(this.passwordHash);
    }

    public String getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    @Override
    public String toString() {
        return "User{" +
                "id='" + id + '\'' +
                ", username='" + username + '\'' +
                '}';
    }

    @Override
    public void update(String message) {
        System.out.println("Notification for " + username + ": " + message);
    }

}
