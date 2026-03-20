/**
 * Subclass of GymMember for premium gym members
 * Handles premium membership specific functionality
 */
public class PremiumMember extends GymMember {
    private final double premiumCharge = 50000;
    private String personalTrainer;
    private boolean isFullPayment;
    private double paidAmount;
    private double discountAmount;

    /**
     * Constructor for PremiumMember
     * @param id Member ID
     * @param name Member name
     * @param location Member location
     * @param phone Member phone number
     * @param email Member email
     * @param gender Member gender
     * @param DOB Date of birth
     * @param membershipStartDate Membership start date
     * @param personalTrainer Name of personal trainer
     */
    public PremiumMember(int id, String name, String location, String phone, String email,
                        String gender, String DOB, String membershipStartDate, String personalTrainer) {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.personalTrainer = personalTrainer;
        this.isFullPayment = false;
        this.paidAmount = 0;
        this.discountAmount = 0;
    }

    // Accessor methods
    public double getPremiumCharge() { return premiumCharge; }
    public String getPersonalTrainer() { return personalTrainer; }
    public boolean isFullPayment() { return isFullPayment; }
    public double getPaidAmount() { return paidAmount; }
    public double getDiscountAmount() { return discountAmount; }

    /**
     * Implementation of abstract method to mark attendance
     * Increments attendance and adds loyalty points
     */
    @Override
    public void markAttendance() {
        this.attendance++;
        this.loyaltyPoints += 5;
    }

    /**
     * Processes payment for premium membership
     * @param amount Amount to be paid
     * @return Status message
     */
    public String payDueAmount(double amount) {
        if (this.isFullPayment) {
            return "Payment already completed.";
        }

        double newTotal = this.paidAmount + amount;
        if (newTotal > premiumCharge) {
            return "Payment amount exceeds the premium charge.";
        }

        this.paidAmount = newTotal;
        this.isFullPayment = (this.paidAmount == premiumCharge);
        
        double remainingAmount = premiumCharge - this.paidAmount;
        return "Payment successful. Remaining amount: " + remainingAmount;
    }

    /**
     * Calculates discount for premium members
     * Applies 10% discount for full payment
     */
    public void calculateDiscount() {
        if (this.isFullPayment) {
            this.discountAmount = premiumCharge * 0.10;
        } else {
            this.discountAmount = 0;
        }
    }

    /**
     * Reverts the member to default state
     */
    public void revertPremiumMember() {
        super.resetMember();
        this.personalTrainer = "";
        this.isFullPayment = false;
        this.paidAmount = 0;
        this.discountAmount = 0;
    }

    /**
     * Displays premium member details
     */
    @Override
    public void display() {
        super.display();
        System.out.println("Personal Trainer: " + personalTrainer);
        System.out.println("Paid Amount: " + paidAmount);
        System.out.println("Full Payment Status: " + (isFullPayment ? "Yes" : "No"));
        System.out.println("Remaining Amount: " + (premiumCharge - paidAmount));
        if (isFullPayment) {
            System.out.println("Discount Amount: " + discountAmount);
        }
    }
}