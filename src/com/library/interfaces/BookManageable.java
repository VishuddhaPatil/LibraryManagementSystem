
package com.library.interfaces;

import com.library.entity.Book;

public interface BookManageable {

    void addBook(Book book);

    void removeBook(String bookId);

    void updateBook(
            String bookId,
            String title,
            String author,
            String isbn,
            int publicationYear
    );
}
