
package com.library.service;

import com.library.entity.Book;
import com.library.entity.Loan;
import com.library.entity.LoanStatus;
import com.library.entity.Patron;
import com.library.exception.BookNotFoundException;
import com.library.exception.BookUnavailableException;
import com.library.exception.LoanNotFoundException;
import com.library.exception.PatronNotFoundException;
import com.library.interfaces.LibraryRepository;
import com.library.observer.BookAvailabilityNotifier;
import com.library.util.LibraryLogger;

import java.time.LocalDate;
import java.util.UUID;
import java.util.logging.Logger;

public class LendingService {

    private static final int DEFAULT_LOAN_DAYS = 14;

    private final LibraryRepository library;
    private BookAvailabilityNotifier availabilityNotifier;

    private static final Logger logger = LibraryLogger.getLogger();

    public LendingService(LibraryRepository library) {

        if (library == null) {
            throw new IllegalArgumentException("Library cannot be null.");
        }

        this.library = library;
    }

    // Configure Observer
    public void setAvailabilityNotifier(
            BookAvailabilityNotifier availabilityNotifier) {

        this.availabilityNotifier = availabilityNotifier;
    }

    // Checkout a book
    public Loan checkoutBook(String bookId, String patronId) {

        if (bookId == null || bookId.trim().isEmpty()) {
            throw new IllegalArgumentException("Book ID cannot be empty.");
        }

        if (patronId == null || patronId.trim().isEmpty()) {
            throw new IllegalArgumentException("Patron ID cannot be empty.");
        }

        Book book = library.getBook(bookId);

        if (book == null) {
            throw new BookNotFoundException("Book not found: " + bookId);
        }

        Patron patron = library.getPatron(patronId);

        if (patron == null) {
            throw new PatronNotFoundException("Patron not found: " + patronId);
        }

        if (!book.isAvailable()) {
            throw new BookUnavailableException(
                    "Book is currently borrowed: " + book.getTitle()
            );
        }

        String loanId = "L-" + UUID.randomUUID();

        LocalDate checkoutDate = LocalDate.now();
        LocalDate dueDate = checkoutDate.plusDays(DEFAULT_LOAN_DAYS);

        Loan loan = new Loan(
                loanId,
                book,
                patron,
                checkoutDate,
                dueDate
        );

        library.addLoan(loan);
        patron.addLoanToHistory(loan);
        book.setAvailable(false);

        logger.info("Book checked out: " + book.getTitle()
                + " | Patron: " + patron.getName()
                + " | Loan ID: " + loan.getLoanId());

        System.out.println("\nBook checked out successfully!");
        System.out.println("Loan ID: " + loanId);
        System.out.println("Book: " + book.getTitle());
        System.out.println("Patron: " + patron.getName());
        System.out.println("Due Date: " + dueDate);

        return loan;
    }

    // Return a borrowed book
    public void returnBook(String loanId) {

        if (loanId == null || loanId.trim().isEmpty()) {
            throw new IllegalArgumentException("Loan ID cannot be empty.");
        }

        Loan loan = library.getLoan(loanId);

        if (loan == null) {
            throw new LoanNotFoundException("Loan not found: " + loanId);
        }

        if (loan.getStatus() == LoanStatus.RETURNED) {
            throw new IllegalStateException(
                    "This book has already been returned."
            );
        }

        // Update loan status and return date
        loan.markAsReturned(LocalDate.now());

        // Make book available again
        Book returnedBook = loan.getBook();
        returnedBook.setAvailable(true);

        logger.info("Book returned: " + returnedBook.getTitle()
                + " | Patron: " + loan.getPatron().getName()
                + " | Loan ID: " + loan.getLoanId());

        // Notify all registered observers
        if (availabilityNotifier != null) {
            availabilityNotifier.notifyObservers(returnedBook);
        }

        System.out.println("\nBook returned successfully!");
        System.out.println("Book: " + returnedBook.getTitle());
        System.out.println("Patron: " + loan.getPatron().getName());
        System.out.println("Return Date: " + loan.getReturnDate());
    }

    // Display all loans
    public void displayAllLoans() {

        System.out.println("\n========== ALL LOANS ==========");

        if (library.getLoans().isEmpty()) {
            System.out.println("No loans available.");
            return;
        }

        for (Loan loan : library.getLoans().values()) {
            System.out.println(loan);
            System.out.println("------------------------------");
        }
    }
}
