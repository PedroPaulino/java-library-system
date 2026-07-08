package service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import domain.Book;
import domain.Loan;
import domain.User;
import repository.LoanRepository;

public class LoanServiceImplTest {
   private LoanRepository repository;
   private LoanServiceImpl service;
   
   @BeforeEach
   void setup(){
        repository = new LoanRepository();
        service = new LoanServiceImpl(repository);
   }

   @Test
   void shouldLoanBook(){
        // Arrange
        Book cleanCodeBook = new Book("Clean Code", "Robert C. Martin");
        User testUser = new User("Test");
        Double priceDouble = 100.00;

        // Act
        Loan response = service.loanBook(priceDouble, cleanCodeBook, testUser);

        // Assert
        assertNotNull(response);
        assertEquals("Clean Code", response.getBook().getTitle());
        assertEquals("Robert C. Martin", response.getBook().getAuthor());
        assertEquals(100.00, response.getPrice());
        assertEquals("Test", response.getUser().getName());

   }

   @Test
   void shouldThrowExceptionWhenBookIsAlreadyLoaned(){
        // Arrange
        Book cleanCodeBook = new Book("Clean Code", "Robert C. Martin");
        User testUser = new User("Test");
        Double priceDouble = 100.00;
        Loan alreadyRegisteredLoan = service.loanBook(priceDouble, cleanCodeBook, testUser);

        Book sameIdBook = new Book("Same Book","Same Author");
        sameIdBook.setId(alreadyRegisteredLoan.getBook().getId());

        // Act
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> service.loanBook(priceDouble, sameIdBook, testUser));

        // Assert
        assertEquals("Book already loaned", exception.getMessage());
   }

   @Test
   void shouldThrowExceptionWhenLoanPriceIsNull(){
        // Arrange
        Book cleanCodeBook = new Book("Clean Code", "Robert C. Martin");
        User testUser = new User("Test");
        Double priceDouble = null;

        // Act
        NullPointerException exception = assertThrows(NullPointerException.class, () -> service.loanBook(priceDouble, cleanCodeBook, testUser));

        // Assert
        assertEquals("The loan price cannot be null", exception.getMessage());
   }

   @Test
   void shouldThrowExceptionWhenLoanPriceIsEmpty(){
        // Arrange
        Book cleanCodeBook = new Book("Clean Code", "Robert C. Martin");
        User testUser = new User("Test");
        Double priceDouble = 0.0 / 0.0;

        // Act
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> service.loanBook(priceDouble, cleanCodeBook, testUser));

        // Assert
        assertEquals("The loan price cannot be undefined.", exception.getMessage());
   }

   @Test
   void shouldReturnLoanById(){
        // Arrange
        Book cleanCodeBook = new Book("Clean Code", "Robert C. Martin");
        User testUser = new User("Test");
        Double priceDouble = 100.00;
        Loan alreadyRegisteredLoan = service.loanBook(priceDouble, cleanCodeBook, testUser);

        // Act
        Loan response = service.getLoanById(alreadyRegisteredLoan.getId());

        // Assert
        assertNotNull(response);
        assertEquals("Clean Code", response.getBook().getTitle());
        assertEquals("Robert C. Martin", response.getBook().getAuthor());
        assertEquals(100.00, response.getPrice());
        assertEquals("Test", response.getUser().getName());
   }

   @Test
   void shouldThrowExceptionWhenLoanDoesNotExist(){
        // Arrange
        UUID randomUUID = UUID.randomUUID();

        // Arrange + Act
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> service.getLoanById(randomUUID));

        // Assert    
        assertEquals("Loan does not exist.", exception.getMessage());

   }

   @Test
   void shouldReturnListOfLoan(){
        // Arrange
        Book bookOne = new Book("Book 1", "Author 1");
        Book bookTwo = new Book("Book 2", "Author 2");
        Book bookThree = new Book("Book 3", "Author 3");

        User userOne = new User("Test User 1");
        User userTwo = new User("Test User 2");
        User userThree = new User("Test User 3");

        Double priceOne = 100.00;
        Double priceTwo = 200.00;
        Double priceThree = 300.00;
        
        Loan loanOne = service.loanBook(priceOne, bookOne, userOne);
        Loan loanTwo = service.loanBook(priceTwo, bookTwo, userTwo);
        Loan loanThree = service.loanBook(priceThree, bookThree, userThree);
        // Act
        List<Loan> response = service.getAllLoans();

        // Assert
        assertInstanceOf(ArrayList.class, response);
        assertTrue(response.contains(loanOne));
        assertTrue(response.contains(loanTwo));
        assertTrue(response.contains(loanThree));
        assertEquals("Book 1", response.get(0).getBook().getTitle());
        assertEquals("Book 2", response.get(1).getBook().getTitle());
        assertEquals("Book 3", response.get(2).getBook().getTitle());
        assertEquals(3, response.size());

   }

   @Test
   void shouldThrowExceptionWhenThereAreNoLoansInRepository(){

        // Act
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> service.getAllLoans());

        // Assert
        assertEquals("List of Loans is empty.", exception.getMessage());

   }


}
