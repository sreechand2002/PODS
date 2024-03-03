package com.example;

import com.example.models.BookingReq;
import com.example.models.Bookings;
import com.example.models.Show;
import com.example.models.Theatre;
import com.example.repository.bookingRepository;
import com.example.repository.showRepository;
import com.example.service.bookingService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class BookingController {
  @Autowired
  bookingService bookingsService;

  @Autowired
  showRepository sh;

  @Autowired
  bookingRepository bookingRepository;

  @GetMapping("/theatres")
  private List<Theatre> getAllTheatres() {
    return bookingsService.getAllTheatre();
  }

  @GetMapping("/shows/theatres/{theatre_id}")
  private List<Show> getShowByTheatre(@PathVariable("theatre_id") int id) {
    try {
      return bookingsService.getShowByTheatre(id);
    } catch (Exception e) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }
  }

  @GetMapping("/shows/{show_id}")
  private Show getShowById(@PathVariable("show_id") int id) {
    try {
      return bookingsService.getShowById(id);
    } catch (Exception e) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }
  }

  @GetMapping("/bookings/users/{user_id}")
  private List<Bookings> getBookingsByUser(@PathVariable("user_id") int id) {
    try {
      return bookingsService.getBookingsByUser(id);
    } catch (Exception e) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
    }
  }

  @PostMapping(value = "/bookings", consumes = MediaType.APPLICATION_JSON_VALUE)
  private void bookings(@RequestBody BookingReq book) {
    bookingsService.bookings(book);
  }

  @DeleteMapping("/bookings/users/{userid}")
  private void deleteBookingById(@PathVariable("userid") int userid) {
      boolean c = bookingsService.deleteBookingById(userid);
      if(!c)
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
    
  }

  @DeleteMapping("/bookings/users/{userid}/shows/{showid}")
  private void deleteUserShow(
    @PathVariable("userid") int userid,
    @PathVariable("showid") int showid
  ) {
      boolean c = bookingsService.deleteUserShow(userid, showid);
      if(!c)
      throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }
  

  @DeleteMapping("/bookings")
  private void deleteAllBookings() {
    bookingsService.deleteAllBookings();
  }
}
