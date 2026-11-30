import java.util.ArrayList;

/**
 *                       This file acts as the central game engine and state manager. It initializes the world
 *                       (goods, ports, and the merchant), tracks the progression of time (days), handles the core 
 *                       logic for traveling, tracks turn progression and the aging of goods, and evaluates the win/loss conditions to determine when the game ends.
 */
public class Game {
    /** The number of journeys (in days) after which the game ends. */
    private static final int MAX_TURNS = 30;
    /** The number of turns used (Current Day) */
    private int day;
    /** The player */
    private final Merchant merchant;
    /** The four trading posts namely Tondo, Manila, Pandakan, and Sapa */
    private final ArrayList<Port> ports;
    /** The four goods namely Coconut, Rice, Silk, and Gun */
    private final ArrayList<Good> goods;

    /**
     * Creates a new game starting on Day 0 with a run-time selected port and good types.
     * The merchant starts in Manila with an empty vessel, and Manila's prices are then generated.
     * Pre-requisite: the name needs to be non-null and non-empty, the capital has to be greater than 0, 
     *                the targetProfit has to be greater than or equal to 20, and both portTypes and goodTypes each have a length of 4
     * Expected: day should be 0, both typed goods as well as ports are initialized with spec price ranges
     *                merchant starts docked at Manila, and Manila's market prices are generated.
     *  
     * @param name               the merchant's name 
     * @param capital            the starting capital in gold
     * @param targetProfit       the target profit percentage
     * @param portTypes          arrays of 4 portTypes ('Free', 'Taxed', 'Closed') for Tondo, Manila, Pandakan, Sapa
     * @param goodTypes          arrays of 4 goodTypes ('Staple, 'Luxury', 'Contraband') for Coconut, Rice, Silk and Gun
     */
    public Game(String name, int capital, double targetProfit, String[] portTypes, String[] goodTypes) {
        this.day = 0;
        
        this.goods = new ArrayList<Good>();
        String[] goodNames = {"Coconut", "Rice", "Silk", "Gun"};
        int[] luxuryRates = {4, 3, 5, 6};
        int[] contrabandRates = {3, 3, 5, 4};

        for (int i = 0; i < 4; i++) {
            this.goods.add(createGood(goodNames[i], goodTypes[i], luxuryRates[i], contrabandRates[i]));
        }

        Good coconut = goods.get(0);
        Good rice = goods.get(1);
        Good silk = goods.get(2);
        Good gun = goods.get(3);

        this.ports = new ArrayList<Port>();
        String[] portNames = {"Tondo", "Manila", "Pandakan", "Sapa"};
        int[] defaultLevies = {2, 2, 3, 4};

        for (int i = 0; i < 4; i++) {
            this.ports.add(createPort(portNames[i], portTypes[i], defaultLevies[i]));
        }
      
        Port tondo = ports.get(0);
        tondo.setRange(coconut, 4, 24);
        tondo.setRange(rice, 1, 20);
        tondo.setRange(silk, 48, 68);
        tondo.setRange(gun, 60, 95);

        Port manila = ports.get(1);
        manila.setRange(coconut, 3, 18);
        manila.setRange(rice, 5, 20);
        manila.setRange(silk, 24, 39);
        manila.setRange(gun, 65, 84);

        Port pandakan = ports.get(2);
        pandakan.setRange(coconut, 2, 12);
        pandakan.setRange(rice, 4, 14);
        pandakan.setRange(silk, 22, 32);
        pandakan.setRange(gun, 90, 103);

        Port sapa = ports.get(3);
        sapa.setRange(coconut, 4, 9);
        sapa.setRange(rice, 1, 6);
        sapa.setRange(silk, 17, 22);
        sapa.setRange(gun, 204, 301);

        this.merchant = new Merchant(name, capital, targetProfit);
        merchant.moveTo(manila);
        manila.generatePrices();
    }

    /**
     * Creates a new game with the specs default port and good types.
     * Pre-requisite: name is non-null and non-empty, capital is greater than 0, and target is greater than or equal to 20
     * Expected: assigns to the full constructor with the default port as well as good types.
     *
     * @param name            the merchant's name
     * @param capital         the starting capital in terms of gold
     * @param targetProfit    the target profit percentage
     */
    public Game(String name, int capital, double targetProfit) {
        this(name, capital, targetProfit, new String[]{"Taxed", "Free", "Taxed", "Closed"}, new String[]{"Staple", "Staple", "Luxury", "Contraband"});
    }

    /**
     * Instantiates the appropriate Good subclass for the given type label.
     * Pre-requisite: the name needs to be non-null, the luxuryRate must be greater than or equal to 0, and the contrabandRate must be greater than or equal to 0
     * Expected: returns a LuxuryGood, ContrabandGood, or StapleGood instance.
     * 
     * @param name              name of the good
     * @param type              type of good (Staple, Luxury, or Contraband)
     * @param luxuryRate        spoilage percent per turn (if luxury)
     * @param contrabandRate    appreciation percent per turn (if contraband)
     * @return the newly made Good subclass instance
     */
    private Good createGood(String name, String type, int luxuryRate, int contrabandRate) {
        if ("Luxury".equalsIgnoreCase(type)) {
            return new LuxuryGood(name, luxuryRate);
        } 
        else if ("Contraband".equalsIgnoreCase(type)) {
            return new ContrabandGood(name, contrabandRate);
        }
        return new StapleGood(name);
    }

    /**
     * Instantiates the appropriate Port subclass for the given type label.
     * Pre-requisite: the name needs to be non-null and levy should be greater than or equal to 0
     * Expected: should return a TaxedPort, ClosedPort, and FreePort instance
     * 
     * @param name    name of the port
     * @param type    type of the port 
     * @param levy    flat per item levy in gold if Taxed
     * @return the newly made Port subclass instance
     */
    private Port createPort(String name, String type, int levy) {
        if ("Taxed".equalsIgnoreCase(type)) {
            return new TaxedPort(name, levy);
        } 
        else if ("Closed".equalsIgnoreCase(type)) {
            return new ClosedPort(name);
        }
        return new FreePort(name);
    }

    /**
     * When sailing to another port one turn passes and the day rises by one. 
     * Thus aging all carried goods by 1 turn and the destination generates new prices.
     * Pre-requisite: dest is a Port Reference
     * Expected: merchant moves to dest, the day increments by 1 (turn), the carried cargo (goods) age by 1 (turn)
     *           the dest generates new prices; otherwise throws TradeException and state is unchanged.
     *
     * @param dest        the destination port
     * @throws TradeException if either the game is already over, the dest is null, the dest is not in the game, or the dest is the merchant's current docked port
     */
    public void travel(Port dest) throws TradeException {
        if (isGameOver()) {
            throw new InvalidTransactionException("The game is already over.");
        }
        if (dest == null || !ports.contains(dest) || dest == merchant.getCurrentPort()) {
            throw new InvalidTransactionException("Invalid destination port.");
        }
        merchant.moveTo(dest);
        day++;
        merchant.getVessel().ageCargo();
        dest.generatePrices();
    }

    /**
     * Checks whether the game has ended by attaining the target or by the turn limit being met.
     * (Note: Quitting is handled by the console driver)
     * Pre-requisite: the game has to already be initialized
     * Expected: returns true if the win condition or MAX_TURNS is met, false if otherwise (its state should not be modified)
     * 
     * @return true if the profit percentage has been met or if the day (turn) limit has been reached
     */
    public boolean isGameOver() {
        return merchant.getProfitPercent() >= merchant.getTargetProfit() || day >= MAX_TURNS;
    }

    /**
     * Creates an end of the game (final) message that summarizes the game's outcome. In so it displays 
     * whether the merchant has won, ran out of time, or quit, followed by the merchant's final gold, total 
     * profit, and the number of days taken to attain such.
     * Pre-requisite: the game has to be initialized
     * Expected: returns the end of game summary string without changing the state
     *
     * @return the end of the game formatted message to print
     */
    public String getEndMessage() {
        String result;
        if (merchant.getProfitPercent() >= merchant.getTargetProfit()) {
            result = "Congratulations! You have reached your target profit.";
        } else if (day >= MAX_TURNS) {
            result = "Your " + MAX_TURNS + " turns have run out prior to you reaching your target profit";
        } else {
            result = "You decided to retire from trading";
        }
        return result + String.format("%nFinal gold: %d | Profit: %d (%.2f%%) | Turns used: %d/%d",
                merchant.getGold(), merchant.getProfit(), merchant.getProfitPercent(), day, MAX_TURNS);
    }

    /**
     * Gets the merchant.
     * Pre-requisite: the game has to be initialized
     * Exception: returns the merchant without modifying the game's state
     *
     * @return the player
     */
    public Merchant getMerchant() {
        return merchant;
    }

    /**
     * Gets the ports.
     * Pre-requisite: the game has to be initialized
     * Exception: returns the ports without modifying the game's state
     *
     * @return the list of ports
     */
    public ArrayList<Port> getPorts() {
        return ports;
    }
    
    /**
     * Gets the list of tradable goods within the game.
     * Pre-requisite: the game has to be initialized
     * Exception: returns the goods without modifying the game's state
     *
     * @return the list of goods
     */
    public ArrayList<Good> getGoods() {
        return goods;
    }
    
    /**
     * Gets the current day (amount of turns used)
     * Pre-requisite: the game has to be initialized
     * Exception: returns day (0 to MAX_TURNS) without modifying the game's state
     *
     * @return the day (days/turns elapsed from 0 to the maximum turn)
     */
    public int getDay() {
        return day;
    }
    
    /**
     * Gets the turn limit.
     * Pre-requisite: the game has to be initialized
     * Exception: returns the MAX_TURNS without modifying the game's state
     * 
     * @return the maximum number of turns
     */
    public int getMaxTurns() {
        return MAX_TURNS;
    }
}        
