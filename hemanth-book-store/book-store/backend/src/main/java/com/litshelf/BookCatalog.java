package com.litshelf;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/** In-memory book catalog — no database. */
public class BookCatalog {

    private static final List<Book> BOOKS = Arrays.asList(
        new Book(1, "The Midnight Library", "Matt Haig", "Fiction", 14.99,
            "📚", "Between life and death, Nora explores infinite lives she could have lived.", true),
        new Book(2, "Atomic Habits", "James Clear", "Self-Help", 16.50,
            "⚡", "Small changes compound into remarkable results over time.", true),
        new Book(3, "Clean Code", "Robert C. Martin", "Technology", 42.00,
            "💻", "A handbook of agile software craftsmanship for developers.", true),
        new Book(4, "Sapiens", "Yuval Noah Harari", "History", 18.75,
            "🌍", "A brief history of humankind from the Stone Age to the present.", false),
        new Book(5, "The Alchemist", "Paulo Coelho", "Fiction", 12.99,
            "✨", "A shepherd boy travels in search of worldly treasure and finds wisdom.", false),
        new Book(6, "Deep Work", "Cal Newport", "Self-Help", 15.25,
            "🎯", "Rules for focused success in a distracted world.", false),
        new Book(7, "Introduction to Algorithms", "Cormen et al.", "Technology", 89.00,
            "📐", "The classic textbook on algorithms and data structures.", false),
        new Book(8, "Pride and Prejudice", "Jane Austen", "Fiction", 9.99,
            "💐", "Elizabeth Bennet navigates love, class, and society in Regency England.", false),
        new Book(9, "Thinking, Fast and Slow", "Daniel Kahneman", "Psychology", 17.40,
            "🧠", "How two systems in the mind drive the way we think and decide.", false),
        new Book(10, "The Pragmatic Programmer", "Hunt & Thomas", "Technology", 38.50,
            "🔧", "Journey from journeyman to master software developer.", true)
    );

    public static List<Book> getAll() {
        return new ArrayList<>(BOOKS);
    }

    public static List<Book> getFeatured() {
        return BOOKS.stream().filter(Book::isFeatured).collect(Collectors.toList());
    }

    public static Optional<Book> findById(int id) {
        return BOOKS.stream().filter(b -> b.getId() == id).findFirst();
    }

    public static List<String> getCategories() {
        return BOOKS.stream()
            .map(Book::getCategory)
            .distinct()
            .sorted()
            .collect(Collectors.toList());
    }

    public static List<Book> filter(String category, String search) {
        return BOOKS.stream()
            .filter(b -> category == null || category.isEmpty() || b.getCategory().equalsIgnoreCase(category))
            .filter(b -> search == null || search.isEmpty()
                || b.getTitle().toLowerCase().contains(search.toLowerCase())
                || b.getAuthor().toLowerCase().contains(search.toLowerCase()))
            .collect(Collectors.toList());
    }
}
