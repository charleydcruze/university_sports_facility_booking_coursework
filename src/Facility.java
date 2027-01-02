public class Facility {
    private String FacilityID; // Primary key.
    private String FacilityName;
    private String FacilityType; // Facility type or category.

    // Constructor
    public Facility(String FacilityID, String FacilityName, String FacilityType){
        this.FacilityID = FacilityID;
        this.FacilityName = FacilityName;
        this.FacilityType = FacilityType;
    }

    // Get FacilityID.
    public String getFacilityID() {
        return FacilityID;
    }

    // Get FacilityName.
    public String getFacilityName() {
        return FacilityName;
    }

    // Get FacilityType.
    public String getFacilityType() {
        return FacilityType;
    }

    @Override
    public String toString() {
        return "ID: " + FacilityID + " | Name: " + FacilityName + " | Type: " + FacilityType;
    }
    
    public String toFileString() {
        return FacilityID + "," + FacilityName + "," + FacilityType;
    }

}