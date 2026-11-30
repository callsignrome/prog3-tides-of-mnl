/**
 *                       A free port is a port where buying and selling occur at the exact market price without any levy.
 */
public class FreePort extends Port{
    /**
     * Creates a free port with the given name.
     * 
     * @param name     name of the port
     */
    public FreePort(String name) {
        super(name);
    }

    @Override
    public int settleBuy(Good good, int qty, int day) throws TradeException {
        int price = getPrice(good);
        if (price < 0) {
            throw new InvalidTransactionException(getName() + " does not trade " + good.getName() + ".");
        }
        return price * qty;
    }

    @Override
    public int settleSell(Good good, int qty, int agedUnitPrice, int day) throws TradeException {
        if (getPrice(good) < 0) {
            throw new InvalidTransactionException(getName() + " does not trade " + good.getName() + ".");
        }
        return Math.max(0, agedUnitPrice * qty);
    }

    @Override
    public String getTypeDescription() {
        return "Free Port (No levy)";
    }
}
