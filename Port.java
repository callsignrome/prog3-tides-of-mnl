/**
 *                       Abstract superclass that represents the trading port along Pasig River.
 *                       Subclasses define trade settlement rules. Tracks the name of the port,
 *                       the goods it trades, and manages price ranges as well as the generated market prices.
 */
public abstract class Port {
    /** Name of the Port */
    private final String name;
    /** The goods the port offers for trade */
    private final Good[] goods;
    /** Lower price bound of the good in the slot */
    private final int[] minPrices;
    /** Upper price bound of the good in the slot */
    private final int[] maxPrices;
    /** Price of the good in the slot for the current visit (-1 if there is none yet) */
    private final int[] prices;
    /** Number of the slots that are in use */
    private int count;

    /**
     * Creates a standby port that does not currently trade any good/s
     * Pre-requisite: the name should be non-null and non-empty.
     * Expected: parallel arrays having the size of 4 are initialized and count is 0.
     *
     * @param name        name of the port
     */
    public Port(String name) {
        this.name = name;
        this.goods = new Good[4];
        this.minPrices = new int[4];
        this.maxPrices = new int[4];
        this.prices = new int[4];
        this.count = 0;
    }
    
    /**
     * Finds the slot of a good.
     * 
     * @param good        the good that is being looked for
     * @return the slot number (-1 if the port does not trade said good)
     */
    private int indexOf(Good good) {
        for (int i = 0; i < count; i++)
            if (goods[i].equals(good))
                return i;
        return -1;
    }

    /**
     * Gets the name of the port.
     * 
     * @return the name of the port
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the range of a good. If the min is larger than the max, the two bounds are swapped so that 
     * the range is always min to max. If there is a fifth different good given, it is ignored since a port trades at most 4 goods.
     * Pre-requisite: the good must be non-null; the min and max should be positive integers.
     * Expected: stores the goods and using its normalized min max range if the capacity allows such.
     * 
     * @param good         the good
     * @param min          the lower bound of the price
     * @param max          the higher bound of the price
     */
    public void setRange(Good good, int min, int max) {
        int i = indexOf(good);
        if (i == -1) {
            if (count >= goods.length) {
                return;
            }
            i = count;
            goods[i] = good;
            prices[i] = -1;
            count++;
        }
        minPrices[i] = Math.min(min, max);
        maxPrices[i] = Math.max(min, max);
    }

    /**
     * Generates a new random price (in both bounds inclusively) for every good the given port trades
     * This is called each time the player arrives at the port.
     * Pre-requisite: ranges must have been set through setRange().
     * Expected: prices[i] is updated for every active slot.
     */   
    public void generatePrices() {
        for (int i = 0; i < count; i++) {
            int min = minPrices[i];
            int max = maxPrices[i];
            
            prices[i] = min + (int) (Math.random() * ((max - min) + 1));
        }
    }

    /**
     * Gets the price of a good for the current visit.
     *
     * @param good         the good
     * @return the current price (-1 if the good is not traded here or no price has been generated yet)
     */
    public int getPrice(Good good) {
        int i = indexOf(good);
        if (i == -1) {
            return -1;
        }      
        return prices[i];
    }

    /**
     * Calculates the total gold cost in order to buy a quantity of a good at the current port.
     * Pre-requisite: the good must be non-null, quantity greater than 0, and day must be greater than or equal to 0.
     * Expected: returns the total gold to pay, otherwise throws TradeException if refused.
     *
     * @param good                the good to buy
     * @param qty                 the quantity of the good to buy
     * @param day                 the current game day
     * @return total gold cost
     * @throws TradeException if the port refuses the purchase
     */
    public abstract int settleBuy(Good good, int qty, int day) throws TradeException;

    /**
     * Calculates the total gold payout for selling a quantity of a given good at the current port.
     * Pre-requisite: the good must be non-null, quantity greater than 0, agedUnitPrice greater than or equal to 0,
     *                and day greater or equal to 0.
     * Expected: returns the total gold earned (>= 0), otherwise throws TradeException if refused.
     *
     * @param good                 the good to sell
     * @param qty                  quantity of the good for selling
     * @param agedUnitPrice        the unit's price after applying the good aging
     * @param day                  current game day
     * @return total gold earned
     * @throws TradeException if the port refuses the sale
     */
    public abstract int settleSell(Good good, int qty, int agedUnitPrice, int day) throws TradeException;

    /**
     * Returns a short description of the current port's type and rules.
     *
     * @return port type description
     */
    public abstract String getTypeDescription();

    @Override
    public String toString() {
        return name + " [" + getTypeDescription() + "]";
    }
}
