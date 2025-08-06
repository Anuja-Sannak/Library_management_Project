import java.util.HashMap;
import java.util.Map;

public class Library {

    Map<Book, Integer> booksInventory = new HashMap<>();

    public void displayBooks(){
        if(booksInventory.isEmpty()){
            System.out.println("the library is empty");
        }
        else{
            for(Map.Entry<Book,Integer> book : booksInventory.entrySet())
                System.out.println("Available books are: " + book.getKey() + " Available Quantity: " +book.getValue());
          }
    }

    public void addBook(Book book, int quantity){
        Book existingBook = findByNameAndAuthor(book.getBookName(),book.getAuthor());
        if(existingBook != null)
        {
            booksInventory.put(existingBook,booksInventory.get(existingBook) + quantity);
            System.out.println(existingBook.getBookName() + " quantity is increased by " + quantity);
        }
        else{
            //Book newBook = new Book(book.getBookName(),book.getAuthor());
            booksInventory.put(book,quantity);
            System.out.println(book.getBookName() +" is a added");
        }

        }
    public void removeBook(int bookId){
        Book bookToRemove = findById(bookId);
        if (bookToRemove != null){
            booksInventory.remove(bookToRemove);
            System.out.println( bookToRemove +" is removed from inventory");
        }
        else {
            System.out.println("book is not available");
        }

    }
    public void issueBook(int bookId){
        Book bookToIssue = findById(bookId);
        if(bookToIssue != null && booksInventory.get(bookToIssue) > 0){
            booksInventory.put(bookToIssue,booksInventory.get(bookToIssue) - 1);
            System.out.println(bookToIssue + " is issued to student");
        }
    }

    public void submitBook(int bookId){
        Book bookToSubmit = findById(bookId);
        booksInventory.put(bookToSubmit,booksInventory.get(bookToSubmit) + 1);
        System.out.println(bookToSubmit + " is submitted");
    }

    private Book findById(int id)
    {
        for(Book b : booksInventory.keySet()) {
            if (b.bookId == id)
                return b;
        }
        return null;
    }
    private Book findByNameAndAuthor(String bookName,String author){
        for(Book b : booksInventory.keySet()){
            if(b.getBookName().equalsIgnoreCase(bookName) && b.getAuthor().equalsIgnoreCase(author)){
                return b;
            }
        }
        return null;
    }

}
