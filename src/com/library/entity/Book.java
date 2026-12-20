
package com.library.entity;

public class Book {

    private String bookId;
    private String title;
    private String author;
    private String isbn;
    private int publicationYear;
    private boolean available;

    // Constructor
    public Book(String bookId, String title, String author,
                String isbn, int publicationYear) {

        this.bookId = bookId;
        setTitle(title);
        setAuthor(author);
        setIsbn(isbn);
        setPublicationYear(publicationYear);
        this.available = true;
    }

    // Getters
    public String getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public boolean isAvailable() {
        return available;
    }

    // Setters with validation
    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Book title cannot be empty.");
        }
        this.title = title.trim();
    }

    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be empty.");
        }
        this.author = author.trim();
    }

    public void setIsbn(String isbn) {
        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("ISBN cannot be empty.");
        }
        this.isbn = isbn.trim();
    }

    public void setPublicationYear(int publicationYear) {
        if (publicationYear <= 0 ||
                publicationYear > java.time.Year.now().getValue()) {
            throw new IllegalArgumentException("Invalid publication year.");
        }
        this.publicationYear = publicationYear;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Display book information
    @Override
    public String toString() {
        return "Book Details {" +
                "\n Book ID: " + bookId +
                "\n Title: " + title +
                "\n Author: " + author +
                "\n ISBN: " + isbn +
                "\n Publication Year: " + publicationYear +
                "\n Available: " + available +
                "\n}";
    }
}
