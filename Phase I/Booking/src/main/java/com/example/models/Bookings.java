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
  private int seats_Booked;

  @Column
  private int user_id;

  public Bookings(int seatsBooked, int user_id, Show shows) {
    super();
    this.seats_Booked = seatsBooked;
    this.user_id = user_id;
    this.shows = shows;
  }

  public Bookings() {}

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

  public int getSeats_Booked() {
    return seats_Booked;
  }

  public void setSeats_Booked(int seats_Booked) {
    this.seats_Booked = seats_Booked;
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
