package gui;

import javax.swing.*;
import java.awt.*;

public class TitlePanel extends JPanel{
    private final GameFrame gameFrame;
    private JButton startButton;
    private JButton quitButton;
    private JLabel title;

    public TitlePanel(GameFrame gameFrame) {
        super(new BorderLayout(12, 12));
        this.gameFrame = gameFrame;
        setBorder(BorderFactory.createEmptyBorder(24, 36, 24, 36));

        startButton = new JButton("Start");
        quitButton = new JButton("Quit");
        title = new JLabel("Tides of Manila: A Merchant Quest");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 42f));

        Font buttonFont = startButton.getFont().deriveFont(Font.BOLD, 18f);
        startButton.setFont(buttonFont);
        quitButton.setFont(buttonFont);

        Dimension buttonSize = new Dimension(
                Math.max(180, Math.max(startButton.getPreferredSize().width, quitButton.getPreferredSize().width) + 32),
                Math.max(48, Math.max(startButton.getPreferredSize().height, quitButton.getPreferredSize().height) + 12)
        );
        startButton.setPreferredSize(buttonSize);
        startButton.setMinimumSize(buttonSize);
        startButton.setMaximumSize(buttonSize);
        quitButton.setPreferredSize(buttonSize);
        quitButton.setMinimumSize(buttonSize);
        quitButton.setMaximumSize(buttonSize);
        addActionListeners();

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        startButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        quitButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        buttonPanel.setOpaque(false);
        buttonPanel.add(startButton);
        buttonPanel.add(Box.createVerticalStrut(45));
        buttonPanel.add(quitButton);

        JPanel leftWrapper = new JPanel(new GridBagLayout());
        leftWrapper.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        leftWrapper.add(buttonPanel, gbc);

        add(title, BorderLayout.NORTH);
        add(leftWrapper, BorderLayout.WEST);
    }

    public void addActionListeners() {
        startButton.addActionListener(e -> {
            gameFrame.displayScreen(GameFrame.MENU_SCREEN);
        });
        quitButton.addActionListener(e -> System.exit(0));
    }

}
