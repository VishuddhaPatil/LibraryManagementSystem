
package com.library.service;

import com.library.entity.Library;
import com.library.entity.Patron;
import com.library.entity.Loan;
import com.library.interfaces.LibraryRepository;

import com.library.util.LibraryLogger;
import java.util.logging.Logger;

import java.util.ArrayList;
import java.util.List;

public class PatronService {

    private final LibraryRepository library;

    private static final Logger logger = LibraryLogger.getLogger();

    public PatronService(Library library) {

        if (library == null) {
            throw new IllegalArgumentException("Library cannot be null.");
        }

        this.library = library;
    }

    // Register a new patron
    public void registerPatron(Patron patron) {

        if (patron == null) {
            throw new IllegalArgumentException("Patron cannot be null.");
        }

        logger.info("Patron registered: " + patron.getName()
                + " (ID: " + patron.getPatronId() + ")");

        boolean emailExists = library.getPatrons().values().stream()
                .anyMatch(existing ->
                        existing.getEmail().equalsIgnoreCase(patron.getEmail()));

        if (emailExists) {
            throw new IllegalArgumentException("Email is already registered.");
        }

        library.addPatron(patron);

        System.out.println(
                "Patron registered successfully: " + patron.getName()
        );
    }

    // Update patron information
    public void updatePatron(String patronId, String name,
                             String email, String phone) {

        Patron existingPatron = library.getPatron(patronId);

        logger.info("Patron updated: " + name
                + " (ID: " + patronId + ")");

        if (existingPatron == null) {
            throw new IllegalArgumentException(
                    "Patron not found: " + patronId
            );
        }

        // Validate new information before modifying existing patron
        Patron updatedPatron = new Patron(
                patronId, name, email, phone
        );

        boolean emailExists = library.getPatrons().values().stream()
                .anyMatch(existing ->
                        !existing.getPatronId().equals(patronId) &&
                                existing.getEmail().equalsIgnoreCase(
                                        updatedPatron.getEmail()
                                )
                );

        if (emailExists) {
            throw new IllegalArgumentException(
                    "Email is already registered by another patron."
            );
        }

        existingPatron.setName(updatedPatron.getName());
        existingPatron.setEmail(updatedPatron.getEmail());
        existingPatron.setPhone(updatedPatron.getPhone());

        System.out.println(
                "Patron updated successfully: " + patronId
        );
    }

    // Find patron by ID
    public Patron findPatronById(String patronId) {

        if (patronId == null || patronId.trim().isEmpty()) {
            throw new IllegalArgumentException("Patron ID cannot be empty.");
        }

        return library.getPatron(patronId.trim());
    }

    // Get all registered patrons
    public List<Patron> getAllPatrons() {

        return new ArrayList<>(library.getPatrons().values());
    }

    // Display all patrons
    public void displayAllPatrons() {

        System.out.println("\n========== REGISTERED PATRONS ==========");

        if (library.getPatrons().isEmpty()) {
            System.out.println("No patrons registered.");
            return;
        }

        for (Patron patron : library.getPatrons().values()) {
            System.out.println(patron);
            System.out.println("----------------------------------------");
        }
    }

    // View borrowing history
    public void displayBorrowingHistory(String patronId) {

        Patron patron = findPatronById(patronId);

        if (patron == null) {
            throw new IllegalArgumentException(
                    "Patron not found: " + patronId
            );
        }

        System.out.println(
                "\n===== BORROWING HISTORY: " +
                        patron.getName() + " ====="
        );

        List<Loan> history = patron.getBorrowingHistory();

        if (history.isEmpty()) {
            System.out.println("No borrowing history available.");
            return;
        }

        for (Loan loan : history) {
            System.out.println(
                    "Loan ID: " + loan.getLoanId() +
                            " | Book: " + loan.getBook().getTitle() +
                            " | Status: " + loan.getStatus()
            );
        }
    }
}
