import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

// Handles reading and writing to and from files. Uses try and catch statements to handle errors during file handling.

public class FileManager { // Define file manager class.

    // Function to save members.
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

        try {
            Scanner filereader = new Scanner(file); // Open file for reading.
            while (reader.hasNextLine()) { // Loop while next line exists.
                String line = reader.nextLine(); // Read next line while next line exists.
                String[] parts = line.split(","); // Splits the input data into an array of strings using a comma to split each part.
                if (parts.length == 5) { // If the length of the parts array is 5 which it should be for all data.
                    members.add(new Member(parts[0], parts[1], parts[2], parts[3], parts[4])); // Then add the data to new Member record.
                }
            }
            reader.close(); // Closes the scanner object outside of the loop as its an expensive process.

        } catch (IOException e) {
            System.out.println("Error loading members: " + e.getMessage()); // Print error message.
        }
        return members; // Return list of loaded data from the file.
    }

    // Function to save facilities.
    public static void saveFacilities(ArrayList<SportsFacility> facilities, String Filename) { // Defines saveFacilities function with arguments and void meaning it completes its fucntion and doesnt return a value.
        try {
            FileWriter writer = new FileWriter(Filename); // Open file for writing. Expensive.
            for (SportsFacility f : facilities) { // Loop through each facility.
                writer.write(f.toFileString()) // Write facility data line for each facility it iterates through.
            }
            writer.close(); // Closes file writing instance. Expensive process so dont iterate.
        } catch (IOException e) { // Catches error using try catch method.
            System.out.println("Error saving facility: " + e.getMessage()); // When there is a error the following message is printed as well as the error message.
        }
    }

    // Loads Facilities array.
    public static ArrayList<SportsFacility> loadFacilities(String Filename){
        ArrayList<SportsFacility> facilities = new ArrayList<>(); // Create empty array list.
        File file = new File(Filename); // Create file object.
        if (!file.exists()) { // If the file does not (!) exist.
            return facilities; // Returns an empty array if the file doesnt exist.
        }

        try {
            Scanner filereader = new Scanner(file); // Open file for reading.
            while (reader.hasNextLine()) { // Loop while next line exists.
                String line = reader.nextLine(); // Read next line while next line exists.
                String[] parts = line.split(","); // Splits the input data into an array of strings using a comma to split each part.
                if (parts.length == 3) { // If the length of the parts array is 5 which it should be for all data.
                    facilities.add(new SportsFacility(parts[0], parts[1], parts[2])); // Then add the data to new SportsFacility record.
                }
            }
            reader.close(); // Closes the scanner object outside of the loop as its an expensive process.

        } catch (IOException e) {
            System.out.println("Error loading facilities: " + e.getMessage()); // Print error message.
        }
        return facilities; // Return list of loaded data from the file.
    }

    // Function to save bookings.
    public static void saveBookings(ArrayList<Booking> bookings, String Filename) { // Defines saveBookings function with arguments and void meaning it completes its fucntion and doesnt return a value.
        try {
            FileWriter writer = new FileWriter(Filename); // Open file for writing. Expensive.
            for (Booking b : bookings) { // Loop through each booking.
                writer.write(b.toFileString()) // Write booking data line for each booking it iterates through.
            }
            writer.close(); // Closes file writing instance. Expensive process so dont iterate.
        } catch (IOException e) { // Catches error using try catch method.
            System.out.println("Error saving bookings: " + e.getMessage()); // When there is a error the following message is printed as well as the error message.
        }
    }

    // Loads Bookings array.
    public static ArrayList<Booking> loadBookings(String Filename){
        ArrayList<Booking> bookings = new ArrayList<>(); // Create empty array list.
        File file = new File(Filename); // Create file object.
        if (!file.exists()) { // If the file does not (!) exist.
            return bookings; // Returns an empty array if the file doesnt exist.
        }

        try {
            Scanner filereader = new Scanner(file); // Open file for reading.
            while (reader.hasNextLine()) { // Loop while next line exists.
                String line = reader.nextLine(); // Read next line while next line exists.
                String[] parts = line.split(","); // Splits the input data into an array of strings using a comma to split each part.
                if (parts.length == 5) { // If the length of the parts array is 5 which it should be for all data.
                    bookings.add(new Member(parts[0], parts[1], parts[2], parts[3], parts[4])); // Then add the data to new Booking record.
                }
            }
            reader.close(); // Closes the scanner object outside of the loop as its an expensive process.

        } catch (IOException e) {
            System.out.println("Error loading bookings: " + e.getMessage()); // Print error message.
        }
        return bookings; // Return list of loaded data from the file.
    }

}

