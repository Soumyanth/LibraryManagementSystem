**Library Management System**

A console-based Library Management System built using Java 21, demonstrating clean object-oriented design, layered architecture, design patterns, SOLID principles, repository abstraction, logging, and basic error handling.

📌 Overview

The Library Management System allows a library to manage:

    Books
    Patrons
    Book searching
    Book checkout and return
    Reservations
    Borrowing history
    Book inventory
    Patron notifications

The application is implemented as an in-memory system using Java collections. The repository abstraction allows the in-memory implementation to be replaced by a database implementation in the future.

**✨ Features**
    Book Management
    Add books
    Update books
    Remove books
    Prevent duplicate Book IDs
    Track book availability
    Validate book input
    Patron Management
    Add patrons
    Update patrons
    Find patrons by ID
    Maintain borrowing history
    Book Search

**Supports multiple search strategies:**

    Search by title
    Search by author
    Lending
    Checkout available books
    Return borrowed books
    Track loan status
    Track checkout date
    Track return date
    Prevent checkout of unavailable books
    Reservation
    Allow patrons to reserve borrowed books
    Maintain waiting patrons
    Notify patrons when reserved books become available

Logging
    SLF4J is used for application logging.

Logging is implemented for important events such as:
    Application startup
    Book creation
    Patron creation
    Book checkout
    Book return
    Reservations
    Validation failures
    Invalid operations
    Application-level errors

**🏗️ Architecture**

The application follows a layered architecture:

                    ┌──────────────┐
                    │     Main     │
                    └──────┬───────┘
                           │
                           ▼
                  ┌─────────────────┐
                  │  Service Layer  │
                  └────────┬────────┘
                           │
                           ▼
                ┌─────────────────────┐
                │ Repository Interface│
                └──────────┬──────────┘
                           │
                           ▼
                ┌─────────────────────┐
                │ Repository Impl     │
                │ In-Memory Storage   │
                └─────────────────────┘
**Layers
Entity Layer**
Contains the core domain objects:
    Book
    Patron
    Loan
    Reservation

**And enums:**
    BookStatus
    LoanStatus

**Service Layer
Contains business logic:**
    BookService
    PatronService
    LendingService
    ReservationManager
    Repository Layer

Provides data-access abstraction:
    BookRepository
    PatronRepository
    LoanRepository
    ReservationRepository
    Repository Implementation

Provides the current in-memory implementation:
    InMemoryBookRepository
    InMemoryPatronRepository
    InMemoryLoanRepository
    InMemoryReservationRepository

Strategy Layer
Provides different book search algorithms:
    BookSearchStrategy
    TitleSearchStrategy
    AuthorSearchStrategy

Observer Layer
Provides patron notification functionality:

BookObserver
PatronNotificationObserver
    🎯 Design Patterns
    1. Repository Pattern

The Repository Pattern separates data-access logic from business logic.

Example:
    
    BookService
    │
    ▼
    BookRepository
    │
    ▼
    InMemoryBookRepository

BookService depends on the BookRepository interface rather than directly depending on the in-memory implementation.

This allows the implementation to be replaced later:

    InMemoryBookRepository
    ↓
    DatabaseBookRepository

without changing the service layer.

2. Strategy Pattern

The Strategy Pattern is used for book searching.

             BookSearchStrategy
                    ▲
                    │
          ┌─────────┴─────────┐
          │                   │
TitleSearchStrategy   AuthorSearchStrategy

BookService accepts a BookSearchStrategy:

bookService.searchBooks("Java", titleStrategy);

This allows new search strategies to be added without modifying BookService.

For example, future strategies could include:

ISBN search
Publisher search
Category search

3. Observer Pattern

The Observer Pattern is used for reservation notifications.

When a borrowed book is returned:

    Book Returned
    │
    ▼
    ReservationManager
    │
    ▼
    BookObserver
    │
    ▼
    PatronNotificationObserver
    │
    ▼
    Notify Patron

This allows patrons waiting for a book to be notified when it becomes available.

🧱 SOLID Principles
Single Responsibility Principle

Each class has a focused responsibility.

Examples:

BookService
→ Book business operations

LendingService
→ Checkout and return operations

ReservationManager
→ Reservation and notification management

InMemoryBookRepository
→ Book data storage
Open/Closed Principle

The Strategy Pattern allows new search strategies to be added without modifying existing search logic.

For example:
    BookSearchStrategy
    │
    ├── TitleSearchStrategy
    ├── AuthorSearchStrategy
    └── FutureSearchStrategy

Liskov Substitution Principle
Repository implementations can be substituted for their interfaces.
For example:

BookRepository repository = new InMemoryBookRepository();

A future implementation can replace it:

BookRepository repository = new DatabaseBookRepository();

without requiring changes to the service contract.

Interface Segregation Principle

The application uses focused interfaces such as:

BookRepository
PatronRepository
LoanRepository
ReservationRepository

rather than creating one large repository interface containing unrelated operations.

Dependency Inversion Principle

Services depend on abstractions rather than concrete implementations.

For example:
private final BookRepository bookRepository;

instead of:
private final InMemoryBookRepository bookRepository;

This reduces coupling and makes the system easier to test and extend.

🔄 Main Business Flow
Checkout
Patron
│
▼
LendingService
│
├── Find Book
├── Check Availability
├── Find Patron
├── Create Loan
├── Mark Book BORROWED
├── Add Loan to Patron History
└── Save Loan
Return
Book
│
▼
LendingService
│
├── Find Active Loan
├── Mark Loan RETURNED
├── Mark Book AVAILABLE
├── Save Loan
└── Notify ReservationManager
│
▼
Notify Waiting Patrons
📊 Domain Model
Book
├── bookId
├── title
├── author
├── isbn
├── publicationYear
└── bookStatus


Patron
├── patronId
├── name
├── email
├── phone
└── borrowingHistory


Loan
├── loanId
├── book
├── patron
├── checkoutDate
├── returnDate
└── loanStatus


Reservation
├── reservationId
├── book
├── patron
└── reservationDate


**📁 Project Structure**
        
        LibraryManagementSystem
        │
        ├── src
        │   └── main
        │       └── java
        │           └── com.library
        │               │
        │               ├── Main.java
        │               │
        │               ├── entities
        │               │   ├── Book.java
        │               │   ├── Patron.java
        │               │   ├── Loan.java
        │               │   ├── Reservation.java
        │               │   ├── BookStatus.java
        │               │   └── LoanStatus.java
        │               │
        │               ├── repository
        │               │   ├── BookRepository.java
        │               │   ├── PatronRepository.java
        │               │   ├── LoanRepository.java
        │               │   └── ReservationRepository.java
        │               │
        │               ├── repository
        │               │   └── impl
        │               │       ├── InMemoryBookRepository.java
        │               │       ├── InMemoryPatronRepository.java
        │               │       ├── InMemoryLoanRepository.java
        │               │       └── InMemoryReservationRepository.java
        │               │
        │               ├── service
        │               │   ├── BookService.java
        │               │   ├── PatronService.java
        │               │   ├── LendingService.java
        │               │   └── ReservationManager.java
        │               │
        │               ├── strategy
        │               │   ├── BookSearchStrategy.java
        │               │   ├── TitleSearchStrategy.java
        │               │   └── AuthorSearchStrategy.java
        │               │
        │               └── observer
        │                   ├── BookObserver.java
        │                   └── PatronNotificationObserver.java
        │
        ├── docs
        │   └── class-diagram.puml
        │
        ├── pom.xml
        └── README.md

The application uses SLF4J with slf4j-simple.

Example:

INFO  BookService -
Book added successfully. Book ID: 101, Title: Effective Java

INFO  LendingService -
Book checked out successfully. Book ID: 101, Patron ID: 501, Loan ID: 1

INFO  ReservationManager -
Book reserved successfully. Book ID: 101, Patron ID: 502, Reservation ID: 1

INFO  LendingService -
Book returned successfully. Book ID: 101, Loan ID: 1

Warnings are logged for invalid business operations:

WARN BookService -
Cannot add book. Book ID already exists: 101

Errors are logged at the application boundary:

ERROR Main -
Unexpected error occurred in Library Management System
🧪 Edge Cases

The application handles important invalid scenarios including:

These validations help maintain domain consistency.

▶️ How to Run
    Prerequisites
    Java 21
    Maven
    IntelliJ IDEA or another Java IDE

Check Java:
    java -version

Check Maven:
    
    mvn -version
    Run with Maven

From the project root:
mvn clean compile

Then run:

mvn exec:java

Alternatively, run Main.java directly from IntelliJ IDEA.

📦 Dependencies

The project uses:

Java 21
Maven
SLF4J API
SLF4J Simple

Logging dependency example:

<dependency>
    <groupId>org.slf4j</groupId>
    <artifactId>slf4j-api</artifactId>
    <version>2.0.17</version>
</dependency>

<dependency>
    <groupId>org.slf4j</groupId>
    <artifactId>slf4j-simple</artifactId>
    <version>2.0.17</version>
</dependency>
🖼️ Class Diagram

The class diagram is maintained using PlantUML.

@docs/class-diagram.puml

💻 Sample Output
Library Management System started

Book added successfully.
Book ID: 101, Title: Effective Java

Book added successfully.
Book ID: 102, Title: Clean Code

===== SEARCH BY TITLE =====

101 - Effective Java
103 - Head First Java

===== SEARCH BY AUTHOR =====

101 - Effective Java - Joshua Bloch

===== CHECKOUT BOOK =====

Book: Effective Java
Patron: Soumyanth
Loan Status: ACTIVE
Book Status: BORROWED

===== RESERVATION =====

Rahul reserved Effective Java

===== RETURN BOOK =====

Notification to Rahul:
Book 'Effective Java' is now available.

Book Status: AVAILABLE
Loan Status: RETURNED

===== BORROWING HISTORY =====

Book: Effective Java
Status: RETURNED

===== LIBRARY INVENTORY =====

101 | Effective Java | AVAILABLE
102 | Clean Code | AVAILABLE
103 | Head First Java | AVAILABLE
🚀 Future Improvements

The current implementation uses in-memory collections.

Possible future enhancements:

Database persistence using MySQL/PostgreSQL
Spring Boot REST API
Authentication and authorization
Pagination
Advanced book search
Due dates and overdue tracking
Fine calculation
Email/SMS notifications
Unit testing with JUnit and Mockito
Dockerization
CI/CD pipeline
REST API documentation using Swagger/OpenAPI
🎓 Learning Objectives

This project demonstrates practical application of:

Object-Oriented Programming
Encapsulation
Abstraction
Interfaces
Composition
Layered Architecture
SOLID Principles
Repository Pattern
Strategy Pattern
Observer Pattern
Exception Handling
Logging
Dependency Injection through constructors
Clean Code principles
👨‍💻 Author
