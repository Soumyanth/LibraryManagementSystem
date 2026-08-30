package com.library.observer;

import com.library.entities.Book;

public interface BookObserver {
    void update(Book book);
}