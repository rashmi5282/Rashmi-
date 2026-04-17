package Project2;

/**
 * AIModel - Abstract parent class representing an AI subscription model.
 * Demonstrates OOP abstraction principle.
 *
 * @author Rashmi Sah
 * @version 2.0 (Milestone 2)
 */
public abstract class AIModel {

    // ---------------------------------------------------------------
    // Attributes
    // ---------------------------------------------------------------
    private String modelName;
    private double price;          // price in NPR per 1 Lakh tokens
    private int    parameter;      // model parameter count in billions
    private String contextWindow;  // context window size, e.g. "64K"

    // ---------------------------------------------------------------
    // Constructor
    // ---------------------------------------------------------------
    /**
     * Initialises all four attributes of an AIModel.
     *
     * @param modelName     name of the AI model
     * @param price         price in NPR per 1 Lakh tokens
     * @param parameter     parameter count in billions
     * @param contextWindow context window size as a text value (e.g. "64K")
     */
    public AIModel(String modelName, double price, int parameter, String contextWindow) {
        this.modelName     = modelName;
        this.price         = price;
        this.parameter     = parameter;
        this.contextWindow = contextWindow;
    }

    // ---------------------------------------------------------------
    // Accessor / Getter Methods
    // ---------------------------------------------------------------
    /** @return the name of the AI model */
    public String getModelName()     { return modelName; }

    /** @return the price per 1 Lakh tokens in NPR */
    public double getPrice()         { return price; }

    /** @return the parameter count in billions */
    public int getParameter()        { return parameter; }

    /** @return the context window size */
    public String getContextWindow() { return contextWindow; }

    // ---------------------------------------------------------------
    // Abstract Methods
    // ---------------------------------------------------------------
    /**
     * Returns a formatted string of this model's details.
     * Subclasses must override and extend this method.
     *
     * @return String containing model details
     */
    public abstract String display();

    // ---------------------------------------------------------------
    // calculateTotalToken
    // ---------------------------------------------------------------
    /**
     * Calculates the total number of tokens required for a prompt.
     * Input tokens are estimated by splitting promptText on whitespace.
     * Throws IllegalArgumentException if totalTokens exceeds the
     * numeric value of the context window (parsed from contextWindow field).
     *
     * @param promptText           the text entered by the user
     * @param expectedOutputTokens the anticipated number of output tokens
     * @return total token count (input + output)
     * @throws IllegalArgumentException if totalTokens exceeds context window
     */
    public int calculateTotalToken(String promptText, int expectedOutputTokens) {
        int inputTokens = promptText.trim().isEmpty() ? 0
                        : promptText.trim().split("\\s+").length;
        int totalTokens = inputTokens + expectedOutputTokens;

        // Parse numeric part of contextWindow, e.g. "64K" -> 64000, "128" -> 128
        int windowLimit = parseContextWindow(contextWindow);

        if (totalTokens > windowLimit) {
            throw new IllegalArgumentException(
                "Total tokens (" + totalTokens + ") exceed the context window ("
                + contextWindow + " = " + windowLimit + " tokens)."
            );
        }
        return totalTokens;
    }

    /**
     * Parses the contextWindow string to a numeric token count.
     * Supports suffixes K (thousands) and M (millions).
     *
     * @param cw the context window string, e.g. "64K", "128K", "1M"
     * @return numeric token limit
     */
    private int parseContextWindow(String cw) {
        cw = cw.trim().toUpperCase();
        try {
            if (cw.endsWith("K")) {
                return (int)(Double.parseDouble(cw.replace("K", "")) * 1_000);
            } else if (cw.endsWith("M")) {
                return (int)(Double.parseDouble(cw.replace("M", "")) * 1_000_000);
            } else {
                return Integer.parseInt(cw);
            }
        } catch (NumberFormatException e) {
            return Integer.MAX_VALUE; // unknown format — no limit enforced
        }
    }
}