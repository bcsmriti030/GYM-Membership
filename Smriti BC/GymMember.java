// GymMember.java - Abstract parent class
public abstract class GymMember {
    // Protected attributes
    protected int id;
    protected String name;
    protected String location;
    protected String phone;
    protected String email;
    protected String gender;
    protected String DOB;
    protected String membershipStartDate;
    protected String membershipType;
    protected int attendance;
    protected double loyaltyPoints;
    protected boolean activeStatus;
    

    // Constructor
    public GymMember(int id, String name, String location, String phone, String email, 
                     String gender, String DOB, String membershipStartDate) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.phone = phone;
        this.email = email;
        this.gender = gender;
        this.DOB = DOB;
        this.membershipStartDate = membershipStartDate;
        this.attendance = 0;
        this.loyaltyPoints = 0;
        this.activeStatus = false;
    }

    // Accessor methods
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public String getGender() {
        return gender;
    }

    public String getDOB() {
        return DOB;
    }

    public String getMembershipStartDate() {
        return membershipStartDate;
    }

    public int getAttendance() {
        return attendance;
    }

    public double getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public boolean getActiveStatus() {
        return activeStatus;
    }
    
    public String getMembershipType() {
        return membershipType;
    }

    // Abstract method for marking attendance
    public abstract void markAttendance();

    // Method to activate membership
    public void activateMembership() {
        this.activeStatus = true;
        System.out.println("Membership activated for " + name);
    }

    // Method to deactivate membership
    public void deactivateMembership() {
        if (!activeStatus) {
            System.out.println("Membership is already deactivated for " + name);
            return;
        }
        this.activeStatus = false;
        System.out.println("Membership deactivated for " + name);
    }

    // Method to reset member
    public void resetMember() {
        this.activeStatus = false;
        this.attendance = 0;
        this.loyaltyPoints = 0;
    }

    // Display method
    public String display() {
    	 return "Member ID: " + id + "\n" +
    	           "Name: " + name + "\n" +
    	           "Location: " + location + "\n" +
    	           "Phone: " + phone + "\n" +
    	           "Email: " + email + "\n" +
    	           "Gender: " + gender + "\n" +
    	           "Date of Birth: " + DOB + "\n" +
    	           "Membership Type: " + membershipType + "\n" +
    	           "Membership Start Date: " + membershipStartDate + "\n" +
    	           "Attendance: " + attendance + "\n" +
    	           "Loyalty Points: " + loyaltyPoints + "\n" +
    	           "Active Status: " + (activeStatus ? "Active" : "Inactive") + "\n";
    }
}