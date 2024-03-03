package com.example.models;

public class Wallet {
  private int user_id;

  private int balance;

  public int getUser_id() {
    return user_id;
  }

  public Wallet() {}

  public Wallet(int user_id, int balance) {
    super();
    this.user_id = user_id;
    this.balance = balance;
  }

  public void setUser_id(int user_id) {
    this.user_id = user_id;
  }

  public int getBalance() {
    return balance;
  }

  public void setBalance(int balance) {
    this.balance = balance;
  }
}
