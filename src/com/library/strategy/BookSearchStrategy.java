package com.library.strategy;

import com.library.entities.Book;
import java.util.List;

public interface BookSearchStrategy {
    List<Book> search(List<Book> books, String keyword);
}
