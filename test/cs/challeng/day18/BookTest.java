package cs.challeng.day18;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BookTest {

    @Test
    void shouldBorrowAvailableBook() {
        // TODO: Create an available book.
        Book book = new Book("B001","Java Programing","Abubekr", true);
        // TODO: Borrow it.
        boolean result= book.borrow();
        // TODO: Verify borrowing succeeded.
        assertTrue(result);
        // TODO: Verify availability changed to false.
        assertFalse(book.isAvailable());
    }

    @Test
    void shouldNotBorrowUnavailableBook() {
        // TODO: Create an unavailable book.
        Book book0 = new Book("B000","Python","Hassen",false);
        // TODO: Verify BookNotAvailableException is thrown.
        assertThrows(
                BookNotAvailableException.class,
                ()->book0.borrow()
        );
    }
    @Test
    void shouldReturnBorrowedBook() {
        // TODO 1: Create a borrowed book.
        Book book =new Book("B003", "C++","Ahmed",false);
        // TODO 2: Return the book.
        boolean result = book.returnBook();
        // TODO 3: Verify the operation succeeded.
        assertTrue(result);
        // TODO 4: Verify availability is now true.
        assertTrue(book.isAvailable());
    }

    @Test
    void shouldNotReturnAlreadyReturnedBook() {
        // TODO 1: Create an available book.
        Book book = new Book("B004","database","Anwar",true);
        // TODO 2: Use assertThrows().
        assertThrows(
                BookAlreadyReturnedException.class,
                ()->book.returnBook()
        );
        // TODO 3: Verify BookAlreadyReturnedException.
        assertTrue(book.isAvailable());
    }
}
