package com.example;

import com.example.model.Users;
import com.example.service.UserService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

//mark class as Controller
@RestController
public class UserController {
  //autowire the userService class
  @Autowired
  UserService userService;

  //creating a get mapping that retrieves all the books detail from the database
  @GetMapping("/book")
  private List<Users> getAllBooks() {
    return userService.getAllUsers();
  }

  //creating a delete mapping that deletes all the users from the database
  @DeleteMapping("/users")
  private void deleteAllUsers() {
    userService.deleteAllUsers();
  }

  //creating a get mapping that retrieves the detail of a specific book
  @GetMapping("/users/{userid}")
  private Users getBooks(@PathVariable("userid") int userid) {
    try {
      return userService.getUserById(userid);
    } catch (Exception e) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }
  }

  //creating a delete mapping that deletes a specified book
  @DeleteMapping("/users/{userid}")
  private String deleteBook(@PathVariable("userid") int userid) {
    try {
      userService.delete(userid);
      return "Successfully Deleted";
    } catch (Exception e) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }
  }

  //creating post mapping that post the book detail in the database
  @PostMapping("/users")
  @ResponseStatus(HttpStatus.CREATED)
  private Users saveBook(@RequestBody Users books) {
    try {
      return userService.saveOrUpdate(books);
    } catch (Exception e) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
    }
  }
}
