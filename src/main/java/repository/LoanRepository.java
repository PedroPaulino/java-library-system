package repository;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import domain.Loan;

public class LoanRepository {
    private List<Loan> loans = new ArrayList<>();

    public boolean isBookLoaned(UUID bookId){
        return loans.stream()
                        .filter(loan -> loan.getBook().getId().equals(bookId))
                        .findFirst()
                        .isPresent();
    }

    public Loan getLoanById(UUID id){
        return loans.stream()
                        .filter(loan -> loan.getId().equals(id))
                        .findFirst()
                        .orElse(null);
    }

    public Loan createLoan(Loan loan){

        loans.add(loan);
        return loan;
                            
    }

    public List<Loan> getAllLoans(){
        return loans;
    }

}
