package com.example.demo.LibraryController;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;

@RequestMapping("/books")
@RestController
public class BookController {

    @GetMapping
    public String getAllBooks() {
        return "Displaying all books";
    }

    @GetMapping("/{id}")
    public String getBookById(@PathVariable int id) {
        return "Displaying book with ID: " + id;
    }

    @GetMapping("/search")
    public String searchBookByAuthor(@RequestParam String author) {
        return "Searching books by author: " + author;
    }

    @PostMapping
    public String addBook(@RequestBody String book) {
        return "Book added successfully: " + book;
    }

    @PutMapping("/{id}")
    public String updateBook(@PathVariable int id,
                            @RequestBody String book) {
        return "Book with ID " + id +
               " updated successfully: " + book;
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable int id) {
        return "Book with ID " + id +
               " deleted successfully";
    }
}