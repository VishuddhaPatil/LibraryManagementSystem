
package com.library.service;

import com.library.entity.Book;
import com.library.entity.Library;
import com.library.interfaces.LibraryRepository;

import java.util.List;
import java.util.stream.Collectors;

public class InventoryService {

    private final LibraryRepository library;

    public InventoryService(Library library) {
        if (library == null) {
            throw new IllegalArgumentException("Library cannot be null.");
        }
        this.library = library;
    }

    public List<Book> getAvailableBooks() {
        return library.getBooks()
                .values()
                .stream()
                .filter(Book::isAvailable)
                .collect(Collectors.toList());
    }

    public List<Book> getBorrowedBooks() {
        return library.getBooks()
                .values()
                .stream()
                .filter(book -> !book.isAvailable())
                .collect(Collectors.toList());
    }

    public void displayAvailableBooks() {
        System.out.println("\n========== AVAILABLE BOOKS ==========");

        List<Book> books = getAvailableBooks();

        if (books.isEmpty()) {
            System.out.println("No available books.");
            return;
        }

        books.forEach(System.out::println);
    }

    public void displayBorrowedBooks() {
        System.out.println("\n========== BORROWED BOOKS ==========");

        List<Book> books = getBorrowedBooks();

        if (books.isEmpty()) {
            System.out.println("No borrowed books.");
            return;
        }

        books.forEach(System.out::println);
    }

    public void displayInventorySummary() {
        System.out.println("\n========== INVENTORY SUMMARY ==========");
        System.out.println("Library: " + library.getLibraryName());
        System.out.println("Total Books: " + library.getTotalBooks());
        System.out.println("Available Books: " + getAvailableBooks().size());
        System.out.println("Borrowed Books: " + getBorrowedBooks().size());
        System.out.println("Total Patrons: " + library.getPatrons().size());
        System.out.println("Total Loans: " + library.getLoans().size());
        System.out.println("=======================================");
    }
}
