package service;

import java.util.List;
import java.util.UUID;

import domain.Book;
import repository.BookRepository;

public class BookServiceImpl implements BookService {
    private BookRepository bookRepository; 

    public BookServiceImpl(BookRepository bookRepository){
        this.bookRepository = bookRepository;
    }

    @Override
    public Book registerBook(Book book) {
        if ( book.getAuthor() == null ) { throw new NullPointerException("Author cannot be null");}

        if ( book.getTitle() == null ) { throw new NullPointerException("Title cannot be null");}

        if( book.getTitle().isBlank() ){
            throw new IllegalStateException("Author cannot be empty");
        }

        if( book.getTitle().isEmpty()){
            throw new IllegalStateException("Title cannot be empty");
        }

        if (bookRepository.getBookById(book.getId()) == null){
            return bookRepository.createBook(book);
        }else{
            throw new IllegalStateException("Book already registered.");
        }
    }

    @Override
    public Book getBookById(UUID id) {
        Book bookSearched = bookRepository.getBookById(id);
        
        if( bookSearched == null){
            throw new IllegalStateException("Book does not exist.");
        }

        return bookSearched;
    }

    @Override
    public List<Book> getAllBooks() {
        
        List<Book> books = bookRepository.getAllBooks(); 

        if(books.isEmpty()){
            throw new IllegalStateException("List of Books is empty.");
        }

        return books;
    }

}
