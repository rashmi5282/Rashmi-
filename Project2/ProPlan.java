package Project2;

import java.util.ArrayList;

/**
 * ProPlan - Child class of AIModel for team/professional users.
 * Provides unlimited prompts within the context window and supports
 * adding/removing named team members up to an available slot limit.
 *
 * @author Rashmi Sah
 * @version 2.0 (Milestone 2)
 */
public class ProPlan extends AIModel {

    // ---------------------------------------------------------------
    // Attribute
    // ---------------------------------------------------------------
    private int availableSlots;  // number of team member slots remaining

    // ---------------------------------------------------------------
    // Constructor
    // ---------------------------------------------------------------
    /**
     * Creates a ProPlan with the given model details and an initial
     * number of team member slots.
     *
     * @param modelName     name of the AI model
     * @param price         price in NPR per 1 Lakh tokens
     * @param parameter     parameter count in billions
     * @param contextWindow context window size (e.g. "128K")
     * @param availableSlots initial number of team member slots
     */
    public ProPlan(String modelName, double price, int parameter,
                   String contextWindow, int availableSlots) {
        super(modelName, price, parameter, contextWindow);
        this.availableSlots = availableSlots;
    }

    // ---------------------------------------------------------------
    // Accessor
    // ---------------------------------------------------------------
    /** @return the number of available team member slots */
    public int getAvailableSlots() { return availableSlots; }

    // ---------------------------------------------------------------
    // Methods
    // ---------------------------------------------------------------
    /**
     * Adds a team member if slots are available.
     *
     * @param memberName the name of the team member to add
     * @return result message
     */
    public String addTeamMember(String memberName) {
        if (availableSlots <= 0) {
            return "Error: No available slots. Cannot add " + memberName + ".";
        }
        availableSlots--;
        return memberName + " added to the team. Slots remaining: " + availableSlots;
    }

    /**
     * Removes a team member and frees a slot.
     *
     * @param memberName the name of the team member to remove
     * @return result message
     */
    public String removeTeamMember(String memberName) {
        availableSlots++;
        return memberName + " removed from the team. Slots remaining: " + availableSlots;
    }

    /**
     * Processes a user prompt.
     * Validates against the context window but does NOT deduct tokens
     * (Pro Plan has unlimited usage).
     *
     * @param promptText           the text entered by the user
     * @param expectedOutputTokens the anticipated number of output tokens
     * @return result message
     */
    public String enterPrompt(String promptText, int expectedOutputTokens) {
        int consumed;
        try {
            consumed = calculateTotalToken(promptText, expectedOutputTokens);
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
        return "Prompt accepted (Pro Plan — unlimited).\n"
             + "  Prompt   : " + promptText + "\n"
             + "  Tokens used this call: " + consumed + "\n"
             + "  Token deduction: None";
    }

    // ---------------------------------------------------------------
    // display (overrides abstract method)
    // ---------------------------------------------------------------
    /**
     * Returns a formatted string of all plan details, including parent
     * class attributes and the available team slot count.
     *
     * @return formatted plan details as a String
     */
    @Override
    public String display() {
        return "Plan Type      : Pro Plan\n"
             + "Model Name     : " + getModelName()     + "\n"
             + "Price (NPR)    : Rs. " + getPrice()     + " / 1 Lakh tokens\n"
             + "Parameters     : " + getParameter()     + " Billion\n"
             + "Context Window : " + getContextWindow() + "\n"
             + "Team Slots     : " + availableSlots     + " slot(s) remaining";
    }
}