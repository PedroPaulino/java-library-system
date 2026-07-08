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
import repository.BookRepository;

public class BookServiceImplTest {
    private BookRepository repository ;
    private BookService service ;

    @BeforeEach
    void setup(){
        repository = new BookRepository();
        service = new BookServiceImpl(repository);
    }

    @Test
    void shouldRegisterBookSuccessfully(){
        
        // Arrange
        Book cleanCode = new Book("Clean Code", "Robert C. Martin");

        // Act
        Book response = service.registerBook(cleanCode);

        // Assert
        assertNotNull(response);
        assertEquals("Clean Code", response.getTitle());
        assertEquals("Robert C. Martin", response.getAuthor());
    }

    @Test
    void shouldThrowExceptionWhenBookTitleIsNull(){

        // Arrange
        Book noTitleBook = new Book(null, "Ian Sommerville");

        // Act
        NullPointerException exception = 
            assertThrows(NullPointerException.class, () -> service.registerBook(noTitleBook));

        // Assert
        assertEquals("Title cannot be null", exception.getMessage());

    }
    
    @Test
    void shouldThrowExceptionWhenBookAuthorIsNull(){
        // Arrange
        Book noTitleBook = new Book("Software Engineering", null);

        // Act
        NullPointerException exception = assertThrows(NullPointerException.class, () -> service.registerBook(noTitleBook));

        // Assert
        assertEquals("Author cannot be null", exception.getMessage());
    }
    
    @Test
    void shouldThrowExceptionWhenBookIsAlreadyRegistered(){
        // Arrange
        Book newBook = new Book("A Book", "An Author");
        Book alreadyRegisteredBook = service.registerBook(newBook);
        Book sameIdBook = new Book("Same Book","Same Author");
        sameIdBook.setId(alreadyRegisteredBook.getId());

        // Act
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> service.registerBook(sameIdBook));

        // Assert
        assertEquals("Book already registered.", exception.getMessage());

    }

    @Test
    void shouldReturnBookById(){
        // Arrange
        Book newBook = new Book("A Book", "An Author");
        Book alreadyRegisteredBook = service.registerBook(newBook);
        UUID knownUUID = alreadyRegisteredBook.getId();

        // Act
        Book response = service.getBookById(knownUUID);

        // Assert
        assertNotNull(response);
        assertEquals(alreadyRegisteredBook.getId(), response.getId());
        assertEquals(alreadyRegisteredBook.getAuthor(), response.getAuthor());
        assertEquals(alreadyRegisteredBook.getTitle(), response.getTitle());

    }

    @Test
    void shouldThrowExceptionWhenTheBookDoesNotExist(){
        // Arrange
        UUID randomUUID = UUID.randomUUID();
        
        // Act
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> service.getBookById(randomUUID));

        // Assert
        assertEquals("Book does not exist.", exception.getMessage());

    }

    @Test
    void shouldReturnListOfBooks(){
        // Arrange
        Book bookOne = new Book("Book 1", "Author 1");
        Book bookTwo = new Book("Book 2", "Author 2");
        Book bookThree = new Book("Book 3", "Author 3");

        service.registerBook(bookOne);
        service.registerBook(bookTwo);
        service.registerBook(bookThree);

        // Act
        List<Book> books = service.getAllBooks();

        // Assert
        assertInstanceOf(ArrayList.class, books);
        assertTrue(books.contains(bookOne));
        assertTrue(books.contains(bookTwo));
        assertTrue(books.contains(bookThree));
        assertEquals(3, books.size());
    }

    @Test
    void shouldThrowExceptionWhenThereAreNoBooksInRepository(){

        // Act
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> service.getAllBooks());

        // Assert
        assertEquals("List of Books is empty.", exception.getMessage());

    }

}
