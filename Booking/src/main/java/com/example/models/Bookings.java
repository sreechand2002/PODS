package com.example.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "bookings")
public class Bookings {
  @Id
  @Column(name = "booking_id")
  @GeneratedValue(strategy = GenerationType.SEQUENCE)
  private int id;

  @Column
  private int seatsBooked;

  @Column
  private int user_id;

  public int getUser_id() {
    return user_id;
  }

  public void setUser_id(int user_id) {
    this.user_id = user_id;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public int getSeatsBooked() {
    return seatsBooked;
  }

  public void setSeatsBooked(int seatsBooked) {
    this.seatsBooked = seatsBooked;
  }

  @ManyToOne
  @JoinColumn(name = "show_id", referencedColumnName = "show_id")
  private Show shows;

  public Show getShows() {
    return shows;
  }

  public void setShows(Show shows) {
    this.shows = shows;
  }
}
