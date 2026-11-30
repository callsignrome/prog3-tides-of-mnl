/**
 *                       A contraband good that appreciates in value for ever turn it is held.
 */
public class ContrabandGood extends Good {
    /** The appreciation rate per turn in whole number percentage format (e.g. 4 = 4% per turn) */
    private final int ratePercent;

    /**
     * Initializes a contraband good with a custom appreciation rate.
     * Pre-requisite: the name must be non-null and ratePercent greater or equal to 0.
     * Expected: the ContrabandGood is created having its appreciation rate assigned.
     * 
     * @param name           name of the good
     * @param ratePercent    appreciation rate per turn
     */
    public ContrabandGood(String name, int ratePercent) {
        super(name);
        this.ratePercent = Math.max(0, ratePercent);
    }

    /**
     * Intializes a contraband good with the default appreciation of 4% per turn.
     * 
     * @param name     name of the good
     */
    public ContrabandGood(String name) {
        this(name, 4);
    }

    /**
     * Gets the appreciation rate percentage per turn.
     * 
     * @return appreciation rate percentage
     */
    public int getRatePercent() {
        return ratePercent;
    }

    @Override
    public int getAgedPrice(int marketPrice, int turns) {
        double rate = ratePercent / 100.0;
        double aged = marketPrice * (1.0 + rate * turns);
        return Math.max(0, (int) Math.round(aged));
    }

    @Override
    public String getTypeName() {
        return "Contraband (+" + ratePercent + "%/turn)";
    }
}
