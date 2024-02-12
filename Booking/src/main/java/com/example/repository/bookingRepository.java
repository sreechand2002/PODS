package com.example.repository;

import com.example.models.Bookings;
import org.springframework.data.repository.CrudRepository;

public interface bookingRepository extends CrudRepository<Bookings, Integer> {}
