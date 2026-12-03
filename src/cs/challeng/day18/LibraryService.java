package cs.challeng.day18;

import java.util.List;

public class LibraryService {
    private final LibraryRepository repository;

    public LibraryService(LibraryRepository repository){
        this.repository=repository;
    }
    // TODO 1: Search books by title using Stream API
    public List<Book> searchByTitle(String keyword){
        if(keyword==null ||keyword.isBlank()){
            System.out.println("You entered Empty or null value please try again!");
            return List.of();
        }
        List<Book> searched= repository.getAllBooks().stream().filter(
                book->book.getTitle().toLowerCase()
                        .contains(keyword.toLowerCase()) ).toList();
         return searched;
    }

    // TODO 2: Find available books only
    public List <Book> findAvailableBooks(){
        List<Book> availableBook= repository.getAllBooks().stream().filter(
                book->book.isAvailable()).toList();
        return availableBook;
    }

    // TODO 3: Borrow a book using its ID
    public boolean borrowBook(String id){
        if (id==null||id.isBlank()){
            throw new IllegalArgumentException("ID can't be Empty or null");
        }
        Book book = repository.findBookById(id);
        if(book==null){
            throw new BookNotFoundException("Book not found");
        }
        return book.borrow();
    }

    //  Return a book using its ID
   public boolean returnBook(String id){
       if (id==null||id.isBlank()){
           throw new IllegalArgumentException("ID can't be Empty or null");
       }
        Book book = repository.findBookById(id);
       if(book==null){
           throw new BookNotFoundException("Book not found");
       }

        return book.returnBook();
   }

}
