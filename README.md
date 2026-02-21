# Library Book Management System

This project implements a simple object-oriented library management system in Java, with a focus on encapsulation, validation, and clear separation of responsibilities.

---

## Book Class

The `Book` class represents an individual book in the library.

- **Private Fields**
  - `title`
  - `author`
  - `isbn`
  - `isCheckedOut`

- **Constructor**
  - A public constructor allows library staff to create book objects and initialise all fields.

- **Getters and Setters**
  - Getters are provided for `title`, `author`, and `isbn`, as these are treated as immutable properties of a book.
  - A getter and setter are provided for `isCheckedOut`, as this state changes when a book is borrowed or returned.

- **Methods**
  - Methods to check out and return a book include validation to prevent invalid operations (e.g. checking out a book that is already checked out).
  - A method to print all book details.
  - An overridden `toString()` method to provide a readable string representation of a book.

---

## Library Class

The `Library` class manages the collection of books.

- **Field**
  - A private list of `Book` objects.

- **Public Methods**
  - Add books to the library.
  - Remove books from the library.
  - Search for books by title.
  - Return a list of books by a specified author.
  - Return a list of all available (not checked out) books.

---

## Member Class

The `Member` class represents a library user.

- **Fields**
  - `name`
  - `book` (currently borrowed book)
  - `borrowingHistory` (an `ArrayList` of previously borrowed books)

- **Constructor**
  - Initialises all member fields when a new `Member` is created.

- **Methods**
  - Getters for all fields and the borrowing history.
  - A method to record when a book is borrowed.
  - A method to display the borrowing history.
  - An overridden `toString()` method to display member information.

---

## Main Class

The `Main` class is used to test and demonstrate system functionality.

- Creates `Book`, `Library`, and `Member` objects.
- Tests all methods in the `Book` class.
- Tests all methods in the `Library` class.
- Stores results from `searchByAuthor()` and `getAvailableBooks()` in separate lists.
- Tests all methods in the `Member` class.
