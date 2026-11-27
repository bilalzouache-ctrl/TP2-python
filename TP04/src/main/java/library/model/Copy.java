package library.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Copy {
    private final String inventoryNumber;
    private final Book book;
    private CopyStatus status = CopyStatus.AVAILABLE;
    private final List<Loan> loans = new ArrayList<>();

    public Copy(String inventoryNumber, Book book) {
        if (inventoryNumber == null || inventoryNumber.isBlank() || book == null) {
            throw new IllegalArgumentException("Inventory number and book are required");
        }
        this.inventoryNumber = inventoryNumber;
        this.book = book;
        book.addCopy(this);
    }

    public String getInventoryNumber() {
        return inventoryNumber;
    }

    public Book getBook() {
        return book;
    }

    public CopyStatus getStatus() {
        return status;
    }

    public List<Loan> getLoans() {
        return Collections.unmodifiableList(loans);
    }

    public boolean isAvailable() {
        return status == CopyStatus.AVAILABLE;
    }

    public Loan getCurrentLoan() {
        return loans.stream().filter(loan -> !loan.isClosed()).findFirst().orElse(null);
    }

    void addLoan(Loan loan) {
        if (loan != null && !loans.contains(loan)) {
            loans.add(loan);
        }
    }

    void setStatus(CopyStatus status) {
        this.status = status;
    }

    public void markLost() {
        if (!isAvailable()) {
            throw new IllegalStateException("Only an available copy can be marked lost");
        }
        status = CopyStatus.LOST;
    }
}
