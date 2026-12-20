
package com.library.service;

import com.library.entity.Book;
import com.library.exception.BookNotFoundException;
import com.library.interfaces.Searchable;
import com.library.interfaces.LibraryRepository;
import com.library.util.LibraryLogger;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class BookService implements Searchable {

    private final LibraryRepository library;

    private static final Logger logger = LibraryLogger.getLogger();

    public BookService(LibraryRepository library) {

        if (library == null) {
            throw new IllegalArgumentException("Library cannot be null.");
        }

        this.library = library;
    }

    // Add a book
    public void addBook(Book book) {

        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null.");
        }

        library.addBook(book);

        logger.info("Book added: " + book.getTitle()
                + " (ID: " + book.getBookId() + ")");

        System.out.println("Book added successfully: " + book.getTitle());
    }

    // Remove a book
    public void removeBook(String bookId) {

        boolean removed = library.removeBook(bookId);

        if (!removed) {
            throw new BookNotFoundException(
                    "Book not found with ID: " + bookId
            );
        }

        logger.info("Book removed. ID: " + bookId);

        System.out.println("Book removed successfully: " + bookId);
    }

    // Update book information
    public void updateBook(String bookId, String title,
                           String author, String isbn,
                           int publicationYear) {

        Book existingBook = library.getBook(bookId);

        if (existingBook == null) {
            throw new BookNotFoundException(
                    "Book not found with ID: " + bookId
            );
        }

        // Validate new information before modifying the book
        Book updatedBook = new Book(
                bookId, title, author, isbn, publicationYear
        );

        // Check whether another book already uses this ISBN
        boolean duplicateISBN = library.getBooks().values().stream()
                .anyMatch(book ->
                        !book.getBookId().equals(bookId) &&
                                book.getIsbn().equalsIgnoreCase(isbn.trim())
                );

        if (duplicateISBN) {
            throw new IllegalArgumentException("ISBN already exists.");
        }

        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setIsbn(updatedBook.getIsbn());
        existingBook.setPublicationYear(updatedBook.getPublicationYear());

        logger.info("Book updated: " + title
                + " (ID: " + bookId + ")");

        System.out.println("Book updated successfully: " + bookId);
    }

    // Search books by title
    @Override
    public List<Book> searchByTitle(String title) {

        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }

        List<Book> results = new ArrayList<>();

        for (Book book : library.getBooks().values()) {

            if (book.getTitle().toLowerCase()
                    .contains(title.trim().toLowerCase())) {

                results.add(book);
            }
        }

        return results;
    }

    // Search books by author
    @Override
    public List<Book> searchByAuthor(String author) {

        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be empty.");
        }

        List<Book> results = new ArrayList<>();

        for (Book book : library.getBooks().values()) {

            if (book.getAuthor().toLowerCase()
                    .contains(author.trim().toLowerCase())) {

                results.add(book);
            }
        }

        return results;
    }

    // Search books by ISBN
    @Override
    public Book searchByISBN(String isbn) {

        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("ISBN cannot be empty.");
        }

        for (Book book : library.getBooks().values()) {

            if (book.getIsbn().equalsIgnoreCase(isbn.trim())) {
                return book;
            }
        }

        return null;
    }

    // Display all books
    public void displayAllBooks() {

        System.out.println("\n========== ALL BOOKS ==========");

        if (library.getBooks().isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book book : library.getBooks().values()) {
            System.out.println(book);
            System.out.println("------------------------------");
        }
    }
}
