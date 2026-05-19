package com.litshelf;

public class Book {
    private final int id;
    private final String title;
    private final String author;
    private final String category;
    private final double price;
    private final String cover;
    private final String description;
    private final boolean featured;

    public Book(int id, String title, String author, String category,
                double price, String cover, String description, boolean featured) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
        this.price = price;
        this.cover = cover;
        this.description = description;
        this.featured = featured;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public String getCover() { return cover; }
    public String getDescription() { return description; }
    public boolean isFeatured() { return featured; }
}
