
package com.library.service;

import com.library.entity.Book;
import com.library.interfaces.BookSearchStrategy;

import java.util.List;
import java.util.stream.Collectors;

public class AuthorSearchStrategy implements BookSearchStrategy {

    @Override
    public List<Book> search(List<Book> books, String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            return List.of();
        }

        return books.stream()
                .filter(book -> book.getAuthor()
                        .toLowerCase()
                        .contains(keyword.trim().toLowerCase()))
                .collect(Collectors.toList());
    }
}
