package model;

import java.time.LocalDate;
import java.util.Objects;

public class Loan {
    private final String id;
    private final String bookId;
    private final String memberId;
    private final LocalDate loanDate;
    private LocalDate returnDate;

    public Loan(String id, String bookId, String memberId, LocalDate loanDate) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Loan ID cannot be empty");
        if (bookId == null || bookId.isBlank()) throw new IllegalArgumentException("Book ID cannot be empty");
        if (memberId == null || memberId.isBlank()) throw new IllegalArgumentException("Member ID cannot be empty");

        this.id = id;
        this.bookId = bookId;
        this.memberId = memberId;
        this.loanDate = (loanDate != null) ? loanDate : LocalDate.now();
    }

    public String getId() { return id; }
    public String getBookId() { return bookId; }
    public String getMemberId() { return memberId; }
    public LocalDate getLoanDate() { return loanDate; }
    public LocalDate getReturnDate() { return returnDate; }

    public boolean isReturned() {
        return returnDate != null;
    }

    public void completeLoan(LocalDate returnDate) {
        if (returnDate.isBefore(loanDate)) {
            throw new IllegalArgumentException("Return date cannot be before loan date.");
        }
        this.returnDate = returnDate;
    }

    public void completeLoan() {
        this.returnDate = LocalDate.now();
    }

    @Override
    public String toString() {
        String status = isReturned() ? "Returned on " + returnDate : "Active (Borrowed)";
        return String.format("[Loan] ID: %-5s | Book: %-5s | Member: %-5s | Date: %s | Status: %s",
            id, bookId, memberId, loanDate, status);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Loan)) return false;
        Loan loan = (Loan) o;
        return Objects.equals(id, loan.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}