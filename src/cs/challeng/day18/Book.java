package cs.challeng.day18;

public class Book {
    private final String id;
    private String title;
    private String author;
    private boolean available;

    public Book(String id, String title,String author, boolean available){
        this.id=id;
        this.title=title;
        this.author=author;
        this.available=available;
    }
    public String getId(){
        return id;
    }
    public String getTitle(){
        return title;
    }
    public String getAuthor(){
        return author;
    }

    public boolean isAvailable(){
        return available;
    }
    public boolean borrow() {

        if (!isAvailable()){
            throw new BookNotAvailableException("Book not an available!");
        }

        available=false;
        return true;
    }

    public boolean returnBook() {

        if (isAvailable()){
            throw new BookAlreadyReturnedException("Book already returned");
        }

        available=true;
        return true;
    }

    
}
