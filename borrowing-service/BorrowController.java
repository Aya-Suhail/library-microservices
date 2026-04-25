package com.borrowing.controller;

import com.borrowing.model.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api/borrow")
public class BorrowController {

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/{bookId}")
    public String borrowBook(@PathVariable Long bookId) {

        String url = "http://localhost:8081/api/books/" + bookId;

        Book book = restTemplate.getForObject(url, Book.class);

        if (book != null && book.isAvailable()) {
            return "Book borrowed successfully: " + book.getName();
        } else {
            return "Book is not available";
        }
    }
}