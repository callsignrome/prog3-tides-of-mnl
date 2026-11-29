/**
 *                       Appears when the vessel lacks the cargo space to load or lacks enough goods to sell.
 */
public class InsufficientInventoryException extends TradeException {
    /**
     * Constructs an InsufficientInventoryException with the given error message.
     *
     * @param message    explanation of the inventory/capacity error
     */
    public InsufficientInventoryException(String message) {
        super(message);
    }
}
