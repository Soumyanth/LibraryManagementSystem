package com.library.entities;

import java.time.LocalDate;

public class Loan {
    private final int loanId;
    private final Book book;
    private final Patron patron;
    private final LocalDate checkoutDate;
    private LocalDate returnDate;
    private LoanStatus loanStatus;

    public Loan(int loanId, Book book, Patron patron, LocalDate checkoutDate, LocalDate returnDate, LoanStatus loanStatus) {
        this.loanId = loanId;
        this.book = book;
        this.patron = patron;
        this.checkoutDate = checkoutDate;
        this.returnDate = returnDate;
        this.loanStatus = loanStatus;
    }

    public int getLoanId() {
        return loanId;
    }

    public Book getBook() {
        return book;
    }

    public Patron getPatron() {
        return patron;
    }

    public LocalDate getCheckoutDate() {
        return checkoutDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public LoanStatus getLoanStatus() {
        return loanStatus;
    }

    public void markAsReturned() {
        if (loanStatus == LoanStatus.RETURNED) {
            throw new IllegalStateException("Loan is already returned");
        }
        this.loanStatus = LoanStatus.RETURNED;
        this.returnDate = LocalDate.now();
    }
}