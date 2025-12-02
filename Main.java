// Authors: Jonathan Delaney 25259014, Assia de Sousa 20361001
import java.util.List;
public class Main {

    public static void main(String args[]){

        Library myLibrary = new Library();

        //Creation of books
        Book test = new Book("Despisito","tim","1234",false);
        Book test1 = new Book("The range","John","1235",false);
        Book test2 = new Book("Despisito 2","tommy","1236",false);
        Book test3 = new Book("The dream","tommy","1237",false);
        Book test4 = new Book("The end","tommy","1238",false);
        myLibrary.addBook(test);
        myLibrary.addBook(test1);
        myLibrary.addBook(test2);
        myLibrary.addBook(test3);
        myLibrary.addBook(test4);


        // Testing is book checked out?
         System.out.println("Is book 1 checked out? " + test.getIsCheckedOut());
        
        //checking out a book
        test.checkOut();
        System.out.println("Is book 1 checked out? " + test.getIsCheckedOut());

        // trying to check out the same book again, checking validation error
        test.checkOut();



         //testing getter methods
        System.out.println(test.getISBN());
        System.out.println(test1.getAuthor());
        System.out.println(test2.getTitle());
        System.out.println(test2.toString());
        System.out.println("     ");

        //testing book removal 
        System.out.println("Testing book removal");
        myLibrary.removeBook("1234");
         

        List<Book> tomBooks = myLibrary.searchByAuthor("tommy");
        System.out.println("     ");
        List<Book> availBooks = myLibrary.listAvailableBooks();
        System.out.println("     ");

        // Print results

        System.out.println("Testing search by title");
        myLibrary.searchByTitle("The dream");
        System.out.println("      ");


        System.out.println("Testing search by author");
        if (tomBooks.isEmpty()) {
            System.out.println("No books found by tommy.");
        } else {
            System.out.println("Books by tommy:");
            for (Book b : tomBooks) {
                System.out.println(b);
            }
        }

        System.out.println("       ");

        System.out.println("Testing search available books");
        if (availBooks.isEmpty()) {
            System.out.println("There are no available books");
        } else {
            System.out.println("Available Books:");
            for (Book b : availBooks) {
                System.out.println(b);
            }
        }
         Member m1 = new Member("Jacinta", "M001");

        // Borrow some books
        m1.borrowBook(test1);
        m1.borrowBook(test3);

        // Display their history
        m1.displayBorrowingHistory();
}
}

