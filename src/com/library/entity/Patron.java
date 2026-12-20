
package com.library.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Patron extends Person {

    private String patronId;
    private final List<Loan> borrowingHistory;

    public Patron(String patronId, String name,
                  String email, String phone) {

        super(name, email, phone);

        if (patronId == null || patronId.trim().isEmpty()) {
            throw new IllegalArgumentException("Patron ID cannot be empty.");
        }

        this.patronId = patronId.trim();
        this.borrowingHistory = new ArrayList<>();
    }

    public String getPatronId() {
        return patronId;
    }

    public List<Loan> getBorrowingHistory() {
        return Collections.unmodifiableList(borrowingHistory);
    }

    public void addLoanToHistory(Loan loan) {
        if (loan == null) {
            throw new IllegalArgumentException("Loan cannot be null.");
        }

        borrowingHistory.add(loan);
    }

    @Override
    public String getRole() {
        return "Library Patron";
    }

    @Override
    public String toString() {
        return "Patron ID: " + patronId +
                "\n" + super.toString() +
                "\nTotal Loans: " + borrowingHistory.size();
    }
}
