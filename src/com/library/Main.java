
package com.library;

import com.library.entity.*;
import com.library.factory.BookFactory;
import com.library.observer.BookAvailabilityNotifier;
import com.library.observer.PatronNotificationObserver;
import com.library.service.*;
import com.library.util.LibraryLogger;
import java.util.logging.Logger;

public class Main {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("   LIBRARY MANAGEMENT SYSTEM");
        System.out.println("================================");
        Logger logger = LibraryLogger.getLogger();

        // Initialize Library
        Library library = new Library("Central City Library");

        // Initialize Services
        BookService bookService = new BookService(library);
        PatronService patronService = new PatronService(library);
        LendingService lendingService = new LendingService(library);
        InventoryService inventoryService = new InventoryService(library);
        BookSearchService bookSearchService = new BookSearchService(library);

        // ==========================================
        // OBSERVER PATTERN SETUP
        // ==========================================

        BookAvailabilityNotifier notifier =
                new BookAvailabilityNotifier();

        PatronNotificationObserver notificationObserver =
                new PatronNotificationObserver();

        notifier.addObserver(notificationObserver);

        lendingService.setAvailabilityNotifier(notifier);

        // ==========================================
        // FACTORY PATTERN - ADD BOOKS
        // ==========================================

        System.out.println("\n===== FACTORY PATTERN - ADD BOOKS =====");

        BookFactory bookFactory = new BookFactory();

        Book book1 = bookFactory.createBook(
                "B001",
                "Clean Code",
                "Robert C. Martin",
                "9780132350884",
                2008
        );

        Book book2 = bookFactory.createBook(
                "B002",
                "Effective Java",
                "Joshua Bloch",
                "9780134685991",
                2018
        );

        Book book3 = bookFactory.createBook(
                "B003",
                "The Pragmatic Programmer",
                "David Thomas",
                "9780135957059",
                2019
        );

        bookService.addBook(book1);
        bookService.addBook(book2);
        bookService.addBook(book3);

        // ==========================================
        // STRATEGY PATTERN - BOOK SEARCH
        // ==========================================

        System.out.println("\n===== STRATEGY-BASED SEARCH =====");

        System.out.println("Title Search:");

        bookSearchService.search(
                new TitleSearchStrategy(),
                "Clean"
        ).forEach(System.out::println);

        System.out.println("Author Search:");

        bookSearchService.search(
                new AuthorSearchStrategy(),
                "Martin"
        ).forEach(System.out::println);

        System.out.println("ISBN Search:");

        bookSearchService.search(
                new ISBNSearchStrategy(),
                "9780134685991"
        ).forEach(System.out::println);

        // ==========================================
        // REGISTER PATRON
        // ==========================================

        System.out.println("\n===== REGISTER PATRON =====");

        Patron patron = new Patron(
                "P001",
                "Vishuddha Patil",
                "msvishuddhapatil@gmail.com",
                "9876543210"
        );

        // ==========================================
        // LSP TEST
        // ==========================================

        System.out.println("\n===== LSP TEST =====");

        PersonService personService = new PersonService();

        Person person = patron;

        personService.displayPersonDetails(person);

        patronService.registerPatron(patron);

        // ==========================================
        // INITIAL INVENTORY
        // ==========================================

        System.out.println("\n===== INITIAL INVENTORY =====");

        inventoryService.displayInventorySummary();
        inventoryService.displayAvailableBooks();

        // ==========================================
        // BOOK CHECKOUT
        // ==========================================

        System.out.println("\n===== BOOK CHECKOUT =====");

        Loan loan = lendingService.checkoutBook(
                "B001",
                "P001"
        );

        // ==========================================
        // INVENTORY AFTER CHECKOUT
        // ==========================================

        System.out.println("\n===== INVENTORY AFTER CHECKOUT =====");

        inventoryService.displayInventorySummary();
        inventoryService.displayBorrowedBooks();

        // ==========================================
        // DUPLICATE CHECKOUT TEST
        // ==========================================

        System.out.println("\n===== DUPLICATE CHECKOUT TEST =====");

        try {
            lendingService.checkoutBook("B001", "P001");
        } catch (RuntimeException e) {
            System.out.println("Expected validation: " + e.getMessage());
        }

        // ==========================================
        // BORROWING HISTORY
        // ==========================================

        System.out.println("\n===== BORROWING HISTORY =====");

        patronService.displayBorrowingHistory("P001");

        // ==========================================
        // BOOK RETURN
        // ==========================================

        System.out.println("\n===== BOOK RETURN =====");

        lendingService.returnBook(loan.getLoanId());

        // ==========================================
        // INVENTORY AFTER RETURN
        // ==========================================

        System.out.println("\n===== INVENTORY AFTER RETURN =====");

        inventoryService.displayInventorySummary();
        inventoryService.displayAvailableBooks();

        // ==========================================
        // ALL LOANS
        // ==========================================

        lendingService.displayAllLoans();

        // ==========================================
        // FINAL BORROWING HISTORY
        // ==========================================

        System.out.println("\n===== FINAL BORROWING HISTORY =====");

        patronService.displayBorrowingHistory("P001");
    }
}
