package items;
import information.BookInvalidException;
import information.User;
import information.UserValidationException;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public abstract class Library{

    FileReadWrite readWrite=new FileReadWrite();
    File file=new File("person.txt");
    File bookfile=new File("book.txt");
    ArrayList<User> users;
    ArrayList<Book> books;
    private boolean status;
    private LocalDate checkDate;

    public Library(boolean status) {
        this.status=status;
    }
    public Library(){
        this.users=new ArrayList<>();
        this.books=new ArrayList<>();
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void setAvailable(boolean available) {
        status = available;
        if(available){
            checkDate=null;
        } else {
            checkDate=LocalDate.now();
        }
    }
    public String getCheckoutDate() {
        return (checkDate != null) ? checkDate.toString() : "Not Checked Out";
    }
    public boolean isAvailable() {
        return status;
    }

    public void addUser(User user) throws UserValidationException {
        for(User exist:users){
            if(exist.getUserID()==user.getUserID()){
                throw new UserValidationException("User ID must be unique,Duplicate ID:" + user.getUserID());
            }
        }
        if (user.getFullName() == null || user.getFullName().isEmpty()){
            throw new UserValidationException("User name cannot be empty.");
        }

        if ( user.getContactNumber().length()!=11 && user.getContactNumber().length()!=14){
        throw new UserValidationException("Phone number must be 11 or 14 digits.");
        }

        if (!user.getEmail().matches("^[a-z0-9]+(?:\\.[a-z0-9]+)*@[a-z]+(?:\\.[a-z]+)*(\\.[a-z]{2,})$")) {
            throw new UserValidationException("Invalid email format: " + user.getEmail());
        }

        users.add(user);
        try {
            readWrite.userFileWrite(file, users);
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void addBook(Book book) throws BookInvalidException {
        if (book.getAuthor().isEmpty() && book.getTitle().isEmpty()){
            throw new BookInvalidException("User name cannot be empty.");
        }
        for(Book exist:books){
            if(exist.getUniqueID()==book.getUniqueID()){
                throw new BookInvalidException("Book ID must be unique,Duplicate ID:" + book.getUniqueID());
            }
        }
        books.add(book);
        try {
            readWrite.bookFileWrite(bookfile,books);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void displayUsers(){
        try {
            readWrite.userFileRead(file);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void displayBooks() {
        try {
            readWrite.bookfileRead(bookfile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public  abstract void searchBooks(int choice, String val);

    public abstract void checkOutBook(String name, String bookUniqueID);

    public abstract void checkInBook(String bookUniqueID, String returnDateInput);


}

