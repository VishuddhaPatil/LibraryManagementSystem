
package com.library.observer;

import com.library.entity.Book;

public class PatronNotificationObserver
        implements BookAvailabilityObserver {

    @Override
    public void onBookAvailable(Book book) {

        System.out.println("\n===== BOOK AVAILABILITY NOTIFICATION =====");

        System.out.println(
                "Notification: \"" + book.getTitle()
                        + "\" is now available in the library."
        );
    }
}
