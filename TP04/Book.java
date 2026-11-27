package library.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Book {
    private final String isbn;
    private final String title;
    private final int year;
    private final List<Author> authors = new ArrayList<>();
    private final List<Copy> copies = new ArrayList<>();
    private final List<Reservation> reservations = new ArrayList<>();

    public Book(String isbn, String title, int year, Author firstAuthor, Author... otherAuthors) {
        if (isbn == null || isbn.isBlank() || title == null || title.isBlank()) {
            throw new IllegalArgumentException("ISBN and title are required");
        }
        if (firstAuthor == null) {
            throw new IllegalArgumentException("A book must have at least one author");
        }
        this.isbn = isbn;
        this.title = title;
        this.year = year;
        addAuthor(firstAuthor);
        if (otherAuthors != null) {
            for (Author author : otherAuthors) {
                addAuthor(author);
            }
        }
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public List<Author> getAuthors() {
        return Collections.unmodifiableList(authors);
    }

    public List<Copy> getCopies() {
        return Collections.unmodifiableList(copies);
    }

    public List<Reservation> getReservations() {
        return Collections.unmodifiableList(reservations);
    }

    public void addAuthor(Author author) {
        if (author == null) {
            throw new IllegalArgumentException("Author cannot be null");
        }
        if (!authors.contains(author)) {
            authors.add(author);
            author.addBook(this);
        }
    }

    void addCopy(Copy copy) {
        if (copy != null && !copies.contains(copy)) {
            copies.add(copy);
        }
    }

    void addReservation(Reservation reservation) {
        if (reservation != null && !reservations.contains(reservation)) {
            reservations.add(reservation);
            reservations.sort(Comparator.comparing(Reservation::getDate));
        }
    }

    public Reservation firstReservation() {
        return reservations.isEmpty() ? null : reservations.get(0);
    }

    public int availableCopies() {
        return (int) copies.stream().filter(Copy::isAvailable).count();
    }
}
