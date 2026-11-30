package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

public class GamePanel extends JPanel {
    private final JLabel merchantLabel;
    private final JLabel portLabel;
    private final JLabel dayLabel;
    private final JLabel goldLabel;
    private final JLabel profitLabel;
    private final JLabel statusLabel;

    private final JTextArea marketArea;
    private final JTextArea cargoArea;

    private final JComboBox<String> goodBox;
    private final JSpinner quantitySpinner;
    private final JComboBox<String> destinationBox;

    private final JButton buyButton;
    private final JButton sellButton;
    private final JButton travelButton;
    private final JButton quitButton;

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

    public void setStatus(String message) {
        statusLabel.setText(message == null || message.isBlank() ? " " : message);
    }

    public String getSelectedGood() {
        return (String) goodBox.getSelectedItem();
    }

    public int getQuantity() {
        return ((Number) quantitySpinner.getValue()).intValue();
    }

    public String getDestinationPort() {
        return (String) destinationBox.getSelectedItem();
    }

    public void addBuyListener(ActionListener listener) {
        buyButton.addActionListener(listener);
    }

    public void addSellListener(ActionListener listener) {
        sellButton.addActionListener(listener);
    }

    public void addTravelListener(ActionListener listener) {
        travelButton.addActionListener(listener);
    }

    public void addQuitListener(ActionListener listener) {
        quitButton.addActionListener(listener);
    }
}
