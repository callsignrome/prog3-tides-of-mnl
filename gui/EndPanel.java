package gui;

import javax.swing.*;
import java.awt.*;

public class EndPanel extends JPanel {
    private final GameFrame gameFrame;
    private final JLabel outcomeLabel;
    private final JLabel merchantLabel;
    private final JLabel daysLabel;
    private final JLabel finalGoldLabel;
    private final JLabel profitLabel;
    private final JButton playAgainButton;
    private final JButton quitButton;

    public EndPanel(GameFrame g) {
        gameFrame = g;
        super(new BorderLayout(12, 12));
        setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));

        outcomeLabel = new JLabel("Quest Complete", JLabel.CENTER);
        outcomeLabel.setFont(outcomeLabel.getFont().deriveFont(Font.BOLD, 24f));
        add(outcomeLabel, BorderLayout.NORTH);

        JPanel statsPanel = new JPanel(new GridLayout(4, 1, 8, 8));
        statsPanel.setBorder(BorderFactory.createTitledBorder("Final Summary"));

        merchantLabel = new JLabel("Merchant: -");
        daysLabel = new JLabel("Days Elapsed: 0 / 30");
        finalGoldLabel = new JLabel("Final Gold: 0");
        profitLabel = new JLabel("Net Profit: 0 (0.00%)");

        statsPanel.add(merchantLabel);
        statsPanel.add(daysLabel);
        statsPanel.add(finalGoldLabel);
        statsPanel.add(profitLabel);
        add(statsPanel, BorderLayout.CENTER);

        playAgainButton = new JButton("Play Again");
        quitButton = new JButton("Quit");
        addActionListeners();

        JPanel buttonBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonBar.add(playAgainButton);
        buttonBar.add(quitButton);
        add(buttonBar, BorderLayout.SOUTH);
    }

    public void setSummary(
            String outcome,
            String merchantName,
            int daysElapsed,
            int maxDays,
            int finalGold,
            int profit,
            double profitPercent
    ) {
        outcomeLabel.setText(outcome);
        merchantLabel.setText("Merchant: " + merchantName);
        daysLabel.setText("Days Elapsed: " + daysElapsed + " / " + maxDays);
        finalGoldLabel.setText("Final Gold: " + finalGold);
        profitLabel.setText(String.format("Net Profit: %d (%.2f%%)", profit, profitPercent));
    }

    public void addActionListeners() {
        playAgainButton.addActionListener(e -> {
            gameFrame.displayScreen(GameFrame.TITLE_SCREEN);
        });
        quitButton.addActionListener(e -> System.exit(0));
    }
}
