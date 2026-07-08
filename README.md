# Library System 

A simple Java project for study purpose, focusing on object-oriented programming.

## Description

This project simulates a basic library management system.

I developed incrementally based on the `requirements.md` file that I created containing the initial funcional requirements and Java concepts.

The project started as a plain Java Application and during the development process I introduced:
- Layered architecture
- Interfaces and implementations
- Repository pattern
- Business rules in the service layer
- Maven
- Unit testing with JUnit 5 

## Features

- Register books
- Search books by ID
- List all registered books
- Check book disponibility
- Register users
- Search a user by ID
- List all users
- Create book loans
- Return a loan by ID
- Return all loans
- Unit tests for the service layer

## Getting Started

1. Clone or download the repository.
2. Navigate to the project folder.
3. Run to compile: `mvn clean compile`
4. Run the unit tests: `mvn test`
5. Run to execute the application: `mvn exec:java`

## Dependencies

- Java 22+
- Apache Maven 3.9+
- JUnit 5

## Project Structure

```text
src
├── main
│   └── java
│       ├── domain
│       ├── repository
│       ├── service
│       └── Application.java
│
└── test
    └── java
        └── service
```

## Authors

- Pedro Soares Paulino

## Version History

**v1.0**
- Initial release
- Core business features
- Unit tests