package com.example.models;

public class BookingReq {
  int user_id;
  int show_id;

  public int getUser_id() {
    return user_id;
  }

  public void setUser_id(int user_id) {
    this.user_id = user_id;
  }

  public int getShow_id() {
    return show_id;
  }

  public void setShow_id(int show_id) {
    this.show_id = show_id;
  }

  public int getSeats_booked() {
    return seats_booked;
  }

  public void setSeats_booked(int seatsbooked) {
    this.seats_booked = seatsbooked;
  }

  int seats_booked;
}
