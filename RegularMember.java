/**
 * CONCRETE CLASS: RegularMember
 * Represents a regular gym member with basic membership features.
 * Extends GymMember class with plan management and upgrade functionality.
 *
 * @author Akriti Shrestha
 */
public class RegularMember extends GymMember {
    private final int attendanceLimit = 30;
    private boolean isEligibleForUpgrade;
    private String removalReason;
    private String referralSource;
    private String plan;
    private double price;

    /**
     * Constructor for RegularMember
     * @param id Member ID
     * @param name Member name
     * @param location Member location
     * @param phone Member phone number
     * @param email Member email
     * @param gender Member gender
     * @param DOB Date of birth
     * @param membershipStartDate Membership start date
     * @param referralSource Source of referral
     */
    public RegularMember(int id, String name, String location, String phone, String email,
                        String gender, String DOB, String membershipStartDate, String referralSource) {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.isEligibleForUpgrade = false;
        this.removalReason = "";
        this.referralSource = referralSource;
        this.plan = "basic";
        this.price = 6500;
    }

    // Accessor methods
    public int getAttendanceLimit() { return attendanceLimit; }
    public boolean isEligibleForUpgrade() { return isEligibleForUpgrade; }
    public String getRemovalReason() { return removalReason; }
    public String getReferralSource() { return referralSource; }
    public String getPlan() { return plan; }
    public double getPrice() { return price; }

    // Setter methods
    public void setPlan(String plan) { this.plan = plan; }
    public void setPrice(double price) { this.price = price; }
    public void setRemovalReason(String reason) { this.removalReason = reason; }
    public void setIsEligibleForUpgrade(boolean status) { this.isEligibleForUpgrade = status; }

    /**
     * Implementation of abstract method to mark attendance
     * Increments attendance and adds loyalty points
     */
    @Override
    public void markAttendance() {
        this.attendance++;
        this.loyaltyPoints += 5;
        
        // Check eligibility for upgrade
        if (this.attendance >= attendanceLimit) {
            this.isEligibleForUpgrade = true;
        }
    }

    /**
     * Gets the price for a specific plan
     * @param plan The plan to get price for
     * @return The price of the plan, or -1 if invalid
     */
    public double getPlanPrice(String plan) {
        switch (plan.toLowerCase()) {
            case "basic":
                return 6500;
            case "standard":
                return 12500;
            case "deluxe":
                return 18500;
            default:
                return -1;
        }
    }

    /**
     * Upgrades the member's plan
     * @param newPlan The new plan to upgrade to
     * @return Status message
     */
    public String upgradePlan(String newPlan) {
        if (!isEligibleForUpgrade) {
            return "Member is not eligible for upgrade. Need to attend " + 
                   (attendanceLimit - attendance) + " more sessions.";
        }

        if (newPlan.equalsIgnoreCase(this.plan)) {
            return "Member is already subscribed to this plan.";
        }

        double newPrice = getPlanPrice(newPlan);
        if (newPrice == -1) {
            return "Invalid plan selected.";
        }

        this.plan = newPlan;
        this.price = newPrice;
        return "Plan upgraded successfully to " + newPlan + ".";
    }

    /**
     * Reverts the member to default state
     * @param reason Reason for removal
     */
    public void revertRegularMember(String reason) {
        super.resetMember();
        this.isEligibleForUpgrade = false;
        this.plan = "basic";
        this.price = 6500;
        this.removalReason = reason;
    }

    /**
     * Displays regular member details
     */
    @Override
    public void display() {
        super.display();
        System.out.println("Plan: " + plan);
        System.out.println("Price: " + price);
        if (!removalReason.isEmpty()) {
            System.out.println("Removal Reason: " + removalReason);
        }
    }
}