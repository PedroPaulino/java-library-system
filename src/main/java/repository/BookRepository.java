package repository;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import domain.Book;

public class BookRepository {
    public List<Book> books = new ArrayList<>();

    public Book createBook(Book book){
        books.add(book);
        return book;
    }

    public Book getBookById(UUID id){
       return books.stream()
                    .filter(book -> book.getId().equals(id))
                    .findFirst()
                    .orElse(null);
    }

    public List<Book> getAllBooks(){
        return books;
    }
    

}
