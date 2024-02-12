package com.example;

import com.example.models.Bookings;
import com.example.models.Show;
import com.example.models.Theatre;
import com.example.service.bookingService;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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

  @PostMapping("/bookings")
  private void bookings(@RequestBody Bookings bookings) {
    URL url;
    try {
      url = new URL("http://localhost:8181/users/" + bookings.getUser_id());
      HttpURLConnection connection = (HttpURLConnection) url.openConnection();
      connection.setRequestMethod("GET");
      int responseCode = connection.getResponseCode();
      if (responseCode != HttpURLConnection.HTTP_OK) throw new Exception(
        "user not registered"
      );

      Show show = bookingsService.getShowById(bookings.getShows().getId());
      if (show == null) throw new Exception("Invalid show");

      if (show.getSeats() < bookings.getSeatsBooked()) throw new Exception(
        "Insufficient seats"
      );

      url = new URL("http://localhost:5000/wallets/" + bookings.getUser_id());
      HttpURLConnection connection1 = (HttpURLConnection) url.openConnection();
      connection1.setRequestMethod("GET");
      int responseCode1 = connection1.getResponseCode();
      if (responseCode1 != HttpURLConnection.HTTP_OK) throw new Exception(
        "user not registered in wallet"
      ); else {
        BufferedReader in = new BufferedReader(
          new InputStreamReader(connection1.getInputStream())
        );
        String inputLine;
        StringBuffer response = new StringBuffer();

        while ((inputLine = in.readLine()) != null) {
          response.append(inputLine);
        }
        in.close();

        System.out.println(response.toString());
      }
    } catch (Exception e) {
      e.printStackTrace();
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
    }
  }
}
