
package com.library.interfaces;

import com.library.entity.Book;

import java.util.List;

public interface BookSearchStrategy {

    List<Book> search(List<Book> books, String keyword);
}
