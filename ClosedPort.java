/**
 *                       A closed port is a port that is refuses trade until an opening condition is met.
 *                       This port never deals in Gun and only opens for other goods after Day 5.
 */
public class ClosedPort extends Port {
    /** The number of days that must pass in order for the port to open */
    private static final int OPEN_AFTER_DAY = 5;
    /** Monitors whether the port is currently closed */   
    private boolean isClosed;

    /**
     * Validates the opening condition but throws a descriptive exception if refused. 
     * Pre-requisite: the good is non-null and the day is greater than or equal to 0
     * Expected: code runs as normal when trade is allowed, otherwise throws InvalidTransactionException
     *
     * @param good        the good being traded
     * @param day         the current game day
     * @throws TradeException if the Good is a Gun or if the port is still closed. 
     */
    private void verifyOpen(Good good, int day) throws TradeException {
        if (good.getName().equalsIgnoreCase("Gun")) {
            throw new InvalidTransactionException(getName() + " is a Closed Port and refuses to deal in Gun.");
        }
        if (!checkOpenCondition(good, day)) {
            throw new InvalidTransactionException(getName() + " is still closed (Day " + day + "). Opens after Day " + OPEN_AFTER_DAY + ".");
        }
    }
    
    /**
     * Creates a closed port with a given name.
     * 
     * @param name    name of the port
     */
    public ClosedPort(String name) {
        super(name);
        this.isClosed = true;
    }

    /**
     * Marks this as an open port.
     */
    public void openPort() {
        this.isClosed = false;
    }

    /**
     * Returns this depending if the port is closed.
     * 
     * @return true if closed, false if open
     */
    public boolean isClosed() {
        return isClosed;
    }

    /**
     * Checks if the port permits trading the given good on the given day.
     * Pre-requisite: the good must be non-null and the day needs to be greater than 0.
     * Expected: updates isClosed if day is greater than OPEN_AFTER_DAY then returns true if trade is allowed.
     * 
     * @param good    the good being traded
     * @param day     the current game's day
     * @return true if trade is allowed, false if otherwise
     */
    public boolean checkOpenCondition(Good good, int day) {
        if (day > OPEN_AFTER_DAY) {
            openPort();
        }
        if (good.getName().equalsIgnoreCase("Gun")) {
            return false;
        }
        return !isClosed;
    }

    @Override
    public int settleBuy(Good good, int qty, int day) throws TradeException {
        verifyOpen(good, day);
        int price = getPrice(good);
        if (price < 0) {
            throw new InvalidTransactionException(getName() + " does not trade " + good.getName() + ".");
        }
        return price * qty;
    }

    @Override
    public int settleSell(Good good, int qty, int agedUnitPrice, int day) throws TradeException {
        verifyOpen(good, day);
        if (getPrice(good) < 0) {
            throw new InvalidTransactionException(getName() + " does not trade " + good.getName() + ".");
        }
        return Math.max(0, agedUnitPrice * qty);
    }

    @Override
    public String getTypeDescription() {
        return "Closed Port (No Gun; opens after Day " + OPEN_AFTER_DAY + ")";
    }
}
