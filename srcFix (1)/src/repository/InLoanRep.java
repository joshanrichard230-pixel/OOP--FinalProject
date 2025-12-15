package repository;

import model.Loan;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InLoanRep implements LoanRep {
    private final List<Loan> loans = new ArrayList<>();

    @Override
    public void save(Loan loan) {
        if (loan == null) {
            System.out.println("Error: Cannot save null loan.");
            return;
        }
        loans.add(loan);
        System.out.println("Loan saved: " + loan.getId());
    }

    @Override
    public Optional<Loan> findById(String id) {
        return loans.stream()
                .filter(l -> l.getId().equalsIgnoreCase(id))
                .findFirst();
    }

    @Override
    public List<Loan> findAll() {
        return new ArrayList<>(loans);
    }

    @Override
    public void update(Loan loanData) {
        findById(loanData.getId()).ifPresent(l -> {
            if (loanData.getReturnDate() != null) {
                l.completeLoan(loanData.getReturnDate());
                System.out.println("Loan updated: " + l.getId());
            }
        });
    }

    @Override
    public void delete(String id) {
        Optional<Loan> loan = findById(id);
        if (loan.isPresent()) {
            loans.remove(loan.get());
            System.out.println("Loan deleted: " + id);
        } else {
            System.out.println("Warning: Loan ID " + id + " not found.");
        }
    }
}
