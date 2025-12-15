package service;

import repository.LoanRep;
import model.Loan;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class LoanService {
    private final LoanRep loanRep;

    public LoanService(LoanRep loanRep) {
        this.loanRep = loanRep;
    }

    public Loan loanBook(String bookId, String memberId) {
        Loan loan = new Loan(UUID.randomUUID().toString(), bookId, memberId, LocalDate.now());
        loanRep.save(loan);
        return loan;
    }

    public Loan returnBook(String loanId) {
        Optional<Loan> ol = loanRep.findById(loanId);
        if (!ol.isPresent()) throw new IllegalArgumentException("Loan not found.");
        Loan loan = ol.get();
        loan.completeLoan();
        loanRep.update(loan);
        return loan;
    }

    public List<Loan> listLoans() {
        return loanRep.findAll();
    }
}