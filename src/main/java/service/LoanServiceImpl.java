package service;

import java.util.List;
import java.util.UUID;

import domain.Book;
import domain.Loan;
import domain.User;
import repository.LoanRepository;

public class LoanServiceImpl implements LoanService {
    private LoanRepository loanRepository;
   
    public LoanServiceImpl(LoanRepository loanRepository){
        this.loanRepository = loanRepository;
    }

    @Override
    public Loan loanBook(Double loanPrice, Book bookToBeLoaned, User userRequest) {
        
        if(isBookLoaned(bookToBeLoaned.getId())){
            throw new IllegalStateException("Book already loaned");
        };

        if (loanPrice == null ) {
            throw new NullPointerException("The loan price cannot be null");
        }

        if(loanPrice.isNaN()){
            throw new IllegalStateException("The loan price cannot be undefined.");
        }

        Loan loan = new Loan(loanPrice, bookToBeLoaned, userRequest);
        return loanRepository.createLoan(loan);
    }

    @Override
    public Loan getLoanById(UUID id) {
        Loan loanSearched = loanRepository.getLoanById(id);

        if (loanSearched == null){
            throw new IllegalStateException("Loan does not exist.");
        }

        return loanSearched;
    }

    @Override
    public List<Loan> getAllLoans(){

        List<Loan> loans = loanRepository.getAllLoans(); 

        if(loans.isEmpty()){
            throw new IllegalStateException("List of Loans is empty.");
        }

        return loans;

    }

    @Override
    public Boolean isBookLoaned(UUID bookId) {
        return loanRepository.isBookLoaned(bookId);
    }

}
