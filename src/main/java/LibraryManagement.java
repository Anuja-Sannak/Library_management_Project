import java.util.*;

public class LibraryManagement {

    public static void main (String[] args) {
            Library library = new Library();
            int choice;
            Scanner input = new Scanner(System.in);
            do {
                System.out.println("Menu:");
                System.out.println("1. Show all books");
                System.out.println("2. Add new books");
                System.out.println("3. remove books");
                System.out.println("4. Issue new books");
                System.out.println("5. Submit the books");
                System.out.println("6. Exit");
                System.out.println("Enter your choice: 1-6");
                choice = Integer.parseInt(input.nextLine());

                switch (choice) {
                    case 1:
                         library.displayBooks();
                         break;
                    case 2:
                       // System.out.print("Enter book id: ");
                      //  int bookId = Integer.parseInt(input.nextLine());

                        System.out.print("Enter book name: ");
                        String bookName = input.nextLine();
                        System.out.print("Enter book author: ");
                        String bookAuthor = input.nextLine();
                        Book newBook = new Book(bookName,bookAuthor);
                        System.out.println("Quantity of the book");
                        int quantity = Integer.parseInt(input.nextLine());
                        library.addBook(newBook, quantity);
                        break;
                    case 3:
                        System.out.print("Enter book Id to removed: ");
                        int bookToRemove= Integer.parseInt(input.nextLine());
                        library.removeBook(bookToRemove);
                        break;
                    case 4:
                        System.out.print("Enter book id you want to issue: ");
                        int bookToIssue = Integer.parseInt(input.nextLine());
                        library.issueBook(bookToIssue);
                        break;
                    case 5 :
                        System.out.print("Enter book id you want to submit: ");
                        int bookToSubmit = Integer.parseInt(input.nextLine());
                        library.submitBook(bookToSubmit);
                        break;

                }


            }while(choice != 6);
    }
}

