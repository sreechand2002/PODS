package com.example.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.List;

//mark class as an Entity
@Entity
//defining class name as Table name
@Table(name = "theatre")
public class Theatre {

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public Theatre() {}

  public Theatre(int id, String name, String lcoation) {
    super();
    this.id = id;
    this.name = name;
    this.lcoation = lcoation;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getLcoation() {
    return lcoation;
  }

  public void setLcoation(String lcoation) {
    this.lcoation = lcoation;
  }

  //Defining id as primary key
  @Id
  @Column(name = "theatre_id")
  @GeneratedValue(strategy = GenerationType.SEQUENCE)
  private int id;

  @Column
  private String name;

  @Column
  private String lcoation;

  @OneToMany(mappedBy = "theatre", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  private List<Show> show;
}
