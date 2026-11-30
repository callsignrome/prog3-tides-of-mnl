/**
 *                       This class defines the player (the merchant) within the game.
 *                       It covers the player's financial state in terms of gold, starting capital, target profit. At the same
 *                       time, it tracks their current location (port) and vessel, and handles the core actions for buying and selling goods.
 *                       Particularly the delegation of trade settlements to both Port and aging calculations to Good.
 *                       The profit is never stored as it is always computed as the gold minus starting capital
 */
public class Merchant {
    /** Name of the Merchant */
    private final String name;
    /** Gold that the merchant started with */
    private final int capital;
    /** Gold currently held */
    private int gold;
    /** Target profit as a percentage of the Starting capital */
    private final double targetProfit;
    /** The merchant's vessel */
    private final Vessel vessel;
    /** The port where the merchant is currently docked at */
    private Port currentPort;

    /**
     * Creates a merchant with an empty vessel and gold equal to starting capital.
     * The merchant has no current port until "moveTo(Port)" is called.
     * Pre-requisite: the name must be non-null, non-empty, capital greater than 0, and targetProfit greater or equal to 20
     * Expected: gold equals capital, the vessel initialized is empty, and the currentPort is null
     *
     * @param name           the name of the merchant
     * @param capital        starting capital in gold
     * @param targetProfit   target profit percentage
     */
    public Merchant(String name, int capital, double targetProfit) {
        this.name = name;
        this.capital = capital;
        this.targetProfit = targetProfit;
        this.gold = capital;
        this.vessel = new Vessel();
    }

    /**
     * Deducts gold only if the merchant can afford it.
     * Pre-requisite: this Merchant has been initialized
     * Expected: the gold amount should decrease by given amount, if the amount is less than 0 or exceeds gold, throws the InsufficientFundsException and leaves the gold is unchanged.
     * 
     * @param amount         gold to spend
     * @throws InsufficientFundsException if amount is negative or exceeds current gold
     */
    public void spendGold(int amount) throws InsufficientFundsException {
        if(amount < 0 || gold < amount) {
            throw new InsufficientFundsException("Not enough gold. Cost: " + amount + "g, Available: " + gold + "g.");
        }
        this.gold -= amount;
    }

    /**
     * Adds gold to the merchant's balance (However, negative amounts are ignored)
     * Pre-requisite: this Merchant has been initialized.
     * Expected: if the amount is greater than 0 the gold then increases by a certain amount, otherwise the gold is unchanged.
     * 
     * @param amount         gold to add
     */
    public void earnGold(int amount) {
        if(amount > 0) {
            this.gold += amount;
        }
    }

    /**
     * Purchases the good/s at the given port by asking the port to settle for the total cost.
     * Pre-requisite: port and good needs to be non-null, and day greater than or equal to 0
     * Expected: the gold should decrease by the settled cost and goods are then loaded into the vessel.
     *           Otherwise, throws TradeException and leaves botht the gold and goods unchanged.
     * 
     * @param port           the port to buy from
     * @param good           the good to buy
     * @param qty            the quantity to buy
     * @param day            the current game day
     * @return the total gold that has been paid
     * @throws TradeException if qty is less than or equal to 0, cargo space is insufficient, port refuses trade, or the gold is not enough
     */
    public int buy(Port port, Good good, int qty, int day) throws TradeException {
        if(qty <= 0) {
            throw new InvalidTransactionException("Quantity must be at least 1.");
        }
        if(qty > vessel.getFreeSpace()) {
            throw new InsufficientInventoryException("Not enough cargo space. Free space: " + vessel.getFreeSpace() + ".");
        }
        int totalCost = port.settleBuy(good, qty, day);
        spendGold(totalCost);
        vessel.load(good, qty);
        return totalCost;
    }

    /**
     * Sells the good/s at the given port. Prior to such, processes the age of the goods then asks the port to settle the payout.
     * Pre-requisite: both port and good need to be non-null while day must be greater than or equal to 0
     * Expected: the goods are unloaded from the vessel and the gold increases by the settled payout.
     *           Otherwise, throws the TradeException and leaves both gold and cargo (goods) unchanged.
     *
     * @param port            the port to sell to
     * @param good            the goods to sell
     * @param qty             the quantity to sell
     * @param day             the current game day
     * @return the total gold earned
     * @throws TradeException if the qty is less than or equal to 0, vessel lacks enough of the given good, or if the port refuses to trade
     */
    public int sell(Port port, Good good, int qty, int day) throws TradeException {
        if(qty <= 0) {
            throw new InvalidTransactionException("Quantity must be at least 1.");
        }
        if(qty > vessel.getQuantity(good)) {
            throw new InsufficientInventoryException("You only carry " + vessel.getQuantity(good) + " " + good.getName() + ".");
        }
        int marketPrice = port.getPrice(good);
        int turns = vessel.getTurnsHeld(good);
        int agedUnitPrice = good.getAgedPrice(marketPrice, turns);

        int totalPayout = port.settleSell(good, qty, agedUnitPrice, day);
        vessel.unload(good, qty);
        earnGold(totalPayout);
        return totalPayout;
    }

    /**
     * Docks the merchant at a specific port.
     * Pre-requisite: port is a non-null Port reference
     * Expected: currentPort is updated to port
     *
     * @param port            the port to dock at
     */
    public void moveTo(Port port) {
        this.currentPort = port;
    }

    /**
     * Gets the merchant's name.
     * Pre-requisite: the Merchant has been initialized
     * Expected: returns the name without changing the Merchant's state
     *
     * @return the name of the merchant
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the starting capital
     * Pre-requisite: the Merchant has been initialized
     * Expected: returns the capital without changing the Merchant's state
     *
     * @return the starting capital in gold
     */
    public int getCapital() {
        return capital;
    }

    /**
     * Gets the gold that is on hand.
     * Pre-requisite: the Merchant has been initialized
     * Expected: returns the gold without changing the Merchant's state
     *
     * @return the current gold
     */
    public int getGold() {
        return gold;
    }

    /**
     * Gets the target profit percentage.
     * Pre-requisite: the Merchant has been initialized
     * Expected: returns the targetProfit without changing the Merchant's state
     *
     * @return the target profit percentage
     */
    public double getTargetProfit() {
        return targetProfit;
    }

    /**
     * Gets the vessel.
     * Pre-requisite: the Merchant has been initialized
     * Expected: returns the vessel without changing the Merchant's state
     *
     * @return the merchant's vessel
     */
    public Vessel getVessel() {
        return vessel;
    }

    /**
     * Gets the port where the merchant is docked
     * Pre-requisite: the Merchant has been initialized
     * Expected: returns the currentPort without changing the Merchant's state
     * 
     * @return the current port (null if not docked yet)
     */
    public Port getCurrentPort() {
        return currentPort;
    }

    /**
     * Computes for the profit gained via the formula: Current Gold minus Starting Capital
     * Pre-requisite: the Merchant has been initialized
     * Expected: returns the gold subtracted by the capital without changing the Merchant's state
     *
     * @return the profit in gold (returns negative for a loss)
     */
    public int getProfit() {
        return gold - capital;
    }

    /**
     * Computes for the profit as a percentage of the starting capital
     * via this formula: Profit divided by Capital multiplied by 100
     * Pre-requisite: the Merchant has been initialized
     * Expected: returns the profit as percentage of the starting capital without changing the Merchant's state
     * 
     * @return the profit percentage
     */
    public double getProfitPercent() {
        return ((double) getProfit() / capital) * 100.0;
    }
}
