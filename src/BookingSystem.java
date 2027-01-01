

// Booking system for booking facilities in the university sports centre.
public class BookingSystem {
    private ArrayList<Member> members; // Arraylist of members.
    private ArrayList<Facility> Facilities; // Arraylist of facilities.
    private ArrayList<Booking> bookings;

// Constants: Timeslots and Filenames.

    // Defines a string array for the time slots throughout the day from 09:00 to 17:00.
    private final String[] Time_Slots = {
            "09:00-10:00", "10:00-11:00", "11:00-12:00", "12:00-13:00", "13:00-14:00", "14:00-15:00", "15:00-16:00", "16:00-17:00"
    };

    // Defines txt filenames.
    private final String Members_File = "members.txt"; // Members file.
    private final String Facilities_File = "facilties.txt"; // Facilities file.
    private final String Bookings_File = "bookings.txt"; // Bookings file.


    // Constructor
    public BookingSystem() {
        members = new ArrayList<>(); // Initialise the members arraylist.
        facilities = new ArrayList<>(); // Initialise the facilities arraylist.
        bookings = new ArrayList<>(); // Initialise the bookings arraylist.
    }


}