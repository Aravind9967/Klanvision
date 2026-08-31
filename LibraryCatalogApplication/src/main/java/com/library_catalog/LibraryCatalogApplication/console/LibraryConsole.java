package com.library_catalog.LibraryCatalogApplication.console;

import java.util.List;
import java.util.Scanner;
import java.util.NoSuchElementException;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.library_catalog.LibraryCatalogApplication.Entity.Book;
import com.library_catalog.LibraryCatalogApplication.servies.LibraryService;

@Component
public class LibraryConsole implements CommandLineRunner {

    private final LibraryService libraryService;
    private final Scanner scanner = new Scanner(System.in);

    public LibraryConsole(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @Override
    public void run(String... args) {
        System.out.println("========== LIBRARY CATALOG SYSTEM ==========");
        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1" -> addBook();
                    case "2" -> searchBooks();
                    case "3" -> listBooks();
                    case "4" -> viewBookDetails();
                    case "5" -> removeBook();
                    case "6" -> { running = false; System.out.println("Goodbye!"); }
                    default -> System.out.println("Invalid choice! Enter 1-6.");
                }
            } catch (IllegalArgumentException | NoSuchElementException e) {
                System.out.println("ERROR: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }
    }

    private void printMenu() {
        System.out.println("\n------------ MENU ------------");
        System.out.println("1. Add Book");
        System.out.println("2. Search Book");
        System.out.println("3. List All Books");
        System.out.println("4. View Book Details");
        System.out.println("5. Remove Book");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }

    private void addBook() {
        System.out.print("Enter Book ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Enter Title: ");
        String title = scanner.nextLine().trim();
        System.out.print("Enter Author: ");
        String author = scanner.nextLine().trim();
        System.out.print("Enter Category: ");
        String category = scanner.nextLine().trim();

        libraryService.addBook(new Book(id, title, author, category));
        System.out.println("Book added successfully!");
    }

    private void searchBooks() {
        System.out.print("Enter title or author to search: ");
        List<Book> results = libraryService.searchBooks(scanner.nextLine());
        if (results.isEmpty()) {
            System.out.println("No books found.");
        } else {
            System.out.println("Found " + results.size() + " book(s):");
            results.forEach(System.out::println);
        }
    }

    private void listBooks() {
        List<Book> all = libraryService.listBooks();
        if (all.isEmpty()) {
            System.out.println("The library is empty.");
        } else {
            System.out.println("--- All Books (" + all.size() + ") ---");
            all.forEach(System.out::println);
        }
    }

    private void viewBookDetails() {
        System.out.print("Enter Book ID: ");
        Book book = libraryService.getBookById(scanner.nextLine());
        System.out.println("------- Book Details -------");
        System.out.println("ID:       " + book.getBookId());
        System.out.println("Title:    " + book.getTitle());
        System.out.println("Author:   " + book.getAuthor());
        System.out.println("Category: " + book.getCategory());
    }

    private void removeBook() {
        System.out.print("Enter Book ID to remove: ");
        Book removed = libraryService.removeBook(scanner.nextLine());
        System.out.println("Removed book: " + removed.getTitle());
    }
}
