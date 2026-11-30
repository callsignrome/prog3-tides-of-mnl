package gui;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.CardLayout;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;

public class GameFrame extends JFrame {
    private final CardLayout cardLayout;
    private final JPanel container;
    private JPanel titlePanel;
    private JPanel menuPanel;
    private JPanel gamePanel;
    private JPanel endPanel;

    public static final String TITLE_SCREEN = "TITLE";
    public static final String MENU_SCREEN = "MENU";
    public static final String GAME_SCREEN = "GAME";
    public static final String END_SCREEN = "END";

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

    public void displayScreen(String screenName) {
        cardLayout.show(container, screenName);
    }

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

    public JPanel getMenuPanel() {
        return menuPanel;
    }

    public JPanel getGamePanel() {
        return gamePanel;
    }

    public JPanel getEndPanel() {
        return endPanel;
    }
}