package com.library.repository;

import com.library.entities.Loan;

import java.util.List;
import java.util.Optional;

public interface LoanRepository {

    void save(Loan loan);

    Optional<Loan> findById(int loanId);

    List<Loan> findAll();

    Optional<Loan> findActiveLoanByBookId(int bookId);
}
