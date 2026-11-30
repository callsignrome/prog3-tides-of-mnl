/**
 *                       A luxury good is a good that spoils/deteriorates over time (turns), thus reducing its selling price for each turn it is held.
 */
public class LuxuryGood extends Good {
    /** The spoilage rate per turn in whole number percentage format (e.g. 5 = 5% per turn) */
    private final int ratePercent;

    /**
     * Initializes a luxury good with a custom spoilage rate
     * Pre-requisite: the name must be non-null and ratePercent greater or equal to 0.
     * Expected: the LuxuryGood is created having a spoilage rate assigned.
     * 
     * @param name           name of the good
     * @param ratePercent    spoilage percentage of the good per turn
     */
    public LuxuryGood(String name, int ratePercent) {
        super(name);
        this.ratePercent = Math.max(0, ratePercent);
    }
    
    /**
     * Initializes a luxury good with a set default spoilage rate of 5% per turn.
     * 
     * @param name    name of the good
     */    
    public LuxuryGood(String name) {
        this(name, 5);
    }

    /**
     * Gets the spoilage rate percentage per turn.
     * 
     * @return spoilage rate percentage
     */    
    public int getRatePercent() {
        return ratePercent;
    }

    @Override
    public int getAgedPrice(int marketPrice, int turns) {
        double rate = ratePercent / 100.0;
        double aged = marketPrice * (1.0 - rate * turns);
        return Math.max(0, (int) Math.round(aged));
    }

    @Override
    public String getTypeName() {
        return "Luxury (-" + ratePercent + "%/turn)";
    }
}
