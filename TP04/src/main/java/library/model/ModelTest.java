package library.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ModelTest {
    private static final LocalDate DAY = LocalDate.of(2026, 10, 1);
    private Author author;
    private Book book;
    private Copy copy;
    private Member student;

    @BeforeEach
    void setUp() {
        author = new Author("First author");
        book = new Book("978-0-00-000001-1", "Software Engineering", 2016, author);
        copy = new Copy("C-001", book);
        student = new StudentMember("M-01", "Student 1", "s1@example.org", "L3");
    }

    @Test
    void bookAndAuthorKnowEachOther() {
        assertTrue(book.getAuthors().contains(author));
        assertTrue(author.getBooks().contains(book));
    }

    @Test
    void newCopyIsAvailableAndRegisteredInBook() {
        assertTrue(copy.isAvailable());
        assertTrue(book.getCopies().contains(copy));
        assertEquals(1, book.availableCopies());
    }

    @Test
    void borrowingLinksLoanAndChangesCopyStatus() {
        Loan loan = student.borrow(copy, DAY);
        assertTrue(student.getLoans().contains(loan));
        assertTrue(copy.getLoans().contains(loan));
        assertEquals(loan, copy.getCurrentLoan());
        assertEquals(CopyStatus.BORROWED, copy.getStatus());
        assertEquals(DAY.plusDays(14), loan.getDueDate());
    }

    @Test
    void studentCannotBorrowSixthCopyButTeacherCanBorrowTen() {
        for (int i = 0; i < 5; i++) {
            Book b = new Book("ISBN-S-" + i, "Student book " + i, 2020, author);
            student.borrow(new Copy("S-" + i, b), DAY);
        }
        Book sixthBook = new Book("ISBN-S-6", "Sixth book", 2020, author);
        assertThrows(IllegalStateException.class,
                () -> student.borrow(new Copy("S-6", sixthBook), DAY));

        TeacherMember teacher = new TeacherMember("T-01", "Teacher", "t@example.org", "CS");
        for (int i = 0; i < 10; i++) {
            Book b = new Book("ISBN-T-" + i, "Teacher book " + i, 2020, author);
            teacher.borrow(new Copy("T-" + i, b), DAY);
        }
        assertEquals(10, teacher.getLoans().size());
        Book eleventhBook = new Book("ISBN-T-11", "Eleventh", 2020, author);
        assertThrows(IllegalStateException.class,
                () -> teacher.borrow(new Copy("T-11", eleventhBook), DAY));
    }

    @Test
    void copyCannotBeBorrowedTwiceAtSameTime() {
        student.borrow(copy, DAY);
        TeacherMember teacher = new TeacherMember("T-01", "Teacher", "t@example.org", "CS");
        assertThrows(IllegalStateException.class, () -> teacher.borrow(copy, DAY));
    }

    @Test
    void closingLoanMakesCopyAvailableAndKeepsHistory() {
        Loan loan = student.borrow(copy, DAY);
        loan.close(DAY.plusDays(3));
        assertTrue(copy.isAvailable());
        assertTrue(loan.isClosed());
        assertTrue(copy.getLoans().contains(loan));
        assertNull(copy.getCurrentLoan());
    }

    @Test
    void loanBecomesLateTheDayAfterDueDate() {
        Loan loan = student.borrow(copy, DAY);
        assertFalse(loan.isLate(DAY.plusDays(14)));
        assertTrue(loan.isLate(DAY.plusDays(15)));
    }

    @Test
    void collectionGettersAreUnmodifiable() {
        assertThrows(UnsupportedOperationException.class,
                () -> book.getAuthors().add(new Author("Other")));
        assertThrows(UnsupportedOperationException.class,
                () -> student.getLoans().clear());
        assertThrows(UnsupportedOperationException.class,
                () -> author.getBooks().clear());
    }

    @Test
    void reservationsAreKeptInDateOrderAndFirstIsOldest() {
        TeacherMember teacher = new TeacherMember("T-01", "Teacher", "t@example.org", "CS");
        Reservation later = teacher.reserve(book, DAY.plusDays(2));
        Reservation earlier = student.reserve(book, DAY.plusDays(1));
        assertEquals(earlier, book.firstReservation());
        assertTrue(book.getReservations().containsAll(List.of(earlier, later)));
    }

    @Test
    void onlyAvailableCopyCanBeMarkedLost() {
        copy.markLost();
        assertEquals(CopyStatus.LOST, copy.getStatus());
        Book anotherBook = new Book("ISBN-2", "Another", 2020, author);
        Copy anotherCopy = new Copy("C-002", anotherBook);
        student.borrow(anotherCopy, DAY);
        assertThrows(IllegalStateException.class, anotherCopy::markLost);
    }

    @Test
    void objectDiagramScenarioWithTwoAuthorsTwoCopiesStudentAndTeacher() {
        Author secondAuthor = new Author("Second author");
        Book twoAuthorBook = new Book("978-0-00-000002-8", "Object-Oriented Design",
                2022, author, secondAuthor);
        Copy c1 = new Copy("C-101", twoAuthorBook);
        Copy c2 = new Copy("C-102", twoAuthorBook);
        StudentMember s = new StudentMember("M-02", "Student 2", "s2@example.org", "L3");
        TeacherMember t = new TeacherMember("T-02", "Teacher 2", "t2@example.org", "CS");

        Loan l1 = s.borrow(c1, DAY);
        Loan l2 = s.borrow(c2, DAY);
        Reservation r = t.reserve(twoAuthorBook, DAY.plusDays(1));

        assertEquals(2, twoAuthorBook.getAuthors().size());
        assertEquals(2, twoAuthorBook.getCopies().size());
        assertTrue(author.getBooks().contains(twoAuthorBook));
        assertTrue(secondAuthor.getBooks().contains(twoAuthorBook));
        assertTrue(s.getLoans().containsAll(List.of(l1, l2)));
        assertEquals(s, l1.getMember());
        assertEquals(c1, l1.getCopy());
        assertEquals(s, l2.getMember());
        assertEquals(c2, l2.getCopy());
        assertEquals(r, twoAuthorBook.firstReservation());
        assertEquals(t, r.getMember());
    }
}
