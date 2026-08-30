package com.library.repository.impl;

import com.library.entities.Patron;
import com.library.repository.PatronRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryPatronRepository implements PatronRepository {
    private static final Logger logger =
            LoggerFactory.getLogger(InMemoryPatronRepository.class);
    private final Map<Integer, Patron> patrons = new HashMap<>();

    @Override
    public void save(Patron patron) {
        if (patron == null) {
            throw new IllegalArgumentException("Patron cannot be null");
        }
        patrons.put(patron.getPatronId(), patron);
    }

    @Override
    public Optional<Patron> findById(int patronId) {
        return Optional.ofNullable(patrons.get(patronId));
    }

    @Override
    public List<Patron> findAll() {
        return new ArrayList<>(patrons.values());
    }

    @Override
    public void deleteById(int patronId) {
        if (!patrons.containsKey(patronId)) {
            logger.warn("Cannot delete patron. patron not found. patron ID: {}", patronId);
            throw new IllegalArgumentException("Patron not found with ID: " + patronId);
        }
        patrons.remove(patronId);
    }
}