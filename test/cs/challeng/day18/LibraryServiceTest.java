package cs.challeng.day18;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LibraryServiceTest {

    @Test
    void shouldBorrowBookById() {
        // TODO: Create repository.
        LibraryRepository repository = new LibraryRepository();
        // TODO: Register a book.
        Book book =new Book("B001","Java programing","Abubekr",true);
        repository.addBook(book);
        // TODO: Create LibraryService.
        LibraryService service = new LibraryService(repository);
        // TODO: Borrow using the book ID.
       boolean result = service.borrowBook("B001");
        // TODO: Verify successful borrowing.
        assertTrue(result);
    }

    @Test
    void shouldThrowWhenBookDoesNotExist() {
        // TODO: Create repository and service.
        LibraryRepository repository = new LibraryRepository();
        LibraryService service = new LibraryService(repository);

        // TODO: Use assertThrows() for BookNotFoundException.
        assertThrows(
                BookNotFoundException.class,
                ()->service.borrowBook("B000")
        );
    }

    @Test
    void shouldThrowWhenBorrowingUnavailableBook() {
        // TODO: Register an unavailable book.
        LibraryRepository repository = new LibraryRepository();
        Book  book =new Book("B001","C++","Hassen",false);
        repository.addBook(book);

        LibraryService service =new LibraryService(repository);
        // TODO: Verify BookNotAvailableException.
        assertThrows(
                BookNotAvailableException.class,
                ()->service.borrowBook("B001")
        );
    }

    @Test
    void shouldReturnBookById() {
        // TODO: Register a borrowed book.
        LibraryRepository repository =new LibraryRepository();
        Book book = new Book("B003", "Java","Muhammed",false);
        repository.addBook(book);
        LibraryService service =new LibraryService(repository);
        // TODO: Return it through LibraryService.
       boolean result =  service.returnBook("B003");
       assertTrue(result);

        // TODO: Verify availability.
           assertTrue(book.isAvailable());
    }

    @Test
    void shouldSearchBooksByTitle() {
        // TODO: Register three books.
        LibraryRepository repository = new LibraryRepository();
        Book book1 = new Book("B001", "Java Programing","Ahmed",true);
        Book book2 = new Book("B002", "Python","Muhammed",true);
        Book book3 = new Book("B003", "database","Muhammed",false);

        repository.addBook(book1);
        repository.addBook(book2);
        repository.addBook(book3);

        LibraryService service =new LibraryService(repository);

        // TODO: Search using a partial title.
       List<Book> result = service.searchByTitle("java");

        // TODO: Verify the correct number of results.
        assertEquals(1, result.size());
        assertEquals("B001",result.get(0).getId());

    }

    @Test
    void shouldFindOnlyAvailableBooks() {
        // TODO: Register three books:
        //       two available, one unavailable.
        LibraryRepository repository = new LibraryRepository();
        Book book1 = new Book("B001", "Java Programing","Ahmed",true);
        Book book2 = new Book("B002", "Python","Muhammed",true);
        Book book3 = new Book("B003", "database","Muhammed",false);

        repository.addBook(book1);
        repository.addBook(book2);
        repository.addBook(book3);


        // TODO: Call findAvailableBooks().
        LibraryService service =new LibraryService(repository);
        List<Book> result= service.findAvailableBooks();
        // TODO: Verify only two books are returned.
        assertEquals(2 ,result.size() );
        assertTrue(result.stream().allMatch(Book::isAvailable));

    }
}