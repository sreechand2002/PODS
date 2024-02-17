package com.example.repository;

import com.example.models.Show;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

public interface showRepository extends CrudRepository<Show, Integer> {
  @Query(nativeQuery = true, value = "Select * from SHOWS where THEATRE_ID =:id")
  public List<Show> getShowByTheatre(@Param("id") Integer id);
}
