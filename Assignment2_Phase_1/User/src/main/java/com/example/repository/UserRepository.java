package com.example.repository;

//repository that extends CrudRepository
import com.example.model.Users;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<Users, Integer> {}
