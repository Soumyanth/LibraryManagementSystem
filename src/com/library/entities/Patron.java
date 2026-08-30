package com.library.entities;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Patron {
    private final int patronId;
    private String name;
    private String email;
    private String phone;
    private final List<Loan> borrowingHistory = new ArrayList<>();

    public Patron(int patronId, String name, String email, String phone) {
        this.patronId = patronId;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public int getPatronId() {
        return patronId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public List<Loan> getBorrowingHistory() {
        return Collections.unmodifiableList(borrowingHistory);
    }

    public void addLoan(Loan loan) {
        if (loan == null) {
            throw new IllegalArgumentException("Loan cannot be null");
        }
        borrowingHistory.add(loan);
    }
}