public class Booking {
    private String BookingID; // Primary key.
    private String MemberID; // Foreign key.
    private String Date;
    private String TimeSlot; // Timeslots for booking facilities.

    // Constructor
    public Booking(String BookingID, String MemberID, String Date, String TimeSlot){
        this.BookingID = BookingID;
        this.MemberID = MemberID;
        this.Date = Date;
        this.TimeSlot = TimeSlot;
    }

    // Get booking id function.
    public String getBookingID() {
        return BookingID;
    }

    // Get MemberID.
    public String getMemberID() {
        return MemberID;
    }

    // Get Date.
    public String getDate() {
        return Date;
    }

    // Get timeslot.
    public String getTimeSlot() {
        return TimeSlot;
    }

    
}
