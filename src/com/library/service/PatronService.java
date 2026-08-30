package com.library.service;

import com.library.entities.Loan;
import com.library.entities.Patron;
import com.library.repository.PatronRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

public class PatronService {

    private static final Logger logger =
            LoggerFactory.getLogger(PatronService.class);

    private final PatronRepository patronRepository;

    public PatronService(PatronRepository patronRepository) {
        this.patronRepository = patronRepository;
    }

    public void addPatron(Patron patron) {

        validatePatron(patron);

        patronRepository.save(patron);

        logger.info(
                "Patron added successfully. Patron ID: {}, Name: {}",
                patron.getPatronId(),
                patron.getName()
        );
    }

    public void updatePatron(Patron patron) {

        validatePatron(patron);

        Optional<Patron> existingPatron =
                patronRepository.findById(patron.getPatronId());

        if (existingPatron.isEmpty()) {

            logger.warn(
                    "Attempt to update non-existing patron. Patron ID: {}",
                    patron.getPatronId()
            );

            throw new IllegalArgumentException(
                    "Patron not found with ID: "
                            + patron.getPatronId()
            );
        }

        patronRepository.save(patron);

        logger.info(
                "Patron updated successfully. Patron ID: {}, Name: {}",
                patron.getPatronId(),
                patron.getName()
        );
    }

    public Patron findPatronById(int patronId) {

        Optional<Patron> patron =
                patronRepository.findById(patronId);

        if (patron.isEmpty()) {

            logger.warn(
                    "Patron not found. Patron ID: {}",
                    patronId
            );

            throw new IllegalArgumentException(
                    "Patron not found with ID: " + patronId
            );
        }

        return patron.get();
    }

    public List<Loan> getBorrowingHistory(int patronId) {

        Patron patron = findPatronById(patronId);

        return patron.getBorrowingHistory();
    }

    private void validatePatron(Patron patron) {

        if (patron == null) {

            throw new IllegalArgumentException(
                    "Patron cannot be null"
            );
        }
    }
}