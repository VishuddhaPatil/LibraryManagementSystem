
package com.library.service;

import com.library.entity.Book;
import com.library.interfaces.BookSearchStrategy;
import com.library.interfaces.LibraryRepository;

import java.util.ArrayList;
import java.util.List;

public class BookSearchService {

    private final LibraryRepository library;

    public BookSearchService(LibraryRepository library) {

        if (library == null) {
            throw new IllegalArgumentException(
                    "Library cannot be null."
            );
        }

        this.library = library;
    }

    public List<Book> search(BookSearchStrategy strategy, String keyword) {

        if (strategy == null) {
            throw new IllegalArgumentException(
                    "Search strategy cannot be null."
            );
        }

        List<Book> books = new ArrayList<>(
                library.getBooks().values()
        );

        return strategy.search(books, keyword);
    }
}
