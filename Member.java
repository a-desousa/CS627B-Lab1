// Authors: Jonathan Delaney 25259014, Assia de Sousa 20361001
import java.util.ArrayList;
import java.util.List;

public class Member {
    private String name;
    private String memberId;
    private List<Book> borrowingHistory;

    // Constructor
    public Member(String name, String memberId) {
        this.name = name;
        this.memberId = memberId;
        this.borrowingHistory = new ArrayList<>();
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getMemberId() {
        return memberId;
    }

    public List<Book> getBorrowingHistory() {
        return borrowingHistory;
    }

    // Record a borrowed book
    public void borrowBook(Book book) {
        borrowingHistory.add(book);
        System.out.println(name + " borrowed: " + book.getTitle());
        /*  if(book.getIsCheckedOut()==true)
        {
            System.out.println("Unable to borrow book as book is already checked out.");
            
        }
        else{
        borrowingHistory.add(book);
        book.checkOut();
        System.out.println(name + " borrowed: " + book.getTitle());
        } */
    }

    // Display borrowing history
    public void displayBorrowingHistory() {
        System.out.println("Borrowing history for " + name + ":");
        if (borrowingHistory.isEmpty()) {
            System.out.println("No books borrowed yet.");
        } else {
            for (Book b : borrowingHistory) {
                System.out.println(" - " + b);
            }
        }
    }

    @Override
    public String toString() {
        return "Member: " + name + " (ID: " + memberId + ")";
    }
}
