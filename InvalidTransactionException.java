/**
 *                       Appears when a trade or travel action had violated a port rule or utilized an invalid input.
 */
public class InsufficientTransactionException extends TradeException {
    /**
     * Constructs an InsufficientTransactionException with the given error message.
     *
     * @param message    explanation of why the transaction did not go through.
     */
    public InsufficientTransactionException(String message) {
        super(message);
    }
}
