package com.example.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.List;

@Entity
@Table(name = "shows")
public class Show {
  //Defining id as primary key
  @Id
  @Column(name = "show_id")
  @GeneratedValue(strategy = GenerationType.SEQUENCE)
  private int id;

  @Column
  private String title;

  public Show() {}

  public Show(int id, String title, int price, int seats, Theatre theatre) {
    super();
    this.id = id;
    this.title = title;
    this.price = price;
    this.seats_available = seats;

    this.theatre = theatre;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public int getPrice() {
    return price;
  }

  public void setPrice(int price) {
    this.price = price;
  }

  public int getSeats_available() {
    return seats_available;
  }

  public void setSeats_available(int seats_available) {
    this.seats_available = seats_available;
  }

  public Theatre getTheatre() {
    return theatre;
  }

  public void setTheatre(Theatre theatre) {
    this.theatre = theatre;
  }

  @Column
  private int price;

  @Column
  private int seats_available;

  @OneToMany(mappedBy = "shows", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  private List<Bookings> bookings;

  @ManyToOne(cascade = CascadeType.ALL)
  @JoinColumn(name = "theatre_id", referencedColumnName = "theatre_id")
  private Theatre theatre;
}
