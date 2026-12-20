
package com.library.entity;

import com.library.interfaces.LibraryRepository;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class Library implements LibraryRepository {

    private final String libraryName;

    private final Map<String, Book> books;
    private final Map<String, Patron> patrons;
    private final Map<String, Loan> loans;

    public Library(String libraryName) {

        if (libraryName == null || libraryName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Library name cannot be empty."
            );
        }

        this.libraryName = libraryName.trim();

        this.books = new LinkedHashMap<>();
        this.patrons = new LinkedHashMap<>();
        this.loans = new LinkedHashMap<>();
    }

    // ================= BOOK OPERATIONS =================

    @Override
    public void addBook(Book book) {

        if (book == null) {
            throw new IllegalArgumentException(
                    "Book cannot be null."
            );
        }

        if (books.containsKey(book.getBookId())) {
            throw new IllegalArgumentException(
                    "Book ID already exists: " + book.getBookId()
            );
        }

        boolean duplicateISBN = books.values()
                .stream()
                .anyMatch(existingBook ->
                        existingBook.getIsbn().equalsIgnoreCase(
                                book.getIsbn()
                        )
                );

        if (duplicateISBN) {
            throw new IllegalArgumentException(
                    "Book ISBN already exists: " + book.getIsbn()
            );
        }

        books.put(book.getBookId(), book);
    }

    @Override
    public Book getBook(String bookId) {
        return books.get(bookId);
    }

    @Override
    public boolean removeBook(String bookId) {

        Book book = books.get(bookId);

        if (book == null) {
            return false;
        }

        if (!book.isAvailable()) {
            throw new IllegalStateException(
                    "Cannot remove a borrowed book: " + book.getTitle()
            );
        }

        books.remove(bookId);
        return true;
    }

    @Override
    public Map<String, Book> getBooks() {
        return Collections.unmodifiableMap(books);
    }

    // ================= PATRON OPERATIONS =================

    @Override
    public void addPatron(Patron patron) {

        if (patron == null) {
            throw new IllegalArgumentException(
                    "Patron cannot be null."
            );
        }

        if (patrons.containsKey(patron.getPatronId())) {
            throw new IllegalArgumentException(
                    "Patron ID already exists: " + patron.getPatronId()
            );
        }

        patrons.put(patron.getPatronId(), patron);
    }

    @Override
    public Patron getPatron(String patronId) {
        return patrons.get(patronId);
    }

    @Override
    public Map<String, Patron> getPatrons() {
        return Collections.unmodifiableMap(patrons);
    }

    // ================= LOAN OPERATIONS =================

    @Override
    public void addLoan(Loan loan) {

        if (loan == null) {
            throw new IllegalArgumentException(
                    "Loan cannot be null."
            );
        }

        if (loans.containsKey(loan.getLoanId())) {
            throw new IllegalArgumentException(
                    "Loan ID already exists: " + loan.getLoanId()
            );
        }

        loans.put(loan.getLoanId(), loan);
    }

    @Override
    public Loan getLoan(String loanId) {
        return loans.get(loanId);
    }

    @Override
    public Map<String, Loan> getLoans() {
        return Collections.unmodifiableMap(loans);
    }

    // ================= LIBRARY INFORMATION =================

    @Override
    public String getLibraryName() {
        return libraryName;
    }

    @Override
    public int getTotalBooks() {
        return books.size();
    }

    @Override
    public int getAvailableBooksCount() {

        return (int) books.values()
                .stream()
                .filter(Book::isAvailable)
                .count();
    }

    @Override
    public int getBorrowedBooksCount() {

        return (int) books.values()
                .stream()
                .filter(book -> !book.isAvailable())
                .count();
    }

    // ================= INVENTORY DISPLAY =================

    public void displayInventory() {

        System.out.println("\n========== LIBRARY INVENTORY ==========");
        System.out.println("Library: " + libraryName);
        System.out.println("Total Books: " + getTotalBooks());
        System.out.println(
                "Available Books: " + getAvailableBooksCount()
        );
        System.out.println(
                "Borrowed Books: " + getBorrowedBooksCount()
        );
        System.out.println("Total Patrons: " + patrons.size());
        System.out.println("Total Loans: " + loans.size());
        System.out.println("=======================================");
    }
}
