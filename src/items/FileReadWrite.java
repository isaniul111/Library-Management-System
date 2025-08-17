package items;

import information.User;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class FileReadWrite {
    public void userFileWrite(File file, List<User> users) throws IOException {
        FileWriter writer = new FileWriter(file,true);
        if (!file.exists()) {
            file.createNewFile();
        }
        else {
            for (User user : users){
                writer.write(user.getUserID()+","+user.getFullName()+","+user.getContactNumber() + "," + user.getEmail() + "," +user.getAddress()+"\n");
            }
        }
        writer.close();
        users.clear();
    }

    public void userFileRead(File file)throws IOException{
        Scanner data=new Scanner(file);
        while(data.hasNextLine()== true){
            String line = data.nextLine();
            if (!line.isEmpty()) {
                String[] presentLine = line.split(",");
                String userID = presentLine[0];
                String name = presentLine[1];
                String contact = presentLine[2];
                String email = presentLine[3];
                String address = presentLine[4];
                System.out.println("UserID " + userID + " Name :" + name + " Number: :" + contact + " Email :" + email + " Address : " + address);
            }
        }
        data.close();
    }
    public void bookFileWrite(File file, List<Book> books) throws IOException {
        FileWriter writer = new FileWriter(file,true);
        if (!file.exists()) {
            file.createNewFile();
        }
        else {
            for (Book book : books){
                writer.write(book.getTitle()+","+book.getAuthor()+","+book.getGenre() + "," + book.getUniqueID()+ "," +book.isStatus()+"\n");
            }
        }
        writer.close();
        books.clear();
    }

    public void bookfileRead(File file)throws IOException{
        Scanner data=new Scanner(file);
        while(data.hasNextLine()== true){
            String line = data.nextLine();
            if (!line.isEmpty()) {
                String[] presentLine = line.split(",");
                String title = presentLine[0];
                String author = presentLine[1];
                String genra = presentLine[2];
                String uniqueId = presentLine[3];
                String status = presentLine[4];
                System.out.println("Book Title " + title + " Author :" + author + " Genra :" + genra + " UniqueID :" + uniqueId + " Status : " + status);
            }
        }
        data.close();
    }
}
