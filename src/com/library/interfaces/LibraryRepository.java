
package com.library.interfaces;

import com.library.entity.Book;
import com.library.entity.Loan;
import com.library.entity.Patron;

import java.util.Map;

public interface LibraryRepository {

    // Book operations
    void addBook(Book book);
    Book getBook(String bookId);
    boolean removeBook(String bookId);
    Map<String, Book> getBooks();

    // Patron operations
    void addPatron(Patron patron);
    Patron getPatron(String patronId);
    Map<String, Patron> getPatrons();

    // Loan operations
    void addLoan(Loan loan);
    Loan getLoan(String loanId);
    Map<String, Loan> getLoans();

    // Library information
    String getLibraryName();
    int getTotalBooks();
    int getAvailableBooksCount();
    int getBorrowedBooksCount();
}
