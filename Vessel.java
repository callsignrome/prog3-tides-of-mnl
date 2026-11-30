/**
 *                       Defines the merchant's vessel while tracking the inventory of goods it carries and how many turns have they been held onto. 
 *                       At the same time, it enforces a 75-item capacity limit alongside providing methods to load and unload tradable goods.
 */
public class Vessel {
    /** Goods currently carried by the vessel */
    private final Good[] goods;
    /** Quantity of each good/s (matches position in goods array). */
    private final int[] quantities;
    /** Number of turns that each good has been held within the vessel */
    private final int[] turnsHeld;
    /** Number of slots currently being used in the arrays. */
    private int count;
    /** The maximum total number of goods the vessel can carry. */
    private static final int CAPACITY = 75;

    /**
     * Creates an empty vessel.
     * Expected: arrays of size 4 are initialized while count is 0.
     */
    public Vessel() {
        goods = new Good[4];
        quantities = new int[4];
        turnsHeld = new int[4];
        count = 0;
    }

    /**
     * Finds the slot of a good.
     *
     * @param good        the good to look for
     * @return the slot number (-1 if the vessel has never held the given good)
     */
    private int indexOf(Good good) {
        for (int i = 0; i < count; i++)
            if (goods[i].equals(good))
                return i;
        return -1;
    }

    /**
     * Gets the max cargo capacity of the vessel
     * Pre-requisite: Vessel has been initialized
     * Expected: returns CAPACITY without changing the vessel's state
     *
     * @return the maximum number of goods the vessel can carry
     */
    public int getCapacity() {
        return CAPACITY;
    }
    
    /**
     * Gets how many units of a given good are carried
     * Pre-requisite: the good needs to be non-null
     * Expected: returns the carried quantity without changing the vessel's state
     *
     * @param good        the good
     * @return the quantity of the good that is being carried (0 if none)
     */
    public int getQuantity(Good good) {
        int i = indexOf(good);
        if (i == -1)
            return 0;
        return quantities[i];
    }

    /**
     * Gets the number of turns that the given good has been held.
     * Precondition: the good needs to be non-null
     * Expected: returns the turn count without changing the vessel's state
     * 
     * @param good    the good to check
     * @return turns held (0 if none was carried)
     */
    public int getTurnsHeld(Good good) {
        int i = indexOf(good);
        if (i == -1 || quantities[i] == 0) {
            return 0;
        }
        return turnsHeld[i];
    }
    
    /**
     * Gets the total number of goods being carried
     * Pre-requisite: the Vessel should be already initialized 
     * Expected: returns the sum of all carried quantities without changing the Vessel's state
     * 
     * @return the sum of all quantities in the hold
     */
    public int getTotalCargo() {
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += quantities[i];
        }
        return total;
    }

    /**
     * Gets the remaining space in the hold
     * Pre-requisite: the Vessel has already been initialized
     * Expected: returns the CAPACITY minus the total cargo without changing the state of the vessel
     *
     * @return remaining free space in the vessel
     */
    public int getFreeSpace() {
        return CAPACITY - getTotalCargo();
    }

    /**
     * Advances the age (turnsHeld) of every good that is being carried by 1.
     * Pre-requisite: the Vessel should have been initialized.
     * Expected: turnsHeld[i] increases by 1 for each slot that quantities is greater than 0
     */
    public void ageCargo() {
        for (int i = 0; i < count; i++) {
            if (quantities[i] > 0) {
                turnsHeld[i]++;
            }
        }
    }

    /**
     * Loads the goods into the vessel if it can fit then resets the given good's turn count to 0
     * Pre-requisite: the good is non-null
     * Expected: quantity increases by qty and the turnsHeld goes back 0.
     *
     * @param good        the good to load
     * @param qty         the quantity to load
     * @throws TradeException if the qty is less than or equal to 0, exceeds the free space, or if the vessel if full with distinct goods.
     */
    public void load(Good good, int qty) throws TradeException {
        if (qty <= 0) {
            throw new InvalidTransactionException("The quantity in order to buy must be at least 1.");
        }
        if (qty > getFreeSpace()) {
            throw new InsufficientInventoryException("There is not enough cargo space. Free space: " + getFreeSpace() + ".");
        }

        int i = indexOf(good);
        if (i == -1) {
            if (count >= goods.length) {
                throw new InsufficientInventoryException("Vessel cannot carry more than 4 types of goods.");
            }
            goods[count] = good;
            quantities[count] = qty;
            turnsHeld[count] = 0;
            count++;
        } else {
            quantities[i] += qty;
            turnsHeld[i] = 0;
        }
    }

    /**
     * Unloads the goods from the vessel, clears the turnsHeld if all of that given good has been sold
     * Pre-requisite: the good must be non-null
     * Expected: the quantity decreases by qty and the turnsHeld becomes 0 if the quantity reaches 0
     * 
     * @param good         the good to unload
     * @param qty          the quantity to unload
     * @throws TradeException if qty is less than or equal to 0 or exceeds the carried quantity permitted
     */
    public void unload(Good good, int qty) throws TradeException {
        if (qty <= 0) {
            throw new InvalidTransactionException("Quantity to sell must be at least 1.");
        }
        int i = indexOf(good);
        if (i == -1 || qty > quantities[i]) {
            int held = 0;
            if (i != -1) {
                held = quantities[i];
            }
            throw new InsufficientInventoryException("You only carry " + held + " " + good.getName() + ".");
        }
        quantities[i] -= qty;
        if (quantities[i] == 0) {
            turnsHeld[i] = 0;
        }
    }
}
