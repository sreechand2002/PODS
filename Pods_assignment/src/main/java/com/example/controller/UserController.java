//package com.example.controller;
//
//import com.example.model.Users;
//import com.example.service.UserService;
//import java.util.List;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RestController;
//
////mark class as Controller
//@RestController
//public class UserController {
//  //autowire the BooksService class
//  @Autowired
//  UserService booksService;
//
//  @GetMapping("/")
//  public String index() {
//    return "Greetings from Spring Boot123!";
//  }
//
//  //creating a get mapping that retrieves all the books detail from the database
//  @GetMapping("/book")
//  private List<Users> getAllBooks() {
//    return booksService.getAllBooks();
//  }
//
//  //creating a get mapping that retrieves the detail of a specific book
//  @GetMapping("/book/{bookid}")
//  private Users getBooks(@PathVariable("bookid") int bookid) {
//    return booksService.getBooksById(bookid);
//  }
//
//  //creating a delete mapping that deletes a specified book
//  @DeleteMapping("/book/{bookid}")
//  private void deleteBook(@PathVariable("bookid") int bookid) {
//    booksService.delete(bookid);
//  }
//
//  //creating post mapping that post the book detail in the database
//  @PostMapping("/books")
//  private int saveBook(@RequestBody Users books) {
//    booksService.saveOrUpdate(books);
//    return books.getBookid();
//  }
//
//  //creating put mapping that updates the book detail
//  @PutMapping("/books")
//  private Users update(@RequestBody Users books) {
//    booksService.saveOrUpdate(books);
//    return books;
//  }
//}
