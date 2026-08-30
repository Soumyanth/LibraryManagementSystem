package com.library.repository.impl;

import com.library.entities.Book;
import com.library.repository.BookRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryBookRepository implements BookRepository {
    private static final Logger logger =
            LoggerFactory.getLogger(InMemoryBookRepository.class);
    private final Map<Integer, Book> books = new HashMap<>();

    @Override
    public void save(Book book) {
        books.put(book.getBookId(), book);
    }

    @Override
    public Optional<Book> findById(int bookId) {
        return Optional.ofNullable(books.get(bookId));
    }

    @Override
    public List<Book> findAll() {
        return new ArrayList<>(books.values());
    }

    @Override
    public void deleteById(int bookId) {

        if (!books.containsKey(bookId)) {
            logger.warn( "Cannot delete book. Book not found. Book ID: {}", bookId );
            throw new IllegalArgumentException(
                    "Book not found with ID: " + bookId
            );
        }

        books.remove(bookId);
    }
}