import java.util.List;

import domain.Book;
import domain.Loan;
import domain.User;
import repository.LoanRepository;
import service.LoanServiceImpl;

public class Application {

    public static void main(String ... args){

        Book softwareEngineeringBook = new Book("Software Engineering 10th ed.", "Ian Sommerville");
        User user = new User("Good Student");
        Double loanPrice = 199.0;
        LoanRepository loanRepository = new LoanRepository();
        LoanServiceImpl loanServiceImpl = new LoanServiceImpl(loanRepository);
        String line = String.valueOf('-').repeat(160);
        Loan processedLoan = loanServiceImpl.loanBook(loanPrice, softwareEngineeringBook, user);

        System.out.println(line);
        System.out.printf("| %-36s | %-50s | %20s | %15s | %25s | %n", "Command", "Book Title", "Book Author", "Loan Pricing", "Loaned By");
        System.out.printf("| %-36s | %-50s | %20s | %15s | %25s | %n", "loanBook", softwareEngineeringBook.getTitle(), softwareEngineeringBook.getAuthor(), loanPrice, user.getName());
        System.out.println(line);
        System.out.println("| Processed Loan ID: " + processedLoan.getId());
        System.out.println(line);

        List<Loan> allLoans = loanServiceImpl.getAllLoans();
        System.out.printf("| %-36s | %-50s | %20s | %10s | %20s |%n", "Loan ID", "Book Title", "Book Author", "Loan Pricing", "Loaned By");
        allLoans.forEach(
            loan -> {
                System.out.printf(
                    "| %-36s | %-50s | %20s | %-8.2f | %24s |%n",
                    loan.getId(),
                    loan.getBook().getTitle(),
                    loan.getBook().getAuthor(),
                    loan.getPrice(),
                    loan.getUser().getName());
            });
        System.out.println(line);



    }
}
