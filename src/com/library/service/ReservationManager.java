package com.library.service;

import com.library.entities.Book;
import com.library.entities.BookStatus;
import com.library.entities.Patron;
import com.library.entities.Reservation;
import com.library.observer.BookObserver;
import com.library.observer.PatronNotificationObserver;
import com.library.repository.ReservationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReservationManager {

    private static final Logger logger =
            LoggerFactory.getLogger(ReservationManager.class);

    private final ReservationRepository reservationRepository;
    private final Map<Integer, List<BookObserver>> observers =
            new HashMap<>();

    private int reservationIdCounter = 1;

    public ReservationManager(
            ReservationRepository reservationRepository) {

        this.reservationRepository = reservationRepository;
    }

    public void reserveBook(Book book, Patron patron) {

        // Validate book
        if (book == null) {

            logger.warn(
                    "Book reservation failed. Book cannot be null"
            );

            throw new IllegalArgumentException(
                    "Book cannot be null"
            );
        }

        // Validate patron
        if (patron == null) {

            logger.warn(
                    "Book reservation failed. Patron cannot be null"
            );

            throw new IllegalArgumentException(
                    "Patron cannot be null"
            );
        }

        // Only borrowed books can be reserved
        if (book.getBookStatus() != BookStatus.BORROWED) {

            logger.warn(
                    "Reservation failed. Book is not borrowed. Book ID: {}, Status: {}",
                    book.getBookId(),
                    book.getBookStatus()
            );

            throw new IllegalStateException(
                    "Only borrowed books can be reserved"
            );
        }

        // Create reservation
        Reservation reservation = new Reservation(
                reservationIdCounter++,
                book,
                patron,
                LocalDate.now()
        );

        // Save reservation
        reservationRepository.save(reservation);

        // Create observer for patron
        BookObserver observer =
                new PatronNotificationObserver(patron);

        // Register observer for this book
        observers
                .computeIfAbsent(
                        book.getBookId(),
                        id -> new ArrayList<>()
                )
                .add(observer);

        logger.info(
                "Book reserved successfully. Book ID: {}, Patron ID: {}, Reservation ID: {}",
                book.getBookId(),
                patron.getPatronId(),
                reservation.getReservationId()
        );
    }

    public void notifyObservers(Book book) {

        if (book == null) {

            logger.warn(
                    "Book notification failed. Book cannot be null"
            );

            throw new IllegalArgumentException(
                    "Book cannot be null"
            );
        }

        List<BookObserver> bookObservers =
                observers.get(book.getBookId());

        // No one reserved this book
        if (bookObservers == null) {
            return;
        }

        // Notify all waiting patrons
        for (BookObserver observer : bookObservers) {
            observer.update(book);
        }

        logger.info(
                "Reservation notifications sent. Book ID: {}, Patrons notified: {}",
                book.getBookId(),
                bookObservers.size()
        );
    }

    public void removeObserver(
            int bookId,
            BookObserver observer) {

        List<BookObserver> bookObservers =
                observers.get(bookId);

        if (bookObservers != null) {

            bookObservers.remove(observer);

            // Clean up empty list
            if (bookObservers.isEmpty()) {
                observers.remove(bookId);
            }
        }
    }
}