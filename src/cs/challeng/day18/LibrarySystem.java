package cs.challeng.day18;
import java.util.List;
import java.util.Scanner;
public class LibrarySystem {
   public static void main(String[] args) {
       System.out.println("  === MILESTONE 1 CAPSTONE: LIBRARY MANAGEMENT SYSTEM ===");
       System.out.println(" 1. Book Registration ✅");
       System.out.println(" 2. Stream API Search ✅");
       System.out.println(" 3. Borrow / Return Invariants ✅");
       LibraryRepository repository = new LibraryRepository();

       LibraryService service = new LibraryService(repository);
       Scanner scanner = new Scanner(System.in);

       int choice = 0;

       while (choice != 6) {

           System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
           System.out.println("1. Register a Book");
           System.out.println("2. Search Books by Title");
           System.out.println("3. View Available Books");
           System.out.println("4. Borrow a Book");
           System.out.println("5. Return a Book");
           System.out.println("6. Exit");
           System.out.print("Enter your choice: ");

           if (!scanner.hasNextInt()) {
               System.out.println("Please enter a number!");
               scanner.nextLine();
               continue;
           }

           choice = scanner.nextInt();
           scanner.nextLine();

           switch (choice) {
               case 1 -> {
                   System.out.print("Enter Book ID: ");
                   String id = scanner.nextLine();
                   Book result = repository.findBookById(id);
                   while(result!=null) {
                       System.out.println("This ID is Registered! ");
                       System.out.print("Enter new ID: ");
                       id = scanner.nextLine();
                       result = repository.findBookById(id);
                   }
                   System.out.print("Enter Book Title: ");
                   String title = scanner.nextLine();
                   System.out.print("Enter Book Author: ");
                   String author = scanner.nextLine();
                   Book book =   new Book(id,title,author,true);
                   repository.addBook(book);
                   System.out.println("Book registered successfully!");
               }
               case 2 -> {
                   System.out.println("Search Books by keyword: ");
                   String keyword = scanner.nextLine();
                   List<Book> books = service.searchByTitle(keyword);
                   if (books.isEmpty()) {
                       System.out.println("No books found!");
                   }else {
                       System.out.println("Search Results: with ID | Title | Author | Availability");
                       for (Book book : books) {
                           String availability;
                           if (book.isAvailable()) {
                               availability = "Available";
                           } else {
                               availability = "Not Available";
                           }

                           System.out.println(book.getId() + " | " + book.getTitle() + " | " + book.getAuthor() + " | " + availability);
                       }
                   }

               }
               case 3 ->{
                   List<Book> availableBooks = service.findAvailableBooks();

                   if (availableBooks.isEmpty()) {
                       System.out.println("No Available books found!");
                   }else {
                       System.out.println("Available Books: with ID | Title | Author");
                       for (Book book : availableBooks) {
                           System.out.println(book.getId() + " | " + book.getTitle() + " | " + book.getAuthor() );
                       }
                   }

               }
               case 4 ->{
                   System.out.print("Enter Book ID: ");
                   String id=scanner.nextLine();
                   try {
                       service.borrowBook(id);
                       System.out.println("You have successfully Borrowed");
                   }catch (BookNotFoundException e) {
                       System.out.println(e.getMessage());
                   } catch (BookNotAvailableException e) {
                       System.out.println(e.getMessage());
                   }

               }
               case 5 -> {
                   System.out.print("Enter Book  ID: ");
                   String id = scanner.nextLine();

                   try {
                       service.returnBook(id);
                       System.out.println("You have successfully Returned");
                   }catch (BookAlreadyReturnedException e){
                       System.out.println(e.getMessage());
                   } catch (BookNotFoundException e) {
                       System.out.println(e.getMessage());
                   }
               }
               case 6 -> System.out.println("Exiting...");
               default -> System.out.println("Invalid choice!");
           }
       }






    }

}
