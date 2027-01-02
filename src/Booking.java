public class Booking {
    private String BookingID; // Primary key.
    private String MemberID; // Foreign key. The booking is made by a member and owned by a member.
    private String Date;
    private String TimeSlot; // Timeslots for booking facilities.
    private String FacilityID; // Foreign key. Each booking takes place in a facility.

    // Constructor
    public Booking(String BookingID, String MemberID, String FacilityID, String Date, String TimeSlot) {
        this.BookingID = BookingID;
        this.MemberID = MemberID;
        this.FacilityID = FacilityID;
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

    // Get FacilityID.
    public String getFacilityID() {
        return FacilityID;
    }

    @Override // Overide default with toString function.
    public String toString() {
    // By default unclear and unreadable data is printed so I use this custom format which overides the default behaivour
    // which is to just print the class name and memory address. The original format is inherited from Javas Object class.
        return "Booking ID: " + BookingID + " , Member ID: " + MemberID + // Format Booking ID and MemberID into clear format.
               " , Facility ID: " + FacilityID + " , Date: " + Date + // Formats Facility ID and date.
               " , Time: " + TimeSlot; // Format timeslot and return string.
    }

    // This is the same but for writing to files as the format will be slightly different due to lines being split by commas.
    // The toString format has comas, colons and such so this function uses a simpler format to keep data clean in .txt files.
    public String toFileString() {
        return BookingID + "," + MemberID + "," + FacilityID + "," + // Join ID attributes with commas.
               Date + "," + TimeSlot; // Join Date and TimeSlot with commas.
    }
    
}
