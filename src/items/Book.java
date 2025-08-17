package items;

import information.User;

import java.io.File;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Book extends Library {
    private String title;
    private String author;
    private String genre;
    private String uniqueID;

    public Book(String title, String author, String genre, String uniqueID,boolean status) {
        super(status);
        this.title=title;
        this.author = author;
        this.genre = genre;
        this.uniqueID=uniqueID;
    }

    public Book() {

    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
    public String getUniqueID() {
        return uniqueID;
    }

    public void setUniqueID(String uniqueID) {
        this.uniqueID = uniqueID;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void updateAvailability(boolean status){
        setAvailable(status);
    }


    public String displayBookInfo() {
        return  "Title: " + getTitle() +
                "Author: " + author +
                "Genre: " + genre +
                "Unique ID: " + getUniqueID() +
                "Availability: " + (isAvailable() ? "Available" : "Checked Out");
    }

    @Override
    public void searchBooks(int choice, String val) {
        val = val.trim();
        boolean found = false;

        try {
            File file = new File("book.txt");
            if (!file.exists()) {
                System.out.println("The file does not exist.");
                return;
            }

            Scanner data = new Scanner(file);

            while (data.hasNextLine()) {
                String line = data.nextLine().trim();

                if (!line.isEmpty()) {
                    String[] presentLine = line.split(",");
                    if (presentLine.length != 5) {
                        System.out.println("Invalid data format: " + line);
                        continue;
                    }

                    String title = presentLine[0];
                    String author = presentLine[1];
                    String genre = presentLine[2];
                    String uniqueId = presentLine[3];
                    boolean isAvailable = Boolean.parseBoolean(presentLine[4].trim());

                    boolean matches = false;
                    switch (choice) {
                        case 1:
                            matches = title.toLowerCase().contains(val.toLowerCase());
                            break;
                        case 2:
                            matches = author.toLowerCase().contains(val.toLowerCase());
                            break;
                        case 3:
                            matches = genre.equalsIgnoreCase(val);
                            break;
                        case 4:
                            matches = uniqueId.equalsIgnoreCase(val);
                            break;
                        default:
                            System.out.println("Invalid choice.");
                    }

                    if (matches) {
                        System.out.println("Book: " + title + " Author: " + author +
                                " Genre: " + genre + " Unique ID: " + uniqueId +
                                " Available: " + (isAvailable ? "Yes" : "No"));
                        found = true;
                    }
                }
            }

            data.close();

            if (!found) {
                System.out.println("No matching books found.");
            }
        } catch (Exception e) {
            System.out.println("An error occurred while reading the file: " + e.getMessage());
        }
    }



    @Override
    public void checkOutBook(String name, String bookUniqueID) {
        name = name.trim();
        for (User tName : users) {
            if (tName.getFullName().equalsIgnoreCase(name)) {
                System.out.println("Book checked out successfully by: " + tName.getFullName());
                for (Book tBook : books) {
                    if (tBook.getUniqueID().equalsIgnoreCase(bookUniqueID)) {
                        if (tBook.isAvailable()) {
                            tBook.updateAvailability(false);
                            System.out.println("The book '" + tBook.getTitle() + "' is now checked out,Date : "+tBook.getCheckoutDate());
                        } else {
                            System.out.println("The book '" + tBook.getTitle() + "' is already checked out At : "+tBook.getCheckoutDate());
                        }
                        return;
                    }
                }
            }
        }
        System.out.println("User or book not found.");
    }

    @Override
    public void checkInBook(String bookUniqueID, String returnDateInput) {
        try {
            LocalDate returnDate = LocalDate.parse(returnDateInput);

            for (Book tBook : books) {
                if (tBook.getUniqueID().equalsIgnoreCase(bookUniqueID)) {
                    if (!tBook.isAvailable()) {
                        LocalDate checkoutDate = LocalDate.parse(tBook.getCheckoutDate());

                        if (checkoutDate != null) {
                            long daysCheckedOut = ChronoUnit.DAYS.between(checkoutDate, returnDate);

                            // Calculate fine if overdue
                            if (daysCheckedOut > 10) {
                                long overdueDays = daysCheckedOut - 10;
                                int finePerDay = 10;
                                long totalFine = overdueDays * finePerDay;

                                System.out.println("Returned late by " + overdueDays + " days. Fine: " + totalFine + " Tk.");
                            } else {
                                System.out.println("Book returned on time. No fine.");
                            }
                        } else {
                            System.out.println("Error: Checkout date not recorded.");
                        }

                        // Update book availability
                        tBook.updateAvailability(true);
                        System.out.println("The book '" + tBook.getTitle() + "' is now checked in.");
                    } else {
                        System.out.println("The book '" + tBook.getTitle() + "' is already available.");
                    }
                    return;
                }
            }
            System.out.println("No book found with the unique ID: " + bookUniqueID);
        } catch (Exception e) {
            System.out.println("Invalid return date format. Please use 'yyyy-MM-dd'.");
        }
    }


}
