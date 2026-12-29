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
    public String getMemberID() {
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
}

