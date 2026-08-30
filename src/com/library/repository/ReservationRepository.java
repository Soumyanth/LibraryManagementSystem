package com.library.repository;

import com.library.entities.Reservation;

import java.util.List;

public interface ReservationRepository {
    void save(Reservation reservation);

    List<Reservation> findByBookId(int bookId);

    void delete(Reservation reservation);
}