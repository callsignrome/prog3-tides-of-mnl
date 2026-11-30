package gui;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.CardLayout;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;

/**
 * This class represents the main window frame for the game.
 * It contains different panels that correspond to the different
 * states of the game.
 */
public class GameFrame extends JFrame {
    /** The CardLayout that runs through the different game screens. */
    private final CardLayout cardLayout;
    /** The buffered panel that holds all the different game screens. */
    private final JPanel container;
    /** The panel that contains the title screen. */
    private JPanel titlePanel;
    /** The panel that contains the menu setup screen. */
    private JPanel menuPanel;
    /** The panel that contains the main gameplay screen. */
    private JPanel gamePanel;
    /** The panel that contains the end summary screen. */
    private JPanel endPanel;

    /** The string key for the title screen. */
    public static final String TITLE_SCREEN = "TITLE";
    /** The string key for the menu screen. */
    public static final String MENU_SCREEN = "MENU";
    /** The string key for the gameplay screen. */
    public static final String GAME_SCREEN = "GAME";
    /** The string key for the end summary screen. */
    public static final String END_SCREEN = "END";

    /**
     * Creates a GameFrame with the game title, CardLayout, and
     * buffered panel screen. It sets the frame size to a fullscreen
     * window if the operating system supports it, and defaults to a
     * full bordered window if not.
     */
    public GameFrame() {
        super("Tides of Manila: A Merchant Quest");
        this.cardLayout = new CardLayout();
        this.container = new JPanel(cardLayout);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(container);
        setUndecorated(true);
        setResizable(false);

        GraphicsDevice device = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
        if(device.isFullScreenSupported())
            device.setFullScreenWindow(this);
        else {
            setExtendedState(JFrame.MAXIMIZED_BOTH);
            setLocationRelativeTo(null);
            setUndecorated(false);
            setVisible(true);
        }
    }

    /**
     * Switches the screen panel based on the string key of the screen.
     * @param screenName    the string key of the name of the screen.
     */
    public void displayScreen(String screenName) {
        cardLayout.show(container, screenName);
    }

    /**
     * Assigns a title, menu, game, and end screen panel to this class,
     * adds it to the buffered panel and repaints.
     * @param title the panel containing the title screen.
     * @param menu  the panel containing the menu screen.
     * @param game  the panel containing the game screen.
     * @param end   the panel containing the endgame screen.
     */
    public void setScreen(JPanel title, JPanel menu, JPanel game, JPanel end) {
        titlePanel = title;
        menuPanel = menu;
        gamePanel = game;
        endPanel = end;

        container.removeAll();
        container.add(titlePanel, TITLE_SCREEN);
        container.add(menuPanel, MENU_SCREEN);
        container.add(gamePanel, GAME_SCREEN);
        container.add(endPanel, END_SCREEN);
        container.revalidate();
        container.repaint();
    }
}