package library.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Member {
    private final String memberNumber;
    private final String name;
    private final String email;
    private final List<Loan> loans = new ArrayList<>();
    private final List<Reservation> reservations = new ArrayList<>();

    protected Member(String memberNumber, String name, String email) {
        if (memberNumber == null || memberNumber.isBlank()
                || name == null || name.isBlank()
                || email == null || email.isBlank()) {
            throw new IllegalArgumentException("Member number, name and email are required");
        }
        this.memberNumber = memberNumber;
        this.name = name;
        this.email = email;
    }

    public abstract int maxLoans();

    public String getMemberNumber() { return memberNumber; }
    public String getName() { return name; }
    public String getEmail() { return email; }

    public List<Loan> getLoans() {
        return Collections.unmodifiableList(loans);
    }

    public List<Reservation> getReservations() {
        return Collections.unmodifiableList(reservations);
    }

    public boolean canBorrow() {
        long activeLoans = loans.stream().filter(loan -> !loan.isClosed()).count();
        return activeLoans < maxLoans();
    }

    public Loan borrow(Copy copy, LocalDate startDate) {
        if (copy == null || startDate == null) {
            throw new IllegalArgumentException("Copy and start date are required");
        }
        if (!canBorrow()) {
            throw new IllegalStateException("Member has reached the maximum number of loans");
        }
        if (!copy.isAvailable()) {
            throw new IllegalStateException("Copy is not available");
        }
        return new Loan(this, copy, startDate);
    }

    void addLoan(Loan loan) {
        if (loan != null && !loans.contains(loan)) {
            loans.add(loan);
        }
    }

    public Reservation reserve(Book book, LocalDate date) {
        if (book == null || date == null) {
            throw new IllegalArgumentException("Book and date are required");
        }
        return new Reservation(this, book, date);
    }

    void addReservation(Reservation reservation) {
        if (reservation != null && !reservations.contains(reservation)) {
            reservations.add(reservation);
        }
    }
}
