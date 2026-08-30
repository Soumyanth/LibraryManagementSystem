package com.library.observer;

public interface BookSubject {
    void addObserver(BookObserver observer);

    void removeObserver(BookObserver observer);

    void notifyObservers();
}