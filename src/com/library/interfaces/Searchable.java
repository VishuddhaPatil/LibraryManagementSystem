
package com.library.interfaces;

import com.library.entity.Book;
import java.util.List;

public interface Searchable {

    List<Book> searchByTitle(String title);

    List<Book> searchByAuthor(String author);

    Book searchByISBN(String isbn);
}
