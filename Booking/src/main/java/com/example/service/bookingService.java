package com.example.service;

import com.example.models.Bookings;
import com.example.models.Show;
import com.example.models.Theatre;
import com.example.repository.bookingRepository;
import com.example.repository.showRepository;
import com.example.repository.theatreRepository;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class bookingService {
  @Autowired
  theatreRepository theatresRepository;

  @Autowired
  showRepository showsRepository;

  @Autowired
  bookingRepository bookingsRepository;

  public List<Theatre> getAllTheatre() {
    List<Theatre> theatre = new ArrayList<Theatre>();
    theatresRepository.findAll().forEach(theatre1 -> theatre.add(theatre1));
    return theatre;
  }

  public List<Show> getShowByTheatre(Integer id) {
    if (
      theatresRepository.findById(id).get() != null
    ) return showsRepository.getShowByTheatre(id);
    return null;
  }

  public Show getShowById(int id) {
    return showsRepository.findById(id).get();
  }

  public List<Bookings> getBookingsByUser(int id) {
    List<Integer> ids = Arrays.asList(id);
    return (List<Bookings>) bookingsRepository.findAllById(ids);
  }

  public void bookings(Bookings bookings) {
    bookingsRepository.save(bookings);
  }
}
