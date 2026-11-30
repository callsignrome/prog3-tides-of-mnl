/**
 *                       Serves as the abstract superclass representing a tradable good within the game.
 *                       The subclasses within defines how the good/s ages over the span of turns whilst being carried in the vessel.                       
 */
public abstract class Good {
    /** Name of the good */
    private final String name;

    /**
     * Initializes a good with the given name.
     * Pre-requisite: name needs to be a non-null, non-empty string.
     * Expected: a Good instance is created along with its name set. 
     *
     * @param name    name of the good.
     */
    public Good(String name) {
        this.name = name;
    }

    /**
     * Gets the name of the tradeable good.
     * Pre-requisite: the Good has been initialized.
     * Expected: returns the good's name without modifying its state.
     *
     * @return name of the good.
     */
    public String getName() {
        return name;
    }

    /**
     * Computes for the unit selling price of the particular good in hand after it aging for a number of turns.
     * Pre-requisite: marketPrice >= 0 and turns >= 0.
     * Expected: returns the aged unit's price without modifying its state.
     *
     * @param marketPrice    the current port's current market price 
     * @param turns          the number of turns that the good was held within the vessel
     * @return aged unit's selling price
     */
    public abstract int getAgedPrice(int marketPrice, int turns);

    /**
     * Returns the display type name of the given good.
     * 
     * @return type label ('Staple', 'Luxury (-5%/turn)')
     */  
    public abstract String getTypeName();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Good)) {
            return false;
        }
        Good other = (Good) obj;
        return name.equalsIgnoreCase(other.name);
    }

    @Override
    public String toString() {
        return name + " (" + getTypeName() + ") ";
    }
}
