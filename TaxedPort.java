/**
 *                       A taxed port is a port that charges a flat gold levy per item on both purchases and sales.
 */
public class TaxedPort extends Port {
    /** Flat levy charged per item that is traded */
    private final int levy;

    /**
     * Creates a taxed port that has a custom levy per-item.
     * Pre-requisite: the name must be non-null and the levy must be greater than or equal to 0.
     * Expected: the TaxedPort is created alongside its levy set.
     * 
     * @param name    name of the port
     * @param levy    gold that is charged per item bought or sold at the port
     */
    public TaxedPort(String name, int levy) {
        super(name);
        this.levy = Math.max(0, levy);
    }

    /**
     * Creates a taxed port with a default levy of 2 gold per item.
     * 
     * @param name    name of the port
     */
    public TaxedPort(String name) {
        this.(name, 2);
    }

    /**
     * Gets the flat levy per item.
     * 
     * @return levy in gold per item
     */
    public int getLevy() {
        return levy;
    }

    @Override
    public int settleBuy(Good good, int qty, int day) throws TradeException {
        int price = getPrice(good);
        if (price < 0) {
            throw new InvalidTransactionException(getName() + " does not trade " + good.getName() + ".");
        }
        return (price + levy) * qty;
    }

    @Override
    public int settleSell(Good good, int qty, int agedUnitPrice, int day) throws TradeException {
        if (getPrice(good) < 0) {
            throw new InvalidTransactionException(getName() + " does not trade " + good.getName() + ".");
        }
        return Math.max(0, (agedUnitPrice - levy) * qty);
    }

    @Override
    public String getTypeDescription() {
        return "Taxed Port (Levy: " + levy + "g/item)";
    }
}
