package Project2;

/**
 * PersonalPlan - Child class of AIModel for individual/recreational users.
 * Users have a token-based quota; tokens are consumed each time a prompt
 * is entered and can be topped up via the purchase method.
 *
 * @author Rashmi Sah
 * @version 2.0 (Milestone 2)
 */
public class PersonalPlan extends AIModel {

    // ---------------------------------------------------------------
    // Attribute
    // ---------------------------------------------------------------
    private int availableTokens;  // token quota remaining (replaces "prompts")

    // ---------------------------------------------------------------
    // Constructor
    // ---------------------------------------------------------------
    /**
     * Creates a PersonalPlan with the given model details and an initial
     * token quota.
     *
     * @param modelName       name of the AI model
     * @param price           price in NPR per 1 Lakh tokens
     * @param parameter       parameter count in billions
     * @param contextWindow   context window size (e.g. "64K")
     * @param availableTokens initial token quota
     */
    public PersonalPlan(String modelName, double price, int parameter,
                        String contextWindow, int availableTokens) {
        super(modelName, price, parameter, contextWindow);
        this.availableTokens = availableTokens;
    }

    // ---------------------------------------------------------------
    // Accessor
    // ---------------------------------------------------------------
    /** @return the number of tokens remaining in the quota */
    public int getAvailableTokens() { return availableTokens; }

    // ---------------------------------------------------------------
    // Methods
    // ---------------------------------------------------------------
    /**
     * Purchases additional tokens and adds them to the quota.
     * Returns a message confirming the purchase, or an error message
     * if the value is not positive.
     *
     * @param tokens the number of tokens to purchase
     * @return result message
     */
    public String purchase(int tokens) {
        if (tokens <= 0) {
            return "Invalid input. Please enter a positive value or upgrade to a Pro Plan.";
        }
        availableTokens += tokens;
        return tokens + " tokens purchased. Available tokens: " + availableTokens;
    }

    /**
     * Processes a user prompt.
     * Uses the parent calculateTotalToken() to compute token cost,
     * checks the quota, deducts tokens, and returns a status message.
     *
     * @param promptText           the text entered by the user
     * @param expectedOutputTokens the anticipated number of output tokens
     * @return result message with token usage details or error description
     */
    public String enterPrompt(String promptText, int expectedOutputTokens) {
        int consumed;
        try {
            consumed = calculateTotalToken(promptText, expectedOutputTokens);
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }

        if (consumed > availableTokens) {
            return "Monthly plan limit reached. You need " + consumed
                 + " tokens but only " + availableTokens + " remain. "
                 + "Please purchase more tokens.";
        }

        availableTokens -= consumed;
        return "Prompt accepted.\n"
             + "  Prompt   : " + promptText + "\n"
             + "  Tokens used: " + consumed + "\n"
             + "  Tokens remaining: " + availableTokens;
    }

    // ---------------------------------------------------------------
    // display (overrides abstract method)
    // ---------------------------------------------------------------
    /**
     * Returns a formatted string of all plan details, including the
     * parent class attributes and the available token count.
     * Calls the parent display implicitly via super fields (parent is abstract,
     * so we compose the parent portion manually).
     *
     * @return formatted plan details as a String
     */
    @Override
    public String display() {
        return "Plan Type      : Personal Plan\n"
             + "Model Name     : " + getModelName()     + "\n"
             + "Price (NPR)    : Rs. " + getPrice()     + " / 1 Lakh tokens\n"
             + "Parameters     : " + getParameter()     + " Billion\n"
             + "Context Window : " + getContextWindow() + "\n"
             + "Avail. Tokens  : " + availableTokens    + " tokens";
    }
}