# Library Management System

A console-based Library Management System built in Java using Object-Oriented Programming concepts. The system allows managing books and members, issuing and returning books, calculating late fines, and storing data permanently in files.

## Features

- Add and view books
- Add members as Student or Teacher
- View all members
- Issue a book to a member
- Return a book with automatic fine calculation
- Search a book by title (case-insensitive)
- Data is saved in files, so it is not lost when the program closes
- Invalid input handling, the program does not crash on wrong input

## Fine Rules

| Member Type | Fine Per Day |
| --- | --- |
| Student | Rs. 5 |
| Teacher | Rs. 2 |

## OOP Concepts Used

| Concept | Where It Is Used |
| --- | --- |
| Encapsulation | Private fields in Book and Person, accessed through getters |
| Inheritance | Person -> Member -> StudentMember / TeacherMember |
| Polymorphism | calculateFine() behaves differently for Student and Teacher |
| Abstraction | Borrowable interface for issue and return operations |
| Collections | ArrayList to store books and members |
| Exception Handling | try-catch for invalid input and file errors |
| File Handling | BufferedReader and BufferedWriter to save data in books.txt and members.txt |

## Tech Stack

- Java
- VS Code

## How To Run

1. Clone this repository
2. Open the project in VS Code or any Java IDE
3. Run LibrarySystem.java
4. Use the menu options to perform operations

## Project Structure
Project
├── LibrarySystem.java
├── Book.java
├── Person.java
├── Member.java
├── StudentMem.java
├── TeacherMem.java
└── Borrowable.java

## Future Improvements

- Add a GUI using JavaFX
- Connect with MySQL database instead of text files
- Add login system for librarian

## Author

Swastik Shukla

