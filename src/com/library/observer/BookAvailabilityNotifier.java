
package com.library.observer;

import com.library.entity.Book;
import java.util.ArrayList;
import java.util.List;

public class BookAvailabilityNotifier {

    private final List<BookAvailabilityObserver> observers =
            new ArrayList<>();

    public void addObserver(BookAvailabilityObserver observer) {
        if (observer == null) {
            throw new IllegalArgumentException(
                    "Observer cannot be null."
            );
        }

        observers.add(observer);
    }

    public void removeObserver(BookAvailabilityObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers(Book book) {
        for (BookAvailabilityObserver observer : observers) {
            observer.onBookAvailable(book);
        }
    }
}
