## Use Cases
Book:
- Register a book.
- Return a book by id.
- Return all books.

User:
- Register a user.
- Return an user by id.
- Return all users.

Loan:
- Loan a book.
- Return a loan by ID.
- Return all loans.
- Check book disponibility.

## Domain (It's a thing)
Represents the business, they are business concepts.

<strong>"What the system talks about?"</strong>

The classes here represents the real world, they don't know about db, api, http. Just business.

In this case
    - Book
    - User
    - Loan

To discover about the domains, you mark the nouns that appears. e.g: Book, User, Loan, Author, Category.

## Service (It's an action)
Answer these questions:

<strong>"What the system does?"</strong>
<strong>"What are the business rules?"</strong>

Example, Loan a book, who decides if a book can be loaned ?.
  Its not the Controller, not the DB, it's the Business Rule.

To discover about a service you look at the action in a verb.

## Repository (It's persistency)

Answer to: 

<strong>"Where the data will be saved?"</strong>

The repository search, save and update the data, never take decisions on it.

User -> Controller -> LoanService -> BookRepository -> DB

## Interface

Intefaces represents a system behaviour, and you apply them when you have entities with complex behaviour to decouple it. 

Loan entitie have this use case:
    
User -> Ask for a loan -> Verifies the book disponibility -> create the loan -> updates the book disponibility.
    
This involves a Book, a Loan and a User.