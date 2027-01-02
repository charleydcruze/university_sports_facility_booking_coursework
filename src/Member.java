public class Member {
    private String MemberID; // Primary key.
    private String MemberName;
    private String MemberEmail;
    private String TelephoneNumber;
    private String MembershipType; // Two different types of memebership either Student or Staff.

    // Constructor
    public Member(String MemberID, String MemberName, String MemberEmail, String TelephoneNumber, String MembershipType){
        this.MemberID = MemberID;
        this.MemberName = MemberName;
        this.MemberEmail = MemberEmail;
        this.TelephoneNumber = TelephoneNumber;
        this.MembershipType = MembershipType;
    }

    // Get member ID.
    public String getMemberId() {
        return MemberID;
    }

    // Get member name.
    public String getMemberName() {
        return MemberName;
    }

    // Get member email.
    public String getMemberEmail() {
        return MemberEmail;
    }

    // Get phone number.
    public String getTelephoneNumber() {
        return TelephoneNumber;
    }

    // Get membership type.
    public String getMembershipType() {
        return MembershipType;
    }

    @Override // Overide default with toString function.
    public String toString() {
        // By default unclear and unreadable data is printed so I use this custom format which overides the default behaivour
        // which is to just print the class name and memory address. The original format is inherited from Javas Object class.
        return "ID: " + MemberID + " , Name: " + MemberName + // Format MemberID and MemberName into clear format.
                " , Email: " + MemberEmail + " , Phone: " + TelephoneNumber + // Formats Email and TelephoneNumber.
                " , Type: " + MembershipType; // Format MembershipType.
    }

    // This is the same but for writing to files as the format will be slightly different due to lines being split by commas.
    // The toString format has comas, colons and such so this function uses a simpler format to keep data clean in .txt files.
    public String toFileString() {
        return MemberID + "," + MemberName + "," + MemberEmail + "," + // Join MemberID MemberName and MemberEmail with commas.
                TelephoneNumber + "," + MembershipType; // Join Telephone Number and Membership Type with commas.
    }
}

