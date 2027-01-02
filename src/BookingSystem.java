import java.util.ArrayList;

// Booking system for booking facilities in the university sports centre.
public class BookingSystem {
    private ArrayList<Member> members; // Arraylist of members.
    private ArrayList<Facility> facilities; // Arraylist of facilities.
    private ArrayList<Booking> bookings;

// Constants: Timeslots and Filenames.

    // Defines a string array for the time slots throughout the day from 09:00 to 17:00.
    private final String[] Time_Slots = {
            "09:00-10:00", "10:00-11:00", "11:00-12:00", "12:00-13:00", "13:00-14:00", "14:00-15:00", "15:00-16:00", "16:00-17:00"
    };

    // Defines txt filenames.
    private final String Members_File = "members.txt"; // Members file.
    private final String Facilities_File = "facilities.txt"; // Facilities file.
    private final String Bookings_File = "bookings.txt"; // Bookings file.


    // Constructor
    public BookingSystem() {
        members = new ArrayList<>(); // Initialise the members arraylist.
        facilities = new ArrayList<>(); // Initialise the facilities arraylist.
        bookings = new ArrayList<>(); // Initialise the bookings arraylist.
    }

    // Load all data method.
    public void loadallData() {
        members = FileManager.loadMembers(Members_File); // Runs load member method on Members_File file therefore loading member data.
        facilities = FileManager.loadFacilities(Facilities_File); // Runs load facilities method on Facilities_File file therefore loading facility data.
        bookings = FileManager.loadBookings(Bookings_File); // Runs load bookings method on Bookings_File file therefore loading bookings data.

        if (facilities.isEmpty()) { // Checks if facilities is empty.
            facilities.add(new Facility("F001", "Tennis Court A", "Tennis")); // Add tennis court record.
            facilities.add(new Facility("F002", "Tennis Court B", "Tennis")); // Add tennis court record.
            facilities.add(new Facility("F003", "Pitch A", "Football")); // Add football pitch record.
            facilities.add(new Facility("F004", "Pitch B", "Football")); // Add football pitch record.
            facilities.add(new Facility("F005", "Basketball Court", "Basketball")); // Add basketball pitch record.

            FileManager.saveFacilities(facilities, Facilities_File); // Save default sports facilities. This is because only the facilities has native data the members and bookings are user-inputted.

        }
    }

    // Save all data method.
    public void saveallData() {
        FileManager.saveMembers(members, Members_File);
        FileManager.saveFacilities(facilities, Facilities_File);
        FileManager.saveBookings(bookings, Bookings_File);
        System.out.println("\n All data saved successfully."); // Save message.
    }

    public boolean registerMember(Member newMember) { // Register new member method that returns either true or false.
        for (Member m: members) { // Loops through the members arraylist.
            if (m.getMemberId().equalsIgnoreCase(newMember.getMemberId())) { // Checks if the member Id already exists. equalsIgnoreCase compares two strings ignoring upper or lowercase.
                System.out.println("Error: The ID number " + newMember.getMemberId() + " already exists."); // Print error message.
                return false; // Failure.
            }
        }
        members.add(newMember); // Adds new member.
        System.out.println("Member registered succesfully: " + newMember.getMemberName()); // Print success.
        return true; // Added member succesfully.
    }

    public boolean removeMember(String deletememberid) { // Method for removing members.
        for (int i = 0; i < members.size(); i++) { // Loops through the members arraylist starting from 0 and incrementing by 1 each iteration and moving to the next member.
            if (members.get(i).getMemberId().equalsIgnoreCase(deletememberid)) { // Checks if the member id for deletion is in the array list. equalsIgnoreCase compares two strings ignoring upper or lowercase.
                members.remove(i); // If it does match then remove the member.
                System.out.println("Member " + deletememberid + " removed successfully."); // Print success message.
                return true; // Success.
            }
        }
        System.out.println("Error: Member ID " + deletememberid + " not found."); // If the member id and deletememberid does not match then this error message is printed.
        return false; // Failure.
    }

    public void searchMembers(String query) { // Method for searching for members.
        boolean found = false; // Boolean found keeps track of whether the member is found by the search.
        String lowerquery = query.toLowerCase(); // Converts the query to lower case so that it doesnt have to consider case sensivity.

        for (Member m : members) { // Loops through members arraylist.
            if (m.getMemberId().toLowerCase().equals(lowerquery) || // If a memberid while looping through is equal to the query in lowercase,
                m.getMemberName().toLowerCase().contains(lowerquery)) { // OR the lowercase query matches a part of the members name in lowercase.

                System.out.println(m); // Print the matching member.
                found = true; // Change the found boolean to true.
            }
        }
        if (!found) { // If found = false meaning there are no matching search results.
            System.out.println("No members found matching: " + query); // Print not found message.
        }
    }

    public void displayFacilities() { // Method to list facilities.
        System.out.println("\n Sports Facilities: "); // Print title.
        for (Facility f : facilities) { // Loops through facilities.
            System.out.println(f); // Prints each facility that it loops through.
        }
    }

    public String[] getTimeSlots() { // Getter method for all timeslots not just singular like in the Booking class.
        return Time_Slots; // Return timeslots array.
    }

    public boolean bookFacility(String memberId, String facilityId, String date, String timeslot) {
        if (!memberExists(memberId)) { // Check that the member exists.
            System.out.println("Error: Member ID " + memberId + " does not exist."); // If not print error message.
            return false; // Return failure.
        }

        if (!facilityExists(facilityId)) { // Check that the facility exists.
            System.out.println("Error: Facility " + facilityId + " does not exist."); // If not print error message.
            return false; // Return failure.
        }

        for (Booking b : bookings) { // Loops through bookings arraylist.
            if (b.getFacilityID().equalsIgnoreCase(facilityId) && // If any of the facility ids match the attempted booking facility (they will)
            b.getDate().equals(date) && // AND if the date of any of the bookings match the attempted booking date
            b.getTimeSlot().equals(timeslot)); { // AND if the timeslot of any of the bookings is also the same as the attempted booking.

            System.out.println("Error: Facility " + facilityId + " is already booked on " + date + " at " + timeslot + "."); // Print booking error message.
            return false; // Returns false booking attempt.
        }
    }

    // Else
    String bookingId = "B" + String.format("%03d", bookings.size() + 1); // Generate BookingID with correct format (B as prefix) as it gets the current bookings.size() and + 1to get the next ID number.
    Booking newBooking = new Booking(bookingId, memberId, facilityId, date, timeslot); // Create booking object with all details.
    bookings.add(newBooking); // Add the object to the bookings array list.

    System.out.println("\nBooking confirmed."); // Print booking confirmation title.
    System.out.println(newBooking); // Prints the booking details.
    return true; // Success.
}

public void viewAvailability(String facilityId, String date) { // View availability method.
        if (!facilityExists(facilityId)) { // Checks if the facility exists.
            System.out.println("Error: Facility ID " + facilityId + "does not exist."); // Print error message.
            return; // Exit the method.
        }

        // If the facility does exist.
        System.out.println("\nAvailability for " + facilityId + " on " + date + ".");
        for (String slot : Time_Slots) {
            boolean isBooked = false; // Created boolean isBooked and assigned false to it to track the booking status.
            for (Booking b : bookings) {
                if (b.getFacilityID().equalsIgnoreCase(facilityId) && // If any of the facility ids match the queried facility (they will)
                b.getDate().equals(date) && // AND if the date of any of the bookings match the queried date
                b.getTimeSlot().equals(slot)) { // AND if the timeslot of any of the bookings is also the same as the queried details.
                isBooked = true; // isBooked boolean is marked as true meaning the entered details are booked.
                break; // Stops the loop.
            }
        }
        System.out.println(slot + " : " + (isBooked ? "[Booked]" : "[Available]")); // Displays the queried booking slot and then the ? is the isBooked = true option meaning if
        // isBooked = true then [Booked] will be printed and the colon : seperates the true and false options meaning if isBooked = false [Available] is printed.
    }
}

public Member getMemberbyId(String memberId) { // Method to find and return a Member by ID.
        for (Member m : members) { // Loop through the member list.
            if (m.getMemberId().equalsIgnoreCase(memberId)) { // Check if the ID matches the inputted one.
                return m; // Return the matching Member ID to the one signing in.
            }
        }
        return null; // Return nothing if the member ID is not found.
}

private boolean memberExists(String memberId) { // Member exist method.
    for (Member m : members) { // Loops through the members arraylist.
        if (m.getMemberId().equalsIgnoreCase(memberId)) { // Check if the IDs match without case sensitivity.
            return true; // True and member does exist.
        }
    }
    return false; // False and member not found.
}

private boolean facilityExists(String facilityId) { // Facility exist method.
    for (Facility f : facilities) { // Loops through the facilities arraylist.
         if (f.getFacilityID().equalsIgnoreCase(facilityId)) { // Check if the IDs match without case sensitivity.
            return true; // True and facility does exist.
         }
    }
    return false; // False and facility not found.
}
}