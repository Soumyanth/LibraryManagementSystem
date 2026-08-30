package com.library.entities;

import java.time.LocalDate;

public class Reservation {
    private final int reservationId;
    private final Book book;
    private final Patron patron;
    private final LocalDate reservationDate;

    public Reservation(int reservationId, Book book, Patron patron, LocalDate reservationDate) {
        this.reservationId = reservationId;
        this.book = book;
        this.patron = patron;
        this.reservationDate = reservationDate;
    }

    public int getReservationId() {
        return reservationId;
    }

    public Book getBook() {
        return book;
    }

    public Patron getPatron() {
        return patron;
    }

    public LocalDate getReservationDate() {
        return reservationDate;
    }
}