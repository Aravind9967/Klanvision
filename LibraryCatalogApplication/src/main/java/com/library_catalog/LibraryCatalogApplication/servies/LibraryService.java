package com.library_catalog.LibraryCatalogApplication.servies;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.library_catalog.LibraryCatalogApplication.Entity.Book;

@Service
public class LibraryService {

    private final Map<String, Book> books = new LinkedHashMap<>();

    // Add a book (throws exception on duplicate or invalid input)
    public void addBook(Book book) {
        validate(book);
        if (books.containsKey(book.getBookId().toLowerCase())) {
            throw new IllegalArgumentException(
                "A book with ID '" + book.getBookId() + "' already exists!");
        }
        books.put(book.getBookId().toLowerCase(), book);
    }

    // Search by title or author (case-insensitive)
    public List<Book> searchBooks(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            throw new IllegalArgumentException("Search keyword cannot be empty.");
        }
        String key = keyword.toLowerCase();
        return books.values().stream()
                .filter(b -> b.getTitle().toLowerCase().contains(key)
                          || b.getAuthor().toLowerCase().contains(key))
                .collect(Collectors.toList());
    }

    public List<Book> listBooks() {
        return new ArrayList<>(books.values());
    }

    public Book getBookById(String id) {
        Book book = books.get(id.trim().toLowerCase());
        if (book == null) {
            throw new NoSuchElementException("No book found with ID '" + id + "'.");
        }
        return book;
    }

    public Book removeBook(String id) {
        Book removed = books.remove(id.trim().toLowerCase());
        if (removed == null) {
            throw new NoSuchElementException("No book found with ID '" + id + "'.");
        }
        return removed;
    }

    private void validate(Book book) {
        if (book.getBookId() == null || book.getBookId().isBlank())
            throw new IllegalArgumentException("Book ID is required.");
        if (book.getTitle() == null || book.getTitle().isBlank())
            throw new IllegalArgumentException("Title is required.");
        if (book.getAuthor() == null || book.getAuthor().isBlank())
            throw new IllegalArgumentException("Author is required.");
        if (book.getCategory() == null || book.getCategory().isBlank())
            throw new IllegalArgumentException("Category is required.");
    }
}