package com.library.entities;

public class Book {

    private int bookId;
    private String title;
    private String author;
    private String isbn;
    private int publicationYear;
    private BookStatus bookStatus;

    public Book(int bookId, String title, String author, String isbn, int publicationYear, BookStatus bookStatus) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
        this.bookStatus = bookStatus;
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public BookStatus getBookStatus() {
        return bookStatus;
    }

    public void markAsBorrowed() {
        if (bookStatus == BookStatus.BORROWED) {
            throw new IllegalStateException("Book is already borrowed");
        }
        bookStatus = BookStatus.BORROWED;
    }

    public void markAsAvailable() {
        bookStatus = BookStatus.AVAILABLE;
    }
}
