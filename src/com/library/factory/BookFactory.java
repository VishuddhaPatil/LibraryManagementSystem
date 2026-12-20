
package com.library.factory;

import com.library.entity.Book;

public class BookFactory {

    // Public constructor
    public BookFactory() {
    }

    public Book createBook(
            String bookId,
            String title,
            String author,
            String isbn,
            int publicationYear) {

        return new Book(
                bookId,
                title,
                author,
                isbn,
                publicationYear
        );
    }
}
