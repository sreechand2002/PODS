package com.wallet.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Table
@Entity
public class Wallet {
  @Id
  @Column
  private int user_id;

  @Column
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
