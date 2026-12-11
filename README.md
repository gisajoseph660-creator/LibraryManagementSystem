# Library Management System

## Introduction

This Library Management System is a simple console based Java application developed as part of my Advanced Programming module.

The purpose of this project was to manage books and library guests while demonstrating the basic principles of OOP in Java.

## Features

- Add books
- View all books
- Register guests
- View registered guests
- Search for books by title
- Borrow books
- Return books
- Track book availability
- Track who borrowed a book
- Preventate duplicate IDs
- Handle invalid numerical inputs

## Technologies Used

- Java
- IntelliJ IDEA
- Git
- GitHub

## Project Structure 

| Class | Description |
|---|---|
| Main | Runs the application and displays the menu |
| Book | Stores book information |
| Author | Stores author information |
| Guest | Represents a library guest |
| Librarian | Represents a librarian |
| User | Abstract parent class |
| Status | Defines book availability statuses |
| LibraryManager | Manages library operations |
| Borrowable | Interface for borrowing and returning books |

## OOP Principles

### Encapsulation
Private variables, getters and setters are used to protect and access object data.

### Inheritance
The guest and librarian classes inherit from the user class.

### Abstraction 
The abstract User class and Borrowable interface define the methods that other classes implement.

### Polymorphism
The Guest and Librarian classes provide different implementations of the showRole() method.

## How to Run the Application

1. Download or clone this repository.
2. Open the project in IntelliJ IDEA.
3. Make sure a Java JDK is configured.
4. Open Main.java inside the src folder.
5. Run the main method.
6. Follow the instructions displayed in the console.

## Application Menu

    LIBRARY MANAGEMENT SYSTEM

    1. Add Book
    2. View Books
    3. Register Guest
    4. View Guests
    5. Search Book
    6. Borrow Book
    7. Return Book
    8. Exit

## Testing

The application was manually tested to check book
registration, guest registration, searching, borrowing,
returning, duplicate IDs and invalid numerical inputs.

## Limitations

- Data is not saved when the application closes.
- The application does not use a database.
- There is no graphical user interface.
- There is no user authentication system.
- Input validation is limited.

## Future Improvements

- Add permanent data storage.
- Develop a graphical user interface.
- Introduce user authentication.
- Add borrowing limits and return deadlines.
- Improve input validation.

## Video Demonstration

The video demonstration link will be added after recording.

## Developer

Joseph Gisa

GH1042562

Software Engineering Student

GISMA University of Applied Sciences
