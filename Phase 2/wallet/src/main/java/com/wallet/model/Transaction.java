package com.wallet.model;

public class Transaction {
  String action;
  int amount;

  public String getAction() {
    return action;
  }

  public void setAction(String actionString) {
    this.action = actionString;
  }

  public int getAmount() {
    return amount;
  }

  public void setAmount(int amount) {
    this.amount = amount;
  }
}
