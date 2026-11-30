import gui.EndPanel;
import gui.GameFrame;
import gui.GamePanel;
import gui.MenuPanel;
import gui.TitlePanel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * This class represents the controller of both the main game logic
 * and the display of the game.
 */
public class GameController {
    /** The array of Port names in order. */
    private static final String[] PORT_ORDER = {"Tondo", "Manila", "Pandakan", "Sapa"};
    /** The array of Good names in order. */
    private static final String[] GOOD_ORDER = {"Coconut", "Rice", "Silk", "Gun"};

    /** The main frame window of the game. */
    private final GameFrame frame;
    /** The title panel screen. */
    private final TitlePanel titlePanel;
    /** The menu panel screen. */
    private final MenuPanel menuPanel;
    /** The game panel screen. */
    private final GamePanel gamePanel;
    /** The end panel screen. */
    private final EndPanel endPanel;

    /** The object containing the core game logic. */
    private Game game;

    /**
     * Creates a GameController with a GameFrame and its corresponding panels and
     * sets up the panels' ActionListeners.
     * @param frame
     * @param titlePanel
     * @param menuPanel
     * @param gamePanel
     * @param endPanel
     */
    public GameController(
            GameFrame frame,
            TitlePanel titlePanel,
            MenuPanel menuPanel,
            GamePanel gamePanel,
            EndPanel endPanel
    ) {
        this.frame = frame;
        this.titlePanel = titlePanel;
        this.menuPanel = menuPanel;
        this.gamePanel = gamePanel;
        this.endPanel = endPanel;

        setupListeners();
    }

    /**
     * Sets up the ActionListeners of each panel and assigns the corresponding
     * event.
     */
    private void setupListeners() {
        titlePanel.addStartListener(e -> frame.displayScreen(GameFrame.MENU_SCREEN));
        titlePanel.addQuitListener(e -> System.exit(0));

        menuPanel.addStartListener(e -> startNewGame());

        gamePanel.addBuyListener(e -> handleBuy());
        gamePanel.addSellListener(e -> handleSell());
        gamePanel.addTravelListener(e -> handleTravel());
        gamePanel.addQuitListener(e -> finishGame());

        endPanel.addPlayAgainListener(e -> frame.displayScreen(GameFrame.MENU_SCREEN));
        endPanel.addQuitListener(e -> System.exit(0));
    }

    /**
     * Starts a new game with the information inputted in the menu panel screen and
     * creates a Game using it.
     */
    private void startNewGame() {
        String name = menuPanel.getMerchantName();
        if (name.isEmpty()) {
            menuPanel.getStatusLabel().setText("Please enter a merchant name.");
            return;
        }

        int capital = menuPanel.getStartingCapital();
        double targetProfit = menuPanel.getTargetProfitPercent();

        Map<String, String> portMap = menuPanel.getSelectedPortTypes();
        String[] portTypes = new String[PORT_ORDER.length];
        for (int i = 0; i < PORT_ORDER.length; i++) {
            portTypes[i] = portMap.getOrDefault(PORT_ORDER[i], "Free");
        }

        Map<String, String> goodMap = menuPanel.getSelectedGoodTypes();
        String[] goodTypes = new String[GOOD_ORDER.length];
        for (int i = 0; i < GOOD_ORDER.length; i++) {
            goodTypes[i] = goodMap.getOrDefault(GOOD_ORDER[i], "Staple");
        }

        game = new Game(name, capital, targetProfit, portTypes, goodTypes);

        refreshGameView("Welcome to " + game.getMerchant().getCurrentPort().getName() + ", " + name + "!");
        frame.displayScreen(GameFrame.GAME_SCREEN);
    }

    /**
     * Handles the buying of goods by receiving the selected good and quantity from the panel
     * and attempts to resolve the action through Game.
     */
    private void handleBuy() {
        if (game == null) {
            return;
        }

        Good selectedGood = searchGood(gamePanel.getSelectedGood());
        int qty = gamePanel.getQuantity();
        Merchant merchant = game.getMerchant();

        if (selectedGood == null) {
            gamePanel.setStatus("Invalid good selected.");
            return;
        }

        try {
            int totalCost = merchant.buy(merchant.getCurrentPort(), selectedGood, qty, game.getDay());
            refreshGameView("Bought " + qty + "x " + selectedGood.getName() + " for " + totalCost + "g.");
        } catch (TradeException ex) {
            gamePanel.setStatus(ex.getMessage());
        }
    }

    /**
     * Handles the selling of goods by receiving the selected good and quantity from the panel
     * and attempts to resolve the action through Game.
     */
    private void handleSell() {
        if (game == null) {
            return;
        }

        Good selectedGood = searchGood(gamePanel.getSelectedGood());
        int qty = gamePanel.getQuantity();
        Merchant merchant = game.getMerchant();

        if (selectedGood == null) {
            gamePanel.setStatus("Invalid good selected.");
            return;
        }

        try {
            int totalPayout = merchant.sell(merchant.getCurrentPort(), selectedGood, qty, game.getDay());
            refreshGameView("Sold " + qty + "x " + selectedGood.getName() + " for " + totalPayout + "g.");
            if (game.isGameOver()) {
                finishGame();
            }
        } catch (TradeException ex) {
            gamePanel.setStatus(ex.getMessage());
        }
    }

    /**
     * Handles the traveling to ports by receiving the selected good and quantity from the panel
     * and attempts to resolve the action through Game.
     */
    private void handleTravel() {
        if (game == null) {
            return;
        }

        Port destination = searchPort(gamePanel.getDestinationPort());
        try {
            game.travel(destination);
            refreshGameView("Arrived at " + destination.getName() + " (Day " + game.getDay() + ").");
            if (game.isGameOver()) {
                finishGame();
            }
        } catch (TradeException ex) {
            gamePanel.setStatus(ex.getMessage());
        }
    }

    /**
     * Finishes the game by sending the summary details from Game to EndPanel and switches
     * the frame's screen to it.
     */
    private void finishGame() {
        if (game == null) {
            frame.displayScreen(GameFrame.END_SCREEN);
            return;
        }

        Merchant merchant = game.getMerchant();
        String outcome = game.getEndMessage().lines().findFirst().orElse("Voyage Complete");

        endPanel.setSummary(
                outcome,
                merchant.getName(),
                game.getDay(),
                game.getMaxTurns(),
                merchant.getGold(),
                merchant.getProfit(),
                merchant.getProfitPercent()
        );
        frame.displayScreen(GameFrame.END_SCREEN);
    }

    /**
     * Receives the current game state details from Game and updates the panels.
     * @param statusMessage the status message of the current game state, if any.
     */
    private void refreshGameView(String statusMessage) {
        Merchant merchant = game.getMerchant();
        Port currentPort = merchant.getCurrentPort();

        List<String> destinations = new ArrayList<>();
        for (Port port : game.getPorts()) {
            if (!port.equals(currentPort)) {
                destinations.add(port.getName());
            }
        }

        gamePanel.updateView(
                merchant.getName(),
                currentPort.toString(),
                game.getDay(),
                game.getMaxTurns(),
                merchant.getGold(),
                merchant.getProfit(),
                merchant.getProfitPercent(),
                formatMarketText(currentPort),
                formatCargoText(merchant.getVessel()),
                destinations
        );
        gamePanel.setStatus(statusMessage);
    }

    /**
     * Formats the market prices from the current port and builds a string
     * with the Goods and corresponding market prices.
     * @param port  the current Port to read from.
     * @return  the formatted text of the Good's market prices.
     */
    private String formatMarketText(Port port) {
        StringBuilder sb = new StringBuilder();
        for (Good good : game.getGoods()) {
            int price = port.getPrice(good);
            String priceText = price >= 0 ? price + "g" : "N/A";
            sb.append(String.format("%-10s : %s%n", good.getName(), priceText));
        }
        return sb.toString();
    }

    /**
     * Formats the cargo's information in the Vessel and builds a string
     * with the Goods and corresponding ages.
     * @param vessel  the current Vessel to read from.
     * @return  the formatted text of the Vessel's cargo information.
     */
    private String formatCargoText(Vessel vessel) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Hold: %d / %d (Free: %d)%n%n",
                vessel.getTotalCargo(), vessel.getCapacity(), vessel.getFreeSpace()));

        for (Good good : game.getGoods()) {
            int qty = vessel.getQuantity(good);
            int turns = vessel.getTurnsHeld(good);
            sb.append(String.format("%-10s : %2d units (Age: %d turns)%n",
                    good.getName(), qty, turns));
        }
        return sb.toString();
    }

    /**
     * Searches for a Good in the Game object.
     * @param name the name of the Good to be searched.
     * @return the found Good, null if not found.
     */
    private Good searchGood(String name) {
        if (name == null) {
            return null;
        }
        for (Good good : game.getGoods()) {
            if (good.getName().equalsIgnoreCase(name)) {
                return good;
            }
        }
        return null;
    }

    /**
     * Searches for a Port in the Game object.
     * @param name the name of the Port to be searched.
     * @return the found Port, null if not found.
     */
    private Port searchPort(String name) {
        if (name == null) {
            return null;
        }
        for (Port port : game.getPorts()) {
            if (port.getName().equalsIgnoreCase(name)) {
                return port;
            }
        }
        return null;
    }
}