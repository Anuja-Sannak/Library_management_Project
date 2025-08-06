import java.util.Objects;

public class Book {
    private static int bookIdCounter;

    static {
        bookIdCounter = 100;
    }

    int bookId;
    String bookName;
    String author;

    public Book(String bookName, String author){
        this.bookId =bookIdCounter++;
        this.bookName=bookName;
        this.author=author;
    }

    public int getBookId(){
        return bookId;
    }
    public String getBookName(){
        return bookName;
    }
    public String getAuthor(){
        return author;
    }

    public void setBookId(int bookId){
        this.bookId=bookId;
    }
    public void setBookName(String bookId){
        this.bookName=bookName;
    }
    public void setAuthor(String author){
        this.author=author;
    }

    @Override
    public String toString() {
        return "ID: " + bookId + " Name: " + bookName + " Author: " +author;
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj) {
            return true;
        }
        if(!(obj instanceof Book)){
            return false;
        }
        Book b = (Book) obj;
        return bookId == b.bookId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookId);
    }
}

