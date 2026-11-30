package gui;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.BorderFactory;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionListener;

/**
 * This class represents the end summary screen of the game. It displays the merchant's details such as
 * their final gold remaining, net profit, and the days/turns that elapsed during the game.
 */
public class EndPanel extends JPanel {
    /** The display label to indicate how the game finished. */
    private final JLabel outcomeLabel;
    /** The display label for the Merchant's name. */
    private final JLabel merchantLabel;
    /** The display label for how many days/turns the game lasted. */
    private final JLabel daysLabel;
    /** The display label for how much gold the Merchant has left when the game finished. */
    private final JLabel finalGoldLabel;
    /** The display label for how much the Merchant profited during the game. */
    private final JLabel profitLabel;
    /** The button to press in order to play again. */
    private final JButton playAgainButton;
    /** The button to press in order to exit the game. */
    private final JButton quitButton;

    /**
     * Creates an EndPanel with the corresponding game summary details
     * (Merchant name, days, final gold, net profit), the needed buttons, and
     * packs it into this.
     */
    public EndPanel() {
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

        JPanel buttonBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonBar.add(playAgainButton);
        buttonBar.add(quitButton);
        add(buttonBar, BorderLayout.SOUTH);
    }

    /**
     * Sets the summary details of the game to this.
     *
     * @param outcome       the outcome message of how the game finished.
     * @param merchantName  the Merchant's name.
     * @param daysElapsed   the number of days the game lasted.
     * @param maxDays       the maximum number of days the game permits.
     * @param finalGold     the amount of gold the Merchant finished the game with.
     * @param profit        the net profit the Merchant accumulated during the game.
     * @param profitPercent the net profit the Merchant accumulated during the game relative to its capital.
     */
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

    /**
     * Adds an ActionListener to this component's start button.
     *
     * @param listener  the ActionListener to be added.
     */
    public void addPlayAgainListener(ActionListener listener) {
        playAgainButton.addActionListener(listener);
    }

    /**
     * Adds an ActionListener to this component's quit button.
     *
     * @param listener  the ActionListener to be added.
     */
    public void addQuitListener(ActionListener listener) {
        quitButton.addActionListener(listener);
    }
}
