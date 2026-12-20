
package com.library.entity;

import java.time.LocalDate;

public class Loan {

    private final String loanId;
    private final Book book;
    private final Patron patron;
    private final LocalDate checkoutDate;
    private final LocalDate dueDate;

    private LocalDate returnDate;
    private LoanStatus status;

    public Loan(String loanId, Book book, Patron patron,
                LocalDate checkoutDate, LocalDate dueDate) {

        if (loanId == null || loanId.trim().isEmpty()) {
            throw new IllegalArgumentException("Loan ID cannot be empty.");
        }

        if (book == null || patron == null) {
            throw new IllegalArgumentException("Book and patron are required.");
        }

        if (checkoutDate == null || dueDate == null ||
                dueDate.isBefore(checkoutDate)) {
            throw new IllegalArgumentException("Invalid loan dates.");
        }

        this.loanId = loanId.trim();
        this.book = book;
        this.patron = patron;
        this.checkoutDate = checkoutDate;
        this.dueDate = dueDate;
        this.returnDate = null;
        this.status = LoanStatus.ACTIVE;
    }

    // Getters
    public String getLoanId() {
        return loanId;
    }

    public Book getBook() {
        return book;
    }

    public Patron getPatron() {
        return patron;
    }

    public LocalDate getCheckoutDate() {
        return checkoutDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public LoanStatus getStatus() {
        return status;
    }

    // Return book
    public void markAsReturned(LocalDate returnDate) {

        if (status == LoanStatus.RETURNED) {
            throw new IllegalStateException("Book has already been returned.");
        }

        if (returnDate == null || returnDate.isBefore(checkoutDate)) {
            throw new IllegalArgumentException("Invalid return date.");
        }

        this.returnDate = returnDate;
        this.status = LoanStatus.RETURNED;
    }

    @Override
    public String toString() {
        return "Loan Details {" +
                "\n Loan ID: " + loanId +
                "\n Book: " + book.getTitle() +
                "\n Patron: " + patron.getName() +
                "\n Checkout Date: " + checkoutDate +
                "\n Due Date: " + dueDate +
                "\n Return Date: " + returnDate +
                "\n Status: " + status +
                "\n}";
    }
}
