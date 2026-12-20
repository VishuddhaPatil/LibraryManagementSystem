# 📚 Library Management System

A console-based **Library Management System** developed using Core Java to manage books, patrons, book lending, returns, and inventory.

This project demonstrates Object-Oriented Programming (OOP), SOLID principles, design patterns, Java Collections Framework, custom exception handling, and logging.

---

## 🚀 Project Overview

The Library Management System provides a simple way to manage library operations through a Java console application.

It supports book management, patron registration, book searches, borrowing and returning books, inventory tracking, and availability notifications.

**Key Highlights:**
- Object-Oriented Programming concepts
- SOLID design principles
- Factory, Strategy, and Observer design patterns
- In-memory data management using Java Collections
- Custom exception handling
- Application logging using Java Util Logging
- Modular, layered architecture

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application development |
| OpenJDK 27 | Java Development Kit |
| IntelliJ IDEA | Development environment |
| Java Collections Framework | In-memory data management |
| Java Util Logging | Application logging |
| Git & GitHub | Version control |

---

## ✨ Features

### 📖 Book Management
- Add new books.
- Update book details.
- Remove books.
- Search books by title, author, and ISBN.
- Prevent duplicate book IDs and ISBNs.

### 👤 Patron Management
- Register new patrons.
- Update patron information.
- Retrieve patron details.
- Maintain individual borrowing histories.
- Prevent duplicate patron IDs and email addresses.

### 🔄 Lending Management
- Check out available books.
- Return borrowed books.
- Generate unique loan IDs.
- Calculate due dates using a 14-day loan period.
- Prevent duplicate checkout of borrowed books.
- Track ACTIVE and RETURNED loan statuses.

### 📊 Inventory Management
- Display total books.
- Display available books.
- Display borrowed books.
- Display registered patrons.
- Display total loans.

### 🔔 Book Availability Notifications
- Notify registered observers when a returned book becomes available.

### ⚠️ Exception Handling
Custom exceptions provide meaningful error handling for:
- BookNotFoundException
- BookUnavailableException
- PatronNotFoundException
- LoanNotFoundException
- DuplicateBookException
- DuplicatePatronException

---

## 🏗️ Project Structure

```text
LibraryManagementSystem/
│
├── src/
│   └── com/
│       └── library/
│           │
│           ├── Main.java
│           │
│           ├── entity/
│           │   ├── Book.java
│           │   ├── Library.java
│           │   ├── Loan.java
│           │   ├── LoanStatus.java
│           │   ├── Patron.java
│           │   └── Person.java
│           │
│           ├── service/
│           │   ├── BookService.java
│           │   ├── PatronService.java
│           │   ├── LendingService.java
│           │   ├── InventoryService.java
│           │   ├── BookSearchService.java
│           │   ├── TitleSearchStrategy.java
│           │   ├── AuthorSearchStrategy.java
│           │   └── ISBNSearchStrategy.java
│           │
│           ├── interfaces/
│           │
│           ├── factory/
│           │   └── BookFactory.java
│           │
│           ├── observer/
│           │   ├── BookAvailabilityNotifier.java
│           │   ├── BookAvailabilityObserver.java
│           │   └── PatronNotificationObserver.java
│           │
│           ├── exception/
│           │   ├── BookNotFoundException.java
│           │   ├── BookUnavailableException.java
│           │   ├── DuplicateBookException.java
│           │   ├── DuplicatePatronException.java
│           │   ├── LoanNotFoundException.java
│           │   └── PatronNotFoundException.java
│           │
│           └── util/
│               └── LibraryLogger.java
│
├── docs/
│   └── Design_Documentation.md
│
├── .gitignore
├── README.md
└──
```

---

## 🧠 Object-Oriented Programming Concepts

| Concept | Implementation |
|---|---|
| Encapsulation | Private fields and controlled access through methods |
| Inheritance | Patron extends Person |
| Abstraction | Abstract Person class and interfaces |
| Polymorphism | Person references and interchangeable search strategies |

---

## 🧩 SOLID Principles

- **S — Single Responsibility Principle:** Separate services handle books, patrons, lending, inventory, and searching.
- **O — Open/Closed Principle:** New search strategies can be introduced without modifying the search coordinator.
- **L — Liskov Substitution Principle:** Patron can be used wherever a Person reference is expected.
- **I — Interface Segregation Principle:** Focused interfaces define specific responsibilities.
- **D — Dependency Inversion Principle:** Services depend on the LibraryRepository abstraction through constructor injection.

---

## 🎨 Design Patterns

### 1. Factory Pattern
`BookFactory` centralizes Book object creation.

### 2. Strategy Pattern
`BookSearchStrategy` supports multiple search implementations:
- TitleSearchStrategy
- AuthorSearchStrategy
- ISBNSearchStrategy

### 3. Observer Pattern
`BookAvailabilityNotifier` notifies registered observers when a borrowed book is returned.

---

## ⚙️ Installation and Execution

### Prerequisites

- Java JDK 17 or later
- IntelliJ IDEA or another Java IDE
- Git

### Step 1: Clone the Repository

```bash
git clone https://github.com/VishuddhaPatil/LibraryManagementSystem.git
```

### Step 2: Open the Project

Open the cloned `LibraryManagementSystem` folder in IntelliJ IDEA.

### Step 3: Configure JDK

Configure a suitable JDK in IntelliJ IDEA.

### Step 4: Run the Application

Locate:

```text
src/com/library/Main.java
```

Run the `Main` class.

---

## 🖥️ Application Workflow

The application demonstrates the following workflow:

1. Initialize the library.
2. Create and add books using BookFactory.
3. Search books using different search strategies.
4. Register a library patron.
5. Display initial inventory.
6. Check out an available book.
7. Update inventory and borrowing history.
8. Attempt a duplicate checkout and validate the error.
9. Return the borrowed book.
10. Notify observers about book availability.
11. Display final inventory and loan history.

---

## 📚 Documentation

Detailed design documentation is available here:

[`docs/Design_Documentation.md`](docs/Design_Documentation.md)

It covers:
- Project architecture
- OOP concepts
- SOLID principles
- Design patterns
- Collections Framework
- Validation and exception handling
- Logging
- Application workflow

---

## 💾 Data Management

This project uses in-memory collections such as `LinkedHashMap` and `ArrayList`.

No external database, API, or persistent storage is required.

Application data is maintained during runtime and is not automatically saved after the application terminates.

---

## 👩‍💻 Author

**Vishuddha Patil**

- GitHub: [VishuddhaPatil](https://github.com/VishuddhaPatil)
- LinkedIn: [Vishuddha Patil](https://www.linkedin.com/in/vishuddha-patil-a2813214b/)

---

## 📄 License

This project was developed for educational and learning purposes.
