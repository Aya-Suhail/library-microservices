package com.catalog.model;

public class Book {

    private Long id;
    private String name;
    private boolean available;

    public Book(Long id, String name, boolean available) {
        this.id = id;
        this.name = name;
        this.available = available;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public boolean isAvailable() { return available; }
}