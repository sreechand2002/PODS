package com.example.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

//mark class as an Entity
@Entity
//defining class name as Table name
@Table
public class Users {

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  //Defining id as primary key
  @Id
  @Column
  @GeneratedValue(strategy = GenerationType.SEQUENCE)
  private int id;

  @Column
  private String name;

  @Column(unique = true)
  private String email;
}
