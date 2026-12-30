import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

// Handles reading and writing to and from files. Uses try and catch statements to handle errors during file handling.

public class FileManager { // Define file manager class.
    public static void saveMembers(ArrayList<Member> members, String Filename) { // Defines saveMembers function with arguments and void meaning it completes its fucntion and doesnt return a value.
        try {
            FileWriter writer = new FileWriter(Filename); // Open file for writing. Expensive.
            for (Member m : members) { // Loop through each member.
                writer.write(m.toFileString()) // Write member data line for each member it iterates through.
            }
            writer.close(); // Closes file writing instance. Expensive process so dont iterate.
        } catch (IOException e) { // Catches error using try catch method.
            System.out.println("Error saving members: " + e.getMessage()); // When there is a error the following message is printed as well as the error message.
        }
    }

    // Loads Members array.
    public static ArrayList<Member> loadMembers(String Filename){
        ArrayList<Member> members = new ArrayList<>();
        File file = new File(Filename);
        if (!file.exists()) { // If the file does not (!) exist.
            return members; // Returns an empty array if the file doesnt exist.
        }
    }


}

