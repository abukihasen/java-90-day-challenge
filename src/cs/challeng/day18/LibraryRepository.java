package cs.challeng.day18;

import java.util.ArrayList;
import java.util.List;

public class LibraryRepository {

    private final List<Book> books = new ArrayList<>();

    // TODO 1: Add a book to the collection
   public void addBook(Book book){
     books.add(book);
   }

    // TODO 2: Find a book using its ID
    public Book findBookById(String id){
       for (Book book: books){
           if (book.getId().equals(id)){
               return book;
           }
       }
       return null;
    }

    // TODO 3: Return all registered books
public List<Book> getAllBooks(){
    return List.copyOf(books);
}


}