package Project;

/**
 * PersonalPlan
 *
 * Represents a personal (individual) subscription to an AI model.
 * Extends AIModel by tracking a monthly prompt quota — the number
 * of prompts the subscriber is allowed to send each month.
 *
 * Negative quota values are rejected to keep data valid.
 *
 * @version 1.0
 */
public class PersonalPlan extends AIModel {

    // How many prompts the subscriber still has left this month
    private int monthlyQuota;

    // -----------------------------------------------------------------------
    // Constructor
    // -----------------------------------------------------------------------

    /**
     * Creates a PersonalPlan subscription.
     * The first four arguments are passed up to AIModel.
     *
     * @param modelName      Name of the AI model
     * @param price          Price per 1 lakh tokens in NPR
     * @param parameterCount Model size in billions of parameters
     * @param contextWindow  Context window size string
     * @param monthlyQuota   Starting number of prompts for this month
     */
    public PersonalPlan(String modelName, double price,
                        int parameterCount, String contextWindow,
                        int monthlyQuota) {
        super(modelName, price, parameterCount, contextWindow);
        setMonthlyQuota(monthlyQuota);
    }

    // -----------------------------------------------------------------------
    // Getter
    // -----------------------------------------------------------------------

    /** Returns how many prompts are left in the monthly quota. */
    public int getMonthlyQuota() { return monthlyQuota; }

    // -----------------------------------------------------------------------
    // Quota management
    // -----------------------------------------------------------------------

    /**
     * Sets the monthly quota to a new value.
     * Rejects any value below zero and prints an error instead.
     *
     * @param value The quota to apply; must be zero or above
     */
    public void setMonthlyQuota(int value) {
        if (value < 0) {
            System.out.println("Error: prompt quota cannot be a negative number. "
                             + "Please enter zero or a positive value.");
        } else {
            this.monthlyQuota = value;
        }
    }

    // -----------------------------------------------------------------------
    // Display (overrides AIModel)
    // -----------------------------------------------------------------------

    /**
     * Returns a summary of the PersonalPlan, including everything from
     * the parent class plus the remaining monthly quota.
     *
     * @return Formatted String with all plan details
     */
    @Override
    public String display() {
        return super.display()
             + "\nPlan Type      : Personal Plan"
             + "\nQuota Remaining: " + monthlyQuota + " prompt(s)";
    }
}