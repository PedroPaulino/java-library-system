package service;

import java.util.List;
import java.util.UUID;

import domain.Book;

public interface BookService {

    public Book registerBook(Book book);

    public Book getBookById(UUID id);

    public List<Book> getAllBooks();
    
}
