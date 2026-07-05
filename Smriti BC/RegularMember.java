// RegularMember.java - Subclass of GymMember
public class RegularMember extends GymMember {
    // Private attributes
    private final int attendanceLimit;
    private boolean isEligibleForUpgrade;
    private String removalReason;
    private String referralSource;
    private String plan;
    private double price;

    // Constructor
    public RegularMember(int id, String name, String location, String phone, String email, 
                         String gender, String DOB, String membershipStartDate, String referralSource) {
        // Call to superclass constructor
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        
        // Initialize specific attributes
        this.attendanceLimit = 30;
        this.isEligibleForUpgrade = false;
        this.removalReason = "";
        this.referralSource = referralSource;
        this.plan = "basic";
        this.membershipType = "Regular";
        this.price = 6500;
    }

    // Accessor methods
    public int getAttendanceLimit() {
        return attendanceLimit;
    }

    public boolean getIsEligibleForUpgrade() {
        return isEligibleForUpgrade;
    }

    public String getRemovalReason() {
        return removalReason;
    }

    public String getReferralSource() {
        return referralSource;
    }

    public String getPlan() {
        return plan;
    }

    public double getPrice() {
        return price;
    }

    // Implementation of abstract method markAttendance
    @Override
    public void markAttendance() {
        this.attendance++;
        this.loyaltyPoints += 5;
        
        // Check if eligible for upgrade after attendance update
        if (this.attendance >= attendanceLimit) {
            this.isEligibleForUpgrade = true;
        }
    }

    // Method to get plan price
    public double getPlanPrice(String plan) {
        switch (plan.toLowerCase()) {
            case "basic":
                return 6500;
            case "standard":
                return 12500;
            case "deluxe":
                return 18500;
            default:
                return -1; // Invalid plan
        }
    }

    // Method to upgrade plan
    public String upgradePlan(String newPlan) {
        // Check if member is eligible for upgrade
        if (!isEligibleForUpgrade) {
            return "Not eligible for upgrade. Need to attend at least " + attendanceLimit + " times.";
        }
        
        // Check if trying to upgrade to the same plan
        if (this.plan.equalsIgnoreCase(newPlan)) {
            return "Already subscribed to " + newPlan + " plan.";
        }
        
        // Get price for the new plan
        double newPrice = getPlanPrice(newPlan);
        
        // Check if plan is valid
        if (newPrice == -1) {
            return "Invalid plan selected.";
        }
        
        // Update plan and price
        this.plan = newPlan.toLowerCase();
        this.price = newPrice;
        
        return "Plan upgraded to " + newPlan + " successfully. New price: " + newPrice;
    }

    // Method to revert regular member
    public void revertRegularMember(String removalReason) {
        // Call resetMember from super class
        resetMember();
        
        // Reset specific attributes
        this.isEligibleForUpgrade = false;
        this.plan = "basic";
        this.price = 6500;
        this.removalReason = removalReason;
    }

    // Display method
    @Override
    public String display() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.display());
        sb.append("Plan: ").append(plan).append("\n");
        sb.append("Price: ").append(price).append("\n");

        if (!removalReason.isEmpty()) {
            sb.append("Removal Reason: ").append(removalReason).append("\n");
        }

        return sb.toString();
    }

}