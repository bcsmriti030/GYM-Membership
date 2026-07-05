// PremiumMember.java - Subclass of GymMember
public class PremiumMember extends GymMember {
    // Private attributes
    private final double premiumCharge;
    private String personalTrainer;
    private boolean isFullPayment;
    private double paidAmount;
    private double discountAmount;

    // Constructor
    public PremiumMember(int id, String name, String location, String phone, String email, 
                        String gender, String DOB, String membershipStartDate, String personalTrainer) {
        // Call to superclass constructor
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        
        // Initialize specific attributes
        this.premiumCharge = 50000.0;
        this.personalTrainer = personalTrainer;
        this.isFullPayment = false;
        this.membershipType = "Premium";
        this.paidAmount = 0;
        this.discountAmount = 0;
    }

    // Accessor methods
    public double getPremiumCharge() {
        return premiumCharge;
    }

    public String getPersonalTrainer() {
        return personalTrainer;
    }

    public boolean getIsFullPayment() {
        return isFullPayment;
    }

    public double getPaidAmount() {
        return paidAmount;
    }

    public double getDiscountAmount() {
        return discountAmount;
    }

    // Implementation of abstract method markAttendance
    @Override
    public void markAttendance() {
        this.attendance++;
        this.loyaltyPoints += 5;
    }

    // Method to pay due amount
    public String payDueAmount(double amount) {
        // Check if payment is already full
        if (this.isFullPayment) {
            return "Payment is already complete. No due amount.";
        }
        
        // Calculate total paid amount after adding this payment
        double totalPaid = this.paidAmount + amount;
        
        // Check if total paid exceeds the premium charge
        if (totalPaid > this.premiumCharge) {
            return "Payment exceeds the premium charge. Maximum amount payable: " + 
                  (this.premiumCharge - this.paidAmount);
        }
        
        // Update paid amount
        this.paidAmount = totalPaid;
        
        // Check if payment is now complete
        if (this.paidAmount == this.premiumCharge) {
            this.isFullPayment = true;
        }
        
        // Calculate remaining amount
        double remainingAmount = this.premiumCharge - this.paidAmount;
        
        return "Payment successful. Remaining amount to be paid: " + remainingAmount;
    }

    // Method to calculate discount
    public void calculateDiscount() {
        if (this.isFullPayment) {
            // 10% discount for full payment
            this.discountAmount = 0.1 * this.premiumCharge;
            System.out.println("Discount calculated successfully. Discount amount: " + this.discountAmount);
        } else {
            System.out.println("No discount available. Complete the full payment to avail discount.");
        }
    }

    // Method to revert premium member
    public void revertPremiumMember() {
        // Call resetMember from super class
        resetMember();
        
        // Reset specific attributes
        this.personalTrainer = "";
        this.isFullPayment = false;
        this.paidAmount = 0;
        this.discountAmount = 0;
    }

    // Display method
    @Override
    public String display() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.display());
        sb.append("Personal Trainer: ").append(personalTrainer).append("\n");
        sb.append("Paid Amount: ").append(paidAmount).append("\n");
        sb.append("Full Payment: ").append(isFullPayment ? "Yes" : "No").append("\n");

        double remainingAmount = premiumCharge - paidAmount;
        sb.append("Remaining Amount: ").append(remainingAmount).append("\n");

        if (isFullPayment) {
            sb.append("Discount Amount: ").append(discountAmount).append("\n");
        }

        return sb.toString();
    }
}