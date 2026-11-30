/**
 *                       Assists in price ranges by representing an inclusive integer price interval (lowerBound and upperBound)
 *                       for a tradable good at a given port, then generates a random market price within those bounds.
 */
public class PriceBounds {
    /** The inclusive minimum price in terms of gold */
    private int lowerBound;
    /** The inclusive maximum price in terms of gold */
    private int upperBound;

    /**
     * Creates normal price bounds wherein the lowerBound is less than or equal to the upperBound.
     * Pre-requisite: both firstBound and secondBound must be positive integers.
     * Expected: the lowerBound is set to a smaller value and the upperBound is set to a larger value.
     *
     * @param firstBound     one of the boundaries of the price interval
     * @param secondBound    the other boundary of the price interval
     */
    public PriceBounds(int firstBound, int secondBound) {
        setBounds(firstBound, secondBound);
    }

    /**
     * Checks then updates the inclusive bounds of this interval, swapping them if firstBound is greater than secondBound.
     * Pre-requisite: both firstBound and secondBound must be positive integers.
     * Expected: the lowerBound is less than or equal to the upperBound with both values stored.
     *
     * @param firstBound     one boundaries of the price interval
     * @param secondBound    the other boundary of the price interval
     */
    public void setBounds(int firstBound, int secondBound) {
        if (firstBound <= secondBound) {
            this.lowerBound = firstBound;
            this.upperBound = secondBound;
        } else {
            this.lowerBound = secondBound;
            this.upperBound = firstBound;
        }
    }

    /**
     * Picks a random integer price that is within [lowerBound, upperBound] inclusively.
     * Pre-requisite: lowerBound must be less than or equal to the upperBound.
     * Expected: returns an integer in [lowerBound, upperBound] without changing state.
     *
     * @return a randomly chosen price that is inside of the bounds
     */
    public int rollPrice() {
        int span = (upperBound - lowerBound) + 1;
        return lowerBound + (int) (Math.random() * span);
    }

    /**
     * Gets the inclusive lower bound of the good's price interval.
     * Pre-requisite: PriceBounds must already be initialized.
     * Expected: returns the lowerBound without changing state.
     *
     * @return the minimum price
     */
    public int getLowerBound() {
        return lowerBound;
    }

    /**
     * Gets the inclusive upper bound of this price interval.
     * Pre-requisite: PriceBounds must already be initialized.
     * Post-condition: returns the upperBound without changing state.
     *
     * @return the maximum price
     */
    public int getUpperBound() {
        return upperBound;
    }
}
