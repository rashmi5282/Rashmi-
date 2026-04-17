package Project;

/**
 * ProPlan
 *
 * Represents a professional (team) subscription to an AI model.
 * Extends AIModel by managing team member slots — each time a
 * member is added a slot is consumed, and removing a member frees
 * one slot back up.
 *
 * @version 1.0
 */
public class ProPlan extends AIModel {

    // Number of team slots still available on this plan
    private int availableSlots;

    // -----------------------------------------------------------------------
    // Constructor
    // -----------------------------------------------------------------------

    /**
     * Creates a ProPlan subscription.
     * The first four arguments are forwarded to AIModel.
     *
     * @param modelName      Name of the AI model
     * @param price          Price per 1 lakh tokens in NPR
     * @param parameterCount Model size in billions of parameters
     * @param contextWindow  Context window size string
     * @param availableSlots How many team slots come with this plan
     */
    public ProPlan(String modelName, double price,
                   int parameterCount, String contextWindow,
                   int availableSlots) {
        super(modelName, price, parameterCount, contextWindow);
        this.availableSlots = availableSlots;
    }

    // -----------------------------------------------------------------------
    // Getter
    // -----------------------------------------------------------------------

    /** Returns the number of team slots still available. */
    public int getAvailableSlots() { return availableSlots; }

    // -----------------------------------------------------------------------
    // Slot management
    // -----------------------------------------------------------------------

    /**
     * Adds a named team member to the plan, using up one slot.
     * Prints an error if no slots remain.
     *
     * @param memberName The name of the team member being added
     */
    public void addTeamMember(String memberName) {
        if (availableSlots <= 0) {
            System.out.println("Error: no slots available. Cannot add " + memberName + ".");
        } else {
            availableSlots--;
            System.out.println(memberName + " added. Slots remaining: " + availableSlots);
        }
    }

    /**
     * Removes a named team member, freeing up one slot.
     *
     * @param memberName The name of the team member being removed
     */
    public void removeTeamMember(String memberName) {
        availableSlots++;
        System.out.println(memberName + " removed. Slots available: " + availableSlots);
    }

    // -----------------------------------------------------------------------
    // Display (overrides AIModel)
    // -----------------------------------------------------------------------

    /**
     * Returns a summary of the ProPlan, including the parent class
     * details plus the current number of available team slots.
     *
     * @return Formatted String with all plan details
     */
    @Override
    public String display() {
        return super.display()
             + "\nPlan Type      : Pro Plan"
             + "\nAvailable Slots: " + availableSlots;
    }
}