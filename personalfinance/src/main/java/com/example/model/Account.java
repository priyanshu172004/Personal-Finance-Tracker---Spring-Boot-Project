package com.example.model;

import jakarta.persistence.*;

@Entity
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private double balance;

    @ManyToOne
    private User user;

    @ManyToOne
    private Wallet wallet;

    // Constructors
    public Account() {
    }

    public Account(String name, double balance, User user) {
        this.name = name;
        this.balance = balance;
        this.user = user;
    }

    public Account(String name, double balance, User user, Wallet wallet) {
        this.name = name;
        this.balance = balance;
        this.user = user;
        this.wallet = wallet;
    }

    // Getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Wallet getWallet() {
        return wallet;
    }

    public void setWallet(Wallet wallet) {
        this.wallet = wallet;
    }
}