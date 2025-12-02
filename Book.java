// Authors: Jonathan Delaney 25259014, Assia de Sousa 20361001
public class Book
{
    private String title;
    private String author;
    private String ISBN;
    private boolean isCheckedOut;



// general constructor
public Book(String title, String author, String ISBN, boolean isCheckedOut)
{
    this.title= title;
    this.author= author;
    this.ISBN = ISBN;
    this.isCheckedOut= false;
}

//creation of getters
public String getTitle()
{
    return this.title;
}

public String getAuthor ()
{
    return author;
}

public String getISBN ()
{
    return ISBN;
}

public boolean getIsCheckedOut()
{
    return isCheckedOut;
}

//setter to change availability when a book is checked out ????????????
public void setIsCheckedOut(boolean isCheckedOut)
{
    this.isCheckedOut= true;

}

//method to check out/in books
public void checkOut ()
{
    if(isCheckedOut == true)
    {
        System.out.println("Is already checked out!");
    }
    else{
        this.isCheckedOut= true;
    }
}

public void returnBook ()
{
    this.isCheckedOut= false;
}

public void print()
{
    System.out.println("Title: " + this.title);
    System.out.println("Author: " + this.author);
    System.out.println("ISBN: " + this.ISBN);
    System.out.println("Is Checked Out: " + this.isCheckedOut);

}
@Override
public String toString() {
    String details = "Title: " + title;
    details+= "\nAuthor : " + author;
    details += "\nISBN : " + ISBN;
    details += "\nIs Checked Out: " + isCheckedOut;
    return details;
}
}