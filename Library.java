// Authors: Jonathan Delaney 25259014, Assia de Sousa 20361001

import java.util.ArrayList;
import java.util.List;


public class Library 
{
    private ArrayList<Book> bookList = new ArrayList<>();
   
    public Library(){
        
    }
    
    
    //methods
    public void addBook(Book newBook) 
    {
       
        bookList.add(newBook);
      
    }
    
    public void removeBook(String ISBN)
    {
        Book toRemove = null;

       for (Book b : bookList) {
        if (b.getISBN().equals(ISBN)) {
            toRemove = b;
            break; // stop once found
        }
    }

    if (toRemove != null) {
        bookList.remove(toRemove);
        System.out.println("Book with ISBN " + ISBN + " removed successfully.");
    } else {
        System.out.println("No book found with ISBN " + ISBN + ".");
    }
        
    }

     public void searchByTitle(String title)
    {

        for (Book b: bookList)
        {
          if (b.getTitle().equalsIgnoreCase(title))
        {
            System.out.println(b);
            break;
        }  
        }
    
            
        
        
    }
 
    public List <Book> listAvailableBooks () {
      List <Book> availableBooks = new ArrayList<>();

    for(Book b: bookList) {
        if (b.getIsCheckedOut()==false){
            availableBooks.add(b);
        }
       
        
    }
    

    return availableBooks;  
    }
    

    public List<Book> searchByAuthor(String author) {
    List<Book> result = new ArrayList<>();

    for (Book b : bookList) {
        if (b.getAuthor().equalsIgnoreCase(author)) {
            result.add(b);
        }
    }

    return result;
    }


  /*   public return listAvailableBooks();
    {
        
        (for( int i= 0, i<50, i++)
        {
            if (book[i]== true)
            {
                System.out.println(book[i]);
            }
        }

    }*/




}



    
