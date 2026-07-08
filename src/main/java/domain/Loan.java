package domain;

import java.util.UUID;

public class Loan {
    private UUID id;
    private Double price;
    private Book book;
    private User user;

    public Loan(Double price, Book book, User user){
        this.id = UUID.randomUUID();
        this.price = price;
        this.book = book;
        this.user = user;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID newId) {
        this.id = newId;
    }  

    
}