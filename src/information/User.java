package information;

import items.Book;

import java.util.ArrayList;

public class User extends Person {
    private ArrayList<Book> borrowedBooks;
    private int userID;

    public User(int userID,String fullName, String contactNumber, String email, String address) {
        super(fullName, contactNumber, email, address);
        this.borrowedBooks = new ArrayList<>();
        this.userID=userID;
    }

    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public void viewDetails(){
        System.out.println("Full Name: " + getFullName()+ " Contact Number: " + getContactNumber()+ " Email: " + getEmail()+ " Address: " + getAddress());
    }

    public void viewBorrowedBooks() {
        if (borrowedBooks.isEmpty()) {
            System.out.println("No books borrowed.");
        } else {
            System.out.println("Borrowed Books:");
            for (Book book : borrowedBooks) {
                System.out.println("- " + book.getTitle() + " by " + book.getAuthor());
            }
        }
    }

    public void borrowBook(Book book) {
        if (book.isAvailable()) {
            borrowedBooks.add(book);
            book.updateAvailability(false); // Mark book as unavailable
            System.out.println("Book borrowed successfully: " + book.getTitle());
        } else {
            System.out.println("Book is not available: " + book.getTitle());
        }
    }

    public void returnBook(Book book) {
        if (borrowedBooks.contains(book)) {
            borrowedBooks.remove(book);
            book.updateAvailability(true);
            System.out.println("Book returned successfully: " + book.getTitle());
        } else {
            System.out.println("This book was not borrowed by the user: " + book.getTitle());
        }
    }
}

