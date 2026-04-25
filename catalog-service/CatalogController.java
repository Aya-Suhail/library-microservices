package com.catalog.controller;

import com.catalog.model.Book;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
public class CatalogController {

    @GetMapping("/{id}")
    public Book getBook(@PathVariable Long id) {
        return new Book(id, "Java Programming", true);
    }
}