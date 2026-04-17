package Project;


/**
 * AIModel
 *
 * A class that represents a single AI model subscription product.
 * It holds the four core pieces of information about the model:
 * its name, its per-token pricing, how many parameters it has,
 * and the size of its context window.
 *
 * This class acts as the parent for PersonalPlan and ProPlan.
 *
 * @version 1.0
 */
public class AIModel {

    // The name of this AI model, 
    private String modelName;

    // Price charged per 1 lakh (100,000) tokens, in Nepali Rupees
    private double price;

    // How many billion parameters the model was trained with
    private int parameterCount;

    // The maximum number of tokens the model can handle in one go (e.g. "128K")
    private String contextWindow;

    // -----------------------------------------------------------------------
    // Constructor
    // -----------------------------------------------------------------------

    /**
     * Sets up a new AIModel using all four required pieces of information.
     *
     * @param modelName      What the model is called
     * @param price          Cost per 1 lakh tokens in NPR
     * @param parameterCount Size of the model in billions of parameters
     * @param contextWindow  How large the context window is (e.g. "64K")
     */
    public AIModel(String modelName, double price, int parameterCount, String contextWindow) {
        this.modelName      = modelName;
        this.price          = price;
        this.parameterCount = parameterCount;
        this.contextWindow  = contextWindow;
    }

    // -----------------------------------------------------------------------
    // Getters
    // -----------------------------------------------------------------------

    /** Returns the model name. */
    public String getModelName() { return modelName; }

    /** Returns the price per 1 lakh tokens in NPR. */
    public double getPrice() { return price; }

    /** Returns the parameter count in billions. */
    public int getParameterCount() { return parameterCount; }

    /** Returns the context window size. */
    public String getContextWindow() { return contextWindow; }

    // -----------------------------------------------------------------------
    // Display
    // -----------------------------------------------------------------------

    /**
     * Builds and returns a readable summary of this model's details.
     * Subclasses call this via super.display() and then add their own info.
     *
     * @return A formatted multi-line String of all attributes
     */
    public String display() {
        return "Model Name     : " + modelName
             + "\nPrice (NPR/1L) : Rs. " + price
             + "\nParameters     : " + parameterCount + "B"
             + "\nContext Window : " + contextWindow;
    }
}