package gui;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.BorderFactory;
import javax.swing.JScrollPane;
import javax.swing.SpinnerNumberModel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Font;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * This class represents the main game screen at where the player
 * buys and sells goods, travels to different ports, and has the
 * option to retire from the game early.
 */
public class GamePanel extends JPanel {
    /** The display label of the Merchant's name. */
    private final JLabel merchantLabel;
    /** The display label of the Port's name. */
    private final JLabel portLabel;
    /** The display label of the current day of the game. */
    private final JLabel dayLabel;
    /** The display label of the current gold amount. */
    private final JLabel goldLabel;
    /** The display label of the current net profit and its corresponding percantage. */
    private final JLabel profitLabel;
    /** The display label for the feedback message when an action resolves. */
    private final JLabel statusLabel;

    /** The text area where the Port's market prices are written to. */
    private final JTextArea marketArea;
    /** The text area where the Merchant's current Vessel's cargo is written to. */
    private final JTextArea cargoArea;

    /** The dropdown box that lets the player choose which good to buy or sell. */
    private final JComboBox<String> goodBox;
    /** The spinner that lets the player choose how many of a certain good to buy or sell. */
    private final JSpinner quantitySpinner;
    /** The dropdown box that lets the player choose which Port to travel to. */
    private final JComboBox<String> destinationBox;

    /** The button that resolves the buy action. */
    private final JButton buyButton;
    /** The button that resolves the sell action. */
    private final JButton sellButton;
    /** The button that resolves the travel action. */
    private final JButton travelButton;
    /** The button that resolves that quit action. */
    private final JButton quitButton;

    /**
     * Creates a GamePanel screen with the corresponding labels of the
     * game's details, text areas for the port and vessel cargo information,
     * and the action buttons, dropdowns, and spinners, and packs it into
     * this component.
     */
    public GamePanel() {
        super(new BorderLayout(12, 12));
        setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        merchantLabel = new JLabel("Merchant: -");
        portLabel = new JLabel("Port: -");
        dayLabel = new JLabel("Day: 0 / 30");
        goldLabel = new JLabel("Gold: 0");
        profitLabel = new JLabel("Profit: 0 (0.00%)");
        statusLabel = new JLabel(" ");

        JPanel topBar = new JPanel(new GridLayout(1, 5, 10, 4));
        topBar.setBorder(BorderFactory.createTitledBorder("Status"));
        topBar.add(merchantLabel);
        topBar.add(portLabel);
        topBar.add(dayLabel);
        topBar.add(goldLabel);
        topBar.add(profitLabel);
        add(topBar, BorderLayout.NORTH);

        Font mono = new Font(Font.MONOSPACED, Font.PLAIN, 12);
        marketArea = new JTextArea(10, 30);
        marketArea.setEditable(false);
        marketArea.setFont(mono);

        cargoArea = new JTextArea(10, 30);
        cargoArea.setEditable(false);
        cargoArea.setFont(mono);

        JPanel marketPanel = new JPanel(new BorderLayout());
        marketPanel.setBorder(BorderFactory.createTitledBorder("Port Market"));
        marketPanel.add(new JScrollPane(marketArea), BorderLayout.CENTER);

        JPanel cargoPanel = new JPanel(new BorderLayout());
        cargoPanel.setBorder(BorderFactory.createTitledBorder("Cargo Hold"));
        cargoPanel.add(new JScrollPane(cargoArea), BorderLayout.CENTER);

        JPanel centerGrid = new JPanel(new GridLayout(1, 2, 12, 12));
        centerGrid.add(marketPanel);
        centerGrid.add(cargoPanel);
        add(centerGrid, BorderLayout.CENTER);

        goodBox = new JComboBox<>(new String[]{"Coconut", "Rice", "Silk", "Gun"});
        quantitySpinner = new JSpinner(new SpinnerNumberModel(1, 1, 75, 1));
        destinationBox = new JComboBox<>();

        buyButton = new JButton("Buy");
        sellButton = new JButton("Sell");
        travelButton = new JButton("Travel");
        quitButton = new JButton("Quit");

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        actions.add(new JLabel("Good:"));
        actions.add(goodBox);
        actions.add(new JLabel("Qty:"));
        actions.add(quantitySpinner);
        actions.add(buyButton);
        actions.add(sellButton);
        actions.add(new JLabel("To:"));
        actions.add(destinationBox);
        actions.add(travelButton);
        actions.add(quitButton);

        statusLabel.setBorder(BorderFactory.createTitledBorder("Log"));
        JPanel bottom = new JPanel(new BorderLayout(8, 8));
        bottom.add(statusLabel, BorderLayout.NORTH);
        bottom.add(actions, BorderLayout.SOUTH);
        add(bottom, BorderLayout.SOUTH);
    }

    /**
     * Refreshes the labels to correspond to the current game state.
     * @param merchantName      the Merchant's name.
     * @param portInfo          the Port's name, type, and type description.
     * @param day               the current day.
     * @param maxDays           the maximum amount of days the game has.
     * @param gold              the current amount of gold the Merchant has.
     * @param profit            the current profit amount in terms of gold.
     * @param profitPercent     the current profit percentage in terms of the starting capital.
     * @param marketText        the text containing the current market prices.
     * @param cargoText         the text contaning the current vessel cargo load.
     * @param destinations      the List of destinations that can be travelled to.
     */
    public void updateView(
            String merchantName,
            String portInfo,
            int day,
            int maxDays,
            int gold,
            int profit,
            double profitPercent,
            String marketText,
            String cargoText,
            List<String> destinations
    ) {
        merchantLabel.setText("Merchant: " + merchantName);
        portLabel.setText("Port: " + portInfo);
        dayLabel.setText("Day: " + day + " / " + maxDays);
        goldLabel.setText("Gold: " + gold);
        profitLabel.setText(String.format("Profit: %d (%.2f%%)", profit, profitPercent));
        marketArea.setText(marketText);
        cargoArea.setText(cargoText);

        destinationBox.removeAllItems();
        if (destinations != null) {
            for (String dest : destinations) {
                destinationBox.addItem(dest);
            }
        }
        travelButton.setEnabled(destinationBox.getItemCount() > 0);
    }

    /**
     * Sets the status message of the status label.
     * @param message the status message.
     */
    public void setStatus(String message) {
        statusLabel.setText(message == null || message.isBlank() ? " " : message);
    }

    /**
     * Gets the selected good from the dropdown box.
     * @return  the selected good's name.
     */
    public String getSelectedGood() {
        return (String) goodBox.getSelectedItem();
    }

    /**
     * Gets the quantity of the good selected from the spinner.
     * @return  the number of goods selected to be bought or sold.
     */
    public int getQuantity() {
        return ((Number) quantitySpinner.getValue()).intValue();
    }

    /**
     * Gets the name of the port that was chosen to be travelled to.
     * @return  the name of the destination port.
     */
    public String getDestinationPort() {
        return (String) destinationBox.getSelectedItem();
    }

    /**
     * Adds an ActionListener to this component's buy button.
     * @param listener  the ActionListener to be added.
     */
    public void addBuyListener(ActionListener listener) {
        buyButton.addActionListener(listener);
    }

    /**
     * Adds an ActionListener to this component's sell button.
     * @param listener  the ActionListener to be added.
     */
    public void addSellListener(ActionListener listener) {
        sellButton.addActionListener(listener);
    }

    /**
     * Adds an ActionListener to this component's travel button.
     * @param listener  the ActionListener to be added.
     */
    public void addTravelListener(ActionListener listener) {
        travelButton.addActionListener(listener);
    }

    /**
     * Adds an ActionListener to this component's quit button.
     * @param listener  the ActionListener to be added.
     */
    public void addQuitListener(ActionListener listener) {
        quitButton.addActionListener(listener);
    }
}
