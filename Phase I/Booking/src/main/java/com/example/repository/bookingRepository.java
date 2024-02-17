package com.example.repository;

import com.example.models.Bookings;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

@Transactional
public interface bookingRepository extends CrudRepository<Bookings, Integer> {
  @Modifying
  @Query(nativeQuery = true, value = "Delete from BOOKINGS where USER_ID=:id")
  public void deleteBookingById(@Param("id") Integer id);

  @Modifying
  @Query(
    nativeQuery = true,
    value = "Delete from Bookings where USER_ID=:userid AND SHOW_ID =:showid"
  )
  public void deleteUserShow(
    @Param("userid") Integer userid,
    @Param("showid") Integer showid
  );

  @Query(nativeQuery = true, value = "Select * from Bookings where USER_ID=:id")
  public List<Bookings> getBookingsByUser(@Param("id") Integer id);
}
