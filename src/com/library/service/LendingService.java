package com.library.service;

import com.library.entities.Book;
import com.library.entities.BookStatus;
import com.library.entities.Loan;
import com.library.entities.LoanStatus;
import com.library.entities.Patron;
import com.library.repository.BookRepository;
import com.library.repository.LoanRepository;
import com.library.repository.PatronRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;

public class LendingService {

    private static final Logger logger =
            LoggerFactory.getLogger(LendingService.class);

    private final BookRepository bookRepository;
    private final PatronRepository patronRepository;
    private final LoanRepository loanRepository;
    private final ReservationManager reservationManager;

    private int loanIdCounter = 1;

    public LendingService(
            BookRepository bookRepository,
            PatronRepository patronRepository,
            LoanRepository loanRepository,
            ReservationManager reservationManager) {

        this.bookRepository = bookRepository;
        this.patronRepository = patronRepository;
        this.loanRepository = loanRepository;
        this.reservationManager = reservationManager;
    }

    public Loan checkoutBook(int bookId, int patronId) {

        // Find book
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> {
                    logger.warn(
                            "Checkout failed. Book not found. Book ID: {}",
                            bookId
                    );

                    return new IllegalArgumentException(
                            "Book not found with ID: " + bookId
                    );
                });

        // Check book availability
        if (book.getBookStatus() != BookStatus.AVAILABLE) {

            logger.warn(
                    "Checkout failed. Book is not available. Book ID: {}, Status: {}",
                    bookId,
                    book.getBookStatus()
            );

            throw new IllegalStateException(
                    "Book is not available for checkout"
            );
        }

        // Find patron
        Patron patron = patronRepository.findById(patronId)
                .orElseThrow(() -> {
                    logger.warn(
                            "Checkout failed. Patron not found. Patron ID: {}",
                            patronId
                    );

                    return new IllegalArgumentException(
                            "Patron not found with ID: " + patronId
                    );
                });

        // Create loan
        Loan loan = new Loan(
                loanIdCounter++,
                book,
                patron,
                LocalDate.now(),
                null,
                LoanStatus.ACTIVE
        );

        // Change book status
        book.markAsBorrowed();

        // Add loan to patron history
        patron.addLoan(loan);

        // Save loan
        loanRepository.save(loan);

        logger.info(
                "Book checked out successfully. Book ID: {}, Patron ID: {}, Loan ID: {}",
                bookId,
                patronId,
                loan.getLoanId()
        );

        return loan;
    }

    public void returnBook(int bookId) {

        // Find active loan
        Loan loan = loanRepository.findActiveLoanByBookId(bookId)
                .orElseThrow(() -> {
                    logger.warn(
                            "Return failed. No active loan found. Book ID: {}",
                            bookId
                    );

                    return new IllegalArgumentException(
                            "No active loan found for book ID: " + bookId
                    );
                });

        // Mark loan as returned
        loan.markAsReturned();

        // Mark book as available
        loan.getBook().markAsAvailable();

        // Save updated loan
        loanRepository.save(loan);

        // Notify patrons waiting for this book
        reservationManager.notifyObservers(loan.getBook());

        logger.info(
                "Book returned successfully. Book ID: {}, Loan ID: {}",
                bookId,
                loan.getLoanId()
        );
    }
}