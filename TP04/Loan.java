package library.model;

import java.time.LocalDate;

public class Loan {
    private final LocalDate loanDate;
    private final LocalDate dueDate;
    private LocalDate returnDate;
    private final Member member;
    private final Copy copy;

    Loan(Member member, Copy copy, LocalDate loanDate) {
        this.member = member;
        this.copy = copy;
        this.loanDate = loanDate;
        this.dueDate = loanDate.plusDays(14);
        member.addLoan(this);
        copy.addLoan(this);
        copy.setStatus(CopyStatus.BORROWED);
    }

    public LocalDate getLoanDate() { return loanDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public Member getMember() { return member; }
    public Copy getCopy() { return copy; }

    public boolean isClosed() {
        return returnDate != null;
    }

    public boolean isLate(LocalDate today) {
        if (today == null) {
            throw new IllegalArgumentException("Date is required");
        }
        return !isClosed() && today.isAfter(dueDate);
    }

    public void close(LocalDate date) {
        if (date == null || date.isBefore(loanDate)) {
            throw new IllegalArgumentException("Return date must not be before loan date");
        }
        if (isClosed()) {
            throw new IllegalStateException("Loan is already closed");
        }
        returnDate = date;
        copy.setStatus(CopyStatus.AVAILABLE);
    }
}
