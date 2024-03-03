package com.example.service;

import com.example.model.Users;
import com.example.repository.UserRepository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Isolation;
//defining the business logic
@Service
public class UserService {
  @Autowired
  UserRepository usersRepository;

  //getting all users record by using the method findaAll() of CrudRepository
  @Transactional(isolation=Isolation.SERIALIZABLE)
  public List<Users> getAllUsers() {
    List<Users> books = new ArrayList<Users>();
    usersRepository.findAll().forEach(books1 -> books.add(books1));
    return books;
  }

  //getting a specific record by using the method findById() of CrudRepository
  @Transactional(isolation=Isolation.SERIALIZABLE)
  public Users getUserById(int id) {
    return usersRepository.findById(id).get();
  }

  //saving a specific record by using the method save() of CrudRepository
  @Transactional(isolation=Isolation.SERIALIZABLE)
  public Users saveOrUpdate(Users books) {
    return usersRepository.save(books);
  }

  //deleting a specific record by using the method deleteById() of CrudRepository
  @Transactional(isolation=Isolation.SERIALIZABLE)
  public void delete(int id) {
    if (usersRepository.findById(id).get() != null) usersRepository.deleteById(id);
  }

  //deleting all the users
  @Transactional(isolation=Isolation.SERIALIZABLE)
  public void deleteAllUsers() {
    usersRepository.deleteAll();
  }
}
