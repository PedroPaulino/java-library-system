package service;

import java.util.List;
import java.util.UUID;

import domain.Book;
import domain.Loan;
import domain.User;

public interface LoanService {

    public Loan loanBook(Double loanPrice, Book bookToBeLoaned, User userRequest);

    public List<Loan> getAllLoans();

    public Boolean isBookLoaned(UUID bookId);

    public Loan getLoanById(UUID id);


}
