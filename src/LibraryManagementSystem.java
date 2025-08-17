import information.BookInvalidException;
import information.UserValidationException;
import items.Book;
import information.User;
import java.util.Scanner;
import items.Library;

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Library library = new Book();
        try{
            library.addUser(new User(1,"Rahim", "+8801755842645", "rahim@gmail.com", "123 Street"));
        }
        catch (UserValidationException e){
            System.err.println(e);
        }
        try{
            library.addUser(new User(2,"Jahid", "01955842635", "jahid@gmail.com", "456 Avenue"));
        }
        catch (UserValidationException e){
            e.printStackTrace();
        }
        try{
            library.addUser(new User(3,"Sohel", "01855842635", "sohel@gmail.com", "789 Lane"));
        }
        catch(UserValidationException e){
            e.printStackTrace();
        }
        try{
            library.addUser(new User(4,"Sakin", "01554872518", "sakin@gmail.com", "1010 Road"));
        }
        catch(UserValidationException e){
            e.printStackTrace();
        }
        try{
            library.addUser(new User(5,"Naim", "01155842635", "naim@gmail.com", "111 Lane"));
        }
        catch(UserValidationException e){
            e.printStackTrace();
        }
        try{
            library.addBook(new Book("Java Programming", "John Doe", "Programming", "B001",true));
        }
        catch (BookInvalidException e){
            System.err.println(e);
        }
        try{
            library.addBook(new Book("Python Basics", "Jane Doe", "Programming", "B002",true));
        }
        catch(BookInvalidException e){
            System.err.println(e);
        }
        try{
            library.addBook(new Book("Data Structures", "Alice Smith", "Education", "B003",true));
        }
        catch(BookInvalidException e){
            System.err.println(e);
        }

        while (true) {
            System.out.println("Menu:");
            System.out.println("1. Display Users");
            System.out.println("2. Display Books");
            System.out.println("3. Search Books");
            System.out.println("4. Check Out Book");
            System.out.println("5. Check In Book");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();

            switch (choice){
                case 1:
                    library.displayUsers();
                    break;
                case 2:
                    library.displayBooks();
                    break;
                case 3:
                    System.out.println("\nSearch Books by:");
                    System.out.println("1. Title");
                    System.out.println("2. Author");
                    System.out.println("3. Genre");
                    System.out.println("4. Unique ID");
                    System.out.print("Enter your choice: ");
                    int temp = scanner.nextInt();
                    System.out.print("Enter search term: ");
                    String val= scanner.next();
                    library.searchBooks(temp,val);
                    break;
                case 4:
                    System.out.print("Enter your name: ");
                    String user = scanner.next();
                    System.out.print("\nEnter book unique ID: ");
                    String uniqueID = scanner.next();
                    library.checkOutBook(user,uniqueID);
                    break;
                case 5:
                    System.out.print("Enter book unique ID: ");
                    uniqueID = scanner.next();
                    System.out.print("Enter Return Date(yyyy/mm/dd) :");
                    String returnDateInput = scanner.next();
                    library.checkInBook(uniqueID,returnDateInput);
                    break;
                case 6:
                    System.out.println("Exiting system. Goodbye!");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
