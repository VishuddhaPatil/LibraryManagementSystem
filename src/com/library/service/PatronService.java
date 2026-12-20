
package com.library.service;

import com.library.entity.Patron;
import com.library.entity.Loan;
import com.library.exception.PatronNotFoundException;
import com.library.exception.DuplicatePatronException;
import com.library.interfaces.LibraryRepository;
import com.library.util.LibraryLogger;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class PatronService {

    private final LibraryRepository library;

    private static final Logger logger = LibraryLogger.getLogger();

    public PatronService(LibraryRepository library) {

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

        boolean emailExists = library.getPatrons().values().stream()
                .anyMatch(existing ->
                        existing.getEmail().equalsIgnoreCase(patron.getEmail()));

        if (emailExists) {
            throw new DuplicatePatronException(
                    "Email is already registered: " + patron.getEmail()
            );
        }

        library.addPatron(patron);

        logger.info("Patron registered: " + patron.getName()
                + " (ID: " + patron.getPatronId() + ")");

        System.out.println(
                "Patron registered successfully: " + patron.getName()
        );
    }

    // Update patron information
    public void updatePatron(String patronId, String name,
                             String email, String phone) {

        Patron existingPatron = library.getPatron(patronId);

        if (existingPatron == null) {
            throw new PatronNotFoundException(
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
            throw new DuplicatePatronException(
                    "Email is already registered by another patron."
            );
        }

        existingPatron.setName(updatedPatron.getName());
        existingPatron.setEmail(updatedPatron.getEmail());
        existingPatron.setPhone(updatedPatron.getPhone());

        logger.info("Patron updated: " + name
                + " (ID: " + patronId + ")");

        System.out.println(
                "Patron updated successfully: " + patronId
        );
    }

    // Find patron by ID
    public Patron findPatronById(String patronId) {

        if (patronId == null || patronId.trim().isEmpty()) {
            throw new IllegalArgumentException("Patron ID cannot be empty.");
        }

        Patron patron = library.getPatron(patronId.trim());

        if (patron == null) {
            throw new PatronNotFoundException(
                    "Patron not found: " + patronId
            );
        }

        return patron;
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
