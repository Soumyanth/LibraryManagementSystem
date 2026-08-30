package com.library.repository;

import com.library.entities.Book;

import java.util.List;
import java.util.Optional;

public interface BookRepository {
    void save(Book book);

    Optional<Book> findById(int bookId);

    List<Book> findAll();

    void deleteById(int bookId);
}