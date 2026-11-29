/**
 *                       A staple good that retains its full market value regardless of how many turns it has been held.            
 */
public class StapleGood extends Good {
    /**
     * Initializes the staple good with the given name
     *
     * @param name    name of the good
     */
    public StapleGood(String name) {
        super(name);
    }

    @Override
    public int getAgedPrice(int marketPrice, int turns) {
        return Math.max(0, marketPrice);
    }

    @Override
    public String getTypeName() {
        return "Staple";
    }
}
