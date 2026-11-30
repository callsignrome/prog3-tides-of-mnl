/**
 *                       Serves as the base checked exception for both the trade and travel rule violations within the game.
 */
public class TradeException extends Exception {
    /**
     * Constructs a TradeException with the given error message.
     * Pre requisite: The message is a non-null descriptive string.
     * Post condition: An instance of the TradeException should be created.
     *
     * @param message    explanation of why the action had failed.
     */
    public TradeException(String message) {
        super(message);
    }
}
