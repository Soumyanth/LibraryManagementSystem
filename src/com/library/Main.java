package com.library;

import com.library.entities.Book;
import com.library.entities.BookStatus;
import com.library.entities.Loan;
import com.library.entities.Patron;
import com.library.repository.BookRepository;
import com.library.repository.LoanRepository;
import com.library.repository.PatronRepository;
import com.library.repository.ReservationRepository;
import com.library.repository.impl.InMemoryBookRepository;
import com.library.repository.impl.InMemoryLoanRepository;
import com.library.repository.impl.InMemoryPatronRepository;
import com.library.repository.impl.InMemoryReservationRepository;
import com.library.service.BookService;
import com.library.service.LendingService;
import com.library.service.PatronService;
import com.library.service.ReservationManager;
import com.library.strategy.AuthorSearchStrategy;
import com.library.strategy.BookSearchStrategy;
import com.library.strategy.TitleSearchStrategy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class Main {

    private static final Logger logger =
            LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {

        logger.info("Library Management System started");

        try {

            // =====================================================
            // 1. CREATE REPOSITORIES
            // =====================================================

            BookRepository bookRepository =
                    new InMemoryBookRepository();

            PatronRepository patronRepository =
                    new InMemoryPatronRepository();

            LoanRepository loanRepository =
                    new InMemoryLoanRepository();

            ReservationRepository reservationRepository =
                    new InMemoryReservationRepository();


            // =====================================================
            // 2. CREATE SERVICES
            // =====================================================

            BookService bookService =
                    new BookService(bookRepository);

            PatronService patronService =
                    new PatronService(patronRepository);

            ReservationManager reservationManager =
                    new ReservationManager(reservationRepository);

            LendingService lendingService =
                    new LendingService(
                            bookRepository,
                            patronRepository,
                            loanRepository,
                            reservationManager
                    );


            // =====================================================
            // 3. CREATE BOOKS
            // =====================================================

            Book book1 =
                    new Book(
                            101,
                            "Effective Java",
                            "Joshua Bloch",
                            "9780134685991",
                            2018,
                            BookStatus.AVAILABLE
                    );

            Book book2 =
                    new Book(
                            102,
                            "Clean Code",
                            "Robert C. Martin",
                            "9780132350884",
                            2008,
                            BookStatus.AVAILABLE
                    );

            Book book3 =
                    new Book(
                            103,
                            "Head First Java",
                            "Kathy Sierra",
                            "9780596009205",
                            2005,
                            BookStatus.AVAILABLE
                    );


            // =====================================================
            // 4. ADD BOOKS
            // =====================================================

            bookService.addBook(book1);
            bookService.addBook(book2);
            bookService.addBook(book3);

            System.out.println("Books added successfully.");
            System.out.println();


            // =====================================================
            // 5. CREATE PATRONS
            // =====================================================

            Patron patron1 =
                    new Patron(
                            501,
                            "Soumyanth",
                            "soumyanth@gmail.com",
                            "9999999999"
                    );

            Patron patron2 =
                    new Patron(
                            502,
                            "Rahul",
                            "rahul@gmail.com",
                            "8888888888"
                    );


            // =====================================================
            // 6. ADD PATRONS
            // =====================================================

            patronService.addPatron(patron1);
            patronService.addPatron(patron2);

            System.out.println("Patrons added successfully.");
            System.out.println();


            // =====================================================
            // 7. SEARCH BOOKS - STRATEGY PATTERN
            // =====================================================

            System.out.println("===== SEARCH BY TITLE =====");

            BookSearchStrategy titleStrategy =
                    new TitleSearchStrategy();

            List<Book> titleResults =
                    bookService.searchBooks(
                            "Java",
                            titleStrategy
                    );

            for (Book book : titleResults) {
                System.out.println(
                        book.getBookId()
                                + " - "
                                + book.getTitle()
                );
            }

            System.out.println();


            // =====================================================
            // 8. SEARCH BY AUTHOR
            // =====================================================

            System.out.println("===== SEARCH BY AUTHOR =====");

            BookSearchStrategy authorStrategy =
                    new AuthorSearchStrategy();

            List<Book> authorResults =
                    bookService.searchBooks(
                            "Joshua",
                            authorStrategy
                    );

            for (Book book : authorResults) {
                System.out.println(
                        book.getBookId()
                                + " - "
                                + book.getTitle()
                                + " - "
                                + book.getAuthor()
                );
            }

            System.out.println();


            // =====================================================
            // 9. CHECKOUT BOOK
            // =====================================================

            System.out.println("===== CHECKOUT BOOK =====");

            Loan loan =
                    lendingService.checkoutBook(101, 501);

            System.out.println(
                    "Book: "
                            + loan.getBook().getTitle()
            );

            System.out.println(
                    "Patron: "
                            + loan.getPatron().getName()
            );

            System.out.println(
                    "Loan Status: "
                            + loan.getLoanStatus()
            );

            System.out.println(
                    "Checkout Date: "
                            + loan.getCheckoutDate()
            );

            System.out.println(
                    "Book Status: "
                            + book1.getBookStatus()
            );

            System.out.println();


            // =====================================================
            // 10. RESERVE BORROWED BOOK
            // =====================================================

            System.out.println("===== RESERVATION =====");

            reservationManager.reserveBook(
                    book1,
                    patron2
            );

            System.out.println(
                    patron2.getName()
                            + " reserved "
                            + book1.getTitle()
            );

            System.out.println();


            // =====================================================
            // 11. RETURN BOOK
            // =====================================================

            System.out.println("===== RETURN BOOK =====");

            lendingService.returnBook(101);

            System.out.println(
                    "Book Status: "
                            + book1.getBookStatus()
            );

            System.out.println(
                    "Loan Status: "
                            + loan.getLoanStatus()
            );

            System.out.println(
                    "Return Date: "
                            + loan.getReturnDate()
            );

            System.out.println();


            // =====================================================
            // 12. CHECK BORROWING HISTORY
            // =====================================================

            System.out.println("===== BORROWING HISTORY =====");

            List<Loan> history =
                    patronService.getBorrowingHistory(501);

            for (Loan historyLoan : history) {

                System.out.println(
                        "Book: "
                                + historyLoan
                                .getBook()
                                .getTitle()
                );

                System.out.println(
                        "Checkout Date: "
                                + historyLoan
                                .getCheckoutDate()
                );

                System.out.println(
                        "Return Date: "
                                + historyLoan
                                .getReturnDate()
                );

                System.out.println(
                        "Status: "
                                + historyLoan
                                .getLoanStatus()
                );

                System.out.println();
            }


            // =====================================================
            // 13. FINAL INVENTORY STATUS
            // =====================================================

            System.out.println(
                    "===== LIBRARY INVENTORY ====="
            );

            List<Book> books =
                    bookRepository.findAll();

            for (Book book : books) {

                System.out.println(
                        book.getBookId()
                                + " | "
                                + book.getTitle()
                                + " | "
                                + book.getBookStatus()
                );
            }

            logger.info(
                    "Library Management System completed successfully"
            );

        } catch (Exception e) {

            logger.error(
                    "Unexpected error occurred in Library Management System",
                    e
            );
        }
    }
}