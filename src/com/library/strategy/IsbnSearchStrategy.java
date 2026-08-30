package com.library.strategy;

import com.library.entities.Book;

import java.util.ArrayList;
import java.util.List;

public class IsbnSearchStrategy implements BookSearchStrategy {
    @Override
    public List<Book> search(List<Book> books, String keyword) {
        List<Book> results = new ArrayList<>();
        for(Book book : books){
            if(book.getIsbn().contains(keyword)){
                results.add(book);
            }

        }
        return results;
    }
}
