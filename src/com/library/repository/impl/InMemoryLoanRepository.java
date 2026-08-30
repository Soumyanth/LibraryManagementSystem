package com.library.repository.impl;

import com.library.entities.Loan;
import com.library.entities.LoanStatus;
import com.library.repository.LoanRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryLoanRepository implements LoanRepository {
    private final Map<Integer, Loan> loans = new HashMap<>();

    @Override
    public void save(Loan loan) {
        if (loan == null) {
            throw new IllegalArgumentException("Loan cannot be null");
        }
        loans.put(loan.getLoanId(), loan);
    }

    @Override
    public Optional<Loan> findById(int loanId) {
        return Optional.ofNullable(loans.get(loanId));
    }

    @Override
    public List<Loan> findAll() {
        return new ArrayList<>(loans.values());
    }

    @Override
    public Optional<Loan> findActiveLoanByBookId(int bookId) {
        return loans.values()
                .stream()
                .filter(loan -> loan.getBook().getBookId() == bookId)
                .filter(loan -> loan.getLoanStatus() == LoanStatus.ACTIVE)
                .findFirst();
    }
}