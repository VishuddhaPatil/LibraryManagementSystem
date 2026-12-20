
package com.library.observer;

import com.library.entity.Book;

public interface BookAvailabilityObserver {

    void onBookAvailable(Book book);
}

