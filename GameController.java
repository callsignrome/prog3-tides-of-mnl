import gui.EndPanel;
import gui.GameFrame;
import gui.GamePanel;
import gui.MenuPanel;
import gui.TitlePanel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class GameController {

    private static final String[] PORT_ORDER = {"Tondo", "Manila", "Pandakan", "Sapa"};
    private static final String[] GOOD_ORDER = {"Coconut", "Rice", "Silk", "Gun"};

    private final GameFrame frame;
    private final TitlePanel titlePanel;
    private final MenuPanel menuPanel;
    private final GamePanel gamePanel;
    private final EndPanel endPanel;

    private Game game;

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

    private String formatMarketText(Port port) {
        StringBuilder sb = new StringBuilder();
        for (Good good : game.getGoods()) {
            int price = port.getPrice(good);
            String priceText = price >= 0 ? price + "g" : "N/A";
            sb.append(String.format("%-10s : %s%n", good.getName(), priceText));
        }
        return sb.toString();
    }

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