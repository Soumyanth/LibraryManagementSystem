package com.library.repository;

import com.library.entities.Patron;

import java.util.List;
import java.util.Optional;

public interface PatronRepository {
    void save(Patron patron);

    Optional<Patron> findById(int patronId);

    List<Patron> findAll();

    void deleteById(int patronId);
}
