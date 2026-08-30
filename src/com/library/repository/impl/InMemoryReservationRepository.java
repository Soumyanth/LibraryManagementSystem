package com.library.repository.impl;

import com.library.entities.Reservation;
import com.library.repository.ReservationRepository;

import java.util.ArrayList;
import java.util.List;

public class InMemoryReservationRepository implements ReservationRepository {
    private final List<Reservation> reservations = new ArrayList<>();

    @Override
    public void save(Reservation reservation) {
        if (reservation == null) {
            throw new IllegalArgumentException("Reservation cannot be null");
        }
        reservations.add(reservation);
    }

    @Override
    public List<Reservation> findByBookId(int bookId) {
        List<Reservation> result = new ArrayList<>();
        for (Reservation reservation : reservations) {
            if (reservation.getBook().getBookId() == bookId) {
                result.add(reservation);
            }
        }
        return result;
    }

    @Override
    public void delete(Reservation reservation) {
        reservations.remove(reservation);
    }
}