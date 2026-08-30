package com.library.service;

import com.library.entities.Book;
import com.library.entities.BookStatus;
import com.library.repository.BookRepository;
import com.library.strategy.BookSearchStrategy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

public class BookService {

    private static final Logger logger =
            LoggerFactory.getLogger(BookService.class);

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public void addBook(Book book) {

        validateBook(book);
        if (bookRepository.findById(book.getBookId()).isPresent()) {

            logger.warn(
                    "Cannot add book. Book ID already exists: {}",
                    book.getBookId()
            );

            throw new IllegalArgumentException(
                    "Book already exists with ID: "
                            + book.getBookId()
            );
        }

        bookRepository.save(book);

        logger.info(
                "Book added successfully. Book ID: {}, Title: {}",
                book.getBookId(),
                book.getTitle()
        );
    }

    public void removeBook(int bookId) {

        Optional<Book> existingBook =
                bookRepository.findById(bookId);

        if (existingBook.isEmpty()) {

            logger.warn(
                    "Attempt to remove non-existing book. Book ID: {}",
                    bookId
            );

            throw new IllegalArgumentException(
                    "Book not found with ID: " + bookId
            );
        }

        if (existingBook.get().getBookStatus() == BookStatus.BORROWED) {

            logger.warn(
                    "Attempt to remove borrowed book. Book ID: {}",
                    bookId
            );

            throw new IllegalStateException(
                    "Cannot remove a borrowed book"
            );
        }

        bookRepository.deleteById(bookId);

        logger.info(
                "Book removed successfully. Book ID: {}",
                bookId
        );
    }

    public void updateBook(Book book) {

        validateBook(book);

        Optional<Book> currentBook =
                bookRepository.findById(book.getBookId());

        if (currentBook.isEmpty()) {

            logger.warn(
                    "Attempt to update non-existing book. Book ID: {}",
                    book.getBookId()
            );

            throw new IllegalArgumentException(
                    "Book not found with ID: " + book.getBookId()
            );
        }

        bookRepository.save(book);

        logger.info(
                "Book updated successfully. Book ID: {}, Title: {}",
                book.getBookId(),
                book.getTitle()
        );
    }

    public List<Book> searchBooks(
            String keyword,
            BookSearchStrategy strategy) {

        if (keyword == null || keyword.isBlank()) {
            throw new IllegalArgumentException(
                    "Search keyword cannot be null or empty"
            );
        }

        if (strategy == null) {
            throw new IllegalArgumentException(
                    "Search strategy cannot be null"
            );
        }

        return strategy.search(
                bookRepository.findAll(),
                keyword
        );
    }

    private void validateBook(Book book) {

        if (book == null) {
            throw new IllegalArgumentException(
                    "Book cannot be null"
            );
        }
    }
}