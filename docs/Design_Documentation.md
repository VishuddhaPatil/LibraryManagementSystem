# Library Management System — Design Documentation

## 1. Project Overview

The Library Management System is a Java-based application designed to manage library books, patrons, borrowing, returns, and inventory.

The project demonstrates object-oriented programming, SOLID principles, design patterns, Java Collections Framework, custom exception handling, and application logging.

The application uses an in-memory data management approach. No database, external API, or persistent storage is required.

## 2. Technologies Used

- Programming Language: Java
- JDK: OpenJDK 27
- IDE: IntelliJ IDEA
- Collections: ArrayList, LinkedHashMap, List, Map
- Logging: Java Util Logging (`java.util.logging`)
- Version Control: Git and GitHub

## 3. Main Features

### Book Management

- Add books to the library.
- Remove books.
- Update book details.
- Search books by title, author, and ISBN.
- Prevent duplicate book IDs and ISBNs.

### Patron Management

- Register new patrons.
- Update patron information.
- Retrieve patron details.
- Maintain individual borrowing histories.
- Prevent duplicate patron IDs and email addresses.

### Lending Management

- Check out available books.
- Return borrowed books.
- Generate unique loan IDs.
- Calculate due dates using a 14-day loan period.
- Prevent checkout of books that are already borrowed.
- Track loan status as ACTIVE or RETURNED.
- Prevent returning an already-returned loan.

### Inventory Management

- Display total books.
- Display available books.
- Display borrowed books.
- Display total registered patrons and loans.

### Notifications

- Notify observers when a returned book becomes available.

## 4. Project Architecture

The project follows a layered, package-based structure.

```text
src/
└── com/library/
    ├── Main.java
    ├── entity/
    ├── service/
    ├── interfaces/
    ├── factory/
    ├── observer/
    ├── exception/
    └── util/
```

### Package Responsibilities

- **entity:** Contains core domain classes such as Book, Person, Patron, Loan, LoanStatus, and Library.
- **service:** Contains business logic for books, patrons, lending, inventory, and searching.
- **interfaces:** Contains contracts such as LibraryRepository, BookManageable, Searchable, and BookSearchStrategy.
- **factory:** Contains BookFactory for creating Book objects.
- **observer:** Contains availability notification interfaces and implementations.
- **exception:** Contains custom exceptions for missing records, duplicate records, and unavailable books.
- **util:** Contains shared utilities, including LibraryLogger.

## 5. Object-Oriented Programming Concepts

### Encapsulation

- Domain fields are private.
- Access to data is controlled through getters and setters.
- Borrowing history is exposed as an unmodifiable list.
- Library collections are exposed through unmodifiable map views.

### Inheritance

- Person is an abstract base class.
- Patron extends Person and inherits its common properties.

### Abstraction

- Person defines the abstract getRole() method.
- Interfaces define contracts for repository, search, and book-management operations.

### Polymorphism

- Patron objects can be referenced through the Person type.
- Book search implementations share the BookSearchStrategy interface.
- Different search strategies can be passed to BookSearchService.

## 6. SOLID Principles

### Single Responsibility Principle (SRP)

Each service has a focused responsibility:

- BookService manages book operations.
- PatronService manages patron operations.
- LendingService manages borrowing and returns.
- InventoryService manages inventory reporting.
- BookSearchService coordinates book searches.

### Open/Closed Principle (OCP)

The Strategy pattern allows new book search strategies to be introduced without modifying BookSearchService.

### Liskov Substitution Principle (LSP)

Patron extends Person and can be used wherever a Person reference is expected. PersonService works with the parent abstraction.

### Interface Segregation Principle (ISP)

BookManageable provides a focused contract for book-management operations instead of requiring clients to depend on unrelated operations.

### Dependency Inversion Principle (DIP)

Business services depend on the LibraryRepository abstraction rather than directly depending on the concrete Library implementation. Constructor injection supplies the repository dependency.

## 7. Design Patterns

### Factory Pattern

BookFactory centralizes the creation of Book objects.

### Strategy Pattern

BookSearchStrategy defines a common search contract. TitleSearchStrategy, AuthorSearchStrategy, and ISBNSearchStrategy provide different search algorithms.

### Observer Pattern

BookAvailabilityNotifier maintains registered observers. When a book is returned, observers receive a notification that the book is available again.

## 8. Collections Framework

The application uses Java collections to manage data in memory.

- LinkedHashMap stores books, patrons, and loans using unique identifiers while maintaining insertion order.
- ArrayList stores borrowing history and registered observers.
- List and Map interfaces support abstraction and flexible implementations.
- Streams are used for filtering and searching collections.
- Unmodifiable collection views help prevent external modification of library data.

## 9. Validation and Exception Handling

The application validates:

- Empty or invalid book and patron details.
- Duplicate book IDs and ISBNs.
- Duplicate patron IDs and email addresses.
- Invalid publication years.
- Missing books, patrons, or loans.
- Attempts to borrow unavailable books.
- Attempts to return a loan more than once.
- Invalid loan dates.

### Custom Exceptions

The application defines the following custom runtime exceptions in `com.library.exception`:

| Exception | Purpose |
|---|---|
| BookNotFoundException | Indicates that a requested book does not exist. |
| BookUnavailableException | Indicates that a book cannot currently be borrowed. |
| PatronNotFoundException | Indicates that a requested patron does not exist. |
| LoanNotFoundException | Indicates that a requested loan does not exist. |
| DuplicatePatronException | Indicates that a patron ID already exists. |
| DuplicateBookException | Indicates that a book ID or ISBN already exists. |

Other invalid arguments and invalid state operations are handled using standard Java exceptions such as IllegalArgumentException and IllegalStateException.

Invalid operations are rejected with meaningful exception messages.

## 10. Logging

The application uses Java Util Logging (`java.util.logging`).

LibraryLogger provides a shared logger configuration.

The application records important operations, including:

- Successful book additions.
- Successful patron registrations and updates.
- Successful book checkouts.
- Successful book returns.

Logging helps track important application operations and supports debugging.

## 11. Application Workflow

1. Initialize the library and its services.
2. Create and register books through BookFactory.
3. Search books using different search strategies.
4. Register a patron.
5. Display the initial inventory.
6. Check out an available book.
7. Update inventory and borrowing history.
8. Reject a duplicate checkout attempt.
9. Return the borrowed book.
10. Notify observers about book availability.
11. Display the final inventory and loan history.

## 12. Execution

Open the project in IntelliJ IDEA and configure a suitable JDK.

Run the main class:

`com.library.Main`

The application demonstrates book creation, searching, patron registration, checkout, return, inventory updates, notifications, validation, and logging.

## 13. Conclusion

The Library Management System demonstrates a modular Java application using object-oriented design, SOLID principles, design patterns, collections, custom exception handling, and logging.

The implementation separates domain entities from business services and uses interfaces to reduce coupling and improve maintainability.

The project provides a practical demonstration of applying core Java programming and software design concepts to a library management application.