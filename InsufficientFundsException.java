/**
 *                       Appears when the merchant does not have enough gold in order to complete a purchase.
 */
public class InsufficientFundsException extends TradeException {
    /**
     * Constructs an InsufficientFundsException with the given error message.
     *
     * @param message    explanation of the lack of funds
     */
    public InsufficientFundsException(String message) {
        super(message);
    }
}
