package com.library.observer;

import com.library.entities.Book;
import com.library.entities.Patron;

public class PatronNotificationObserver implements BookObserver {
    private final Patron patron;

    public PatronNotificationObserver(Patron patron) {
        this.patron = patron;
    }

    @Override
    public void update(Book book) {
        System.out.println("Notification to " + patron.getName() + ": Book '" + book.getTitle() + "' is now available.");
    }
}