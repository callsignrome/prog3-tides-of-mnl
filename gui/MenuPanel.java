package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * This class represents the menu screen of the game. It allows the player
 * to set up the Merchant's details (name, gold, capital), and assign types
 * to the corresponding Ports (Free, Taxed, Closed) and Goods (Staple, Luxury,
 * Contraband).
 */
public class MenuPanel extends JPanel {
    /** The CardLayout that runs through the different setup screens. */
    private CardLayout menuScreens;
    /** The buffered panel that switches between each setup screen. */
    private final JPanel cards;

    /** The text field for inputting the Merchant name. */
    private final JTextField merchantNameField;
    /** The spinner for inputting the Merchant's starting capital. */
    private final JSpinner startingCapitalSpinner;
    /** The spinner for inputting the Merchant's target profit. */
    private final JSpinner targetProfitSpinner;


    private final Map<String, JComboBox<String>> portSelectors = new LinkedHashMap<>();
    private final Map<String, JComboBox<String>> goodSelectors = new LinkedHashMap<>();

    private final JButton backButton;
    private final JButton nextButton;
    private final JButton startButton;
    private final JLabel statusLabel;

    private int step = 0;
    private final String[] stepNames = {"MERCHANT", "PORTS", "GOODS"};
    private final String[] ports = {"Tondo", "Manila", "Pandakan", "Sapa"};
    private final String[] goods = {"Coconut", "Rice", "Silk", "Gun"};

    public MenuPanel() {
        super(new BorderLayout(12, 12));
        setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));

        menuScreens = new CardLayout();
        cards = new JPanel(menuScreens);

        JLabel title = new JLabel("Setup your Quest");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 22f));
        add(title, BorderLayout.NORTH);

        JPanel merchantCard = new JPanel(new GridLayout(3, 2, 10, 10));
        merchantCard.setBorder(BorderFactory.createTitledBorder("1. Merchant & Goal"));
        merchantNameField = new JTextField(18);
        startingCapitalSpinner = new JSpinner(new SpinnerNumberModel(100, 1, 1_000_000, 10));
        targetProfitSpinner = new JSpinner(new SpinnerNumberModel(20.0, 20.0, 10_000.0, 5.0));
        merchantCard.add(new JLabel("Merchant Name:"));
        merchantCard.add(merchantNameField);
        merchantCard.add(new JLabel("Starting Capital:"));
        merchantCard.add(startingCapitalSpinner);
        merchantCard.add(new JLabel("Target Profit (%):"));
        merchantCard.add(targetProfitSpinner);

        JPanel portsCard = new JPanel(new GridLayout(2, 2, 10, 10));
        portsCard.setBorder(BorderFactory.createTitledBorder("2. Port Types"));
        String[] portTypes = {"Free", "Taxed", "Closed"};
        String[] defaultPortTypes = {"Taxed", "Free", "Taxed", "Closed"};
        for (int i = 0; i < ports.length; i++) {
            JComboBox<String> box = new JComboBox<>(portTypes);
            box.setSelectedItem(defaultPortTypes[i]);
            portSelectors.put(ports[i], box);
            JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT));
            row.add(new JLabel(ports[i] + ":"));
            row.add(box);
            portsCard.add(row);
        }

        JPanel goodsCard = new JPanel(new GridLayout(2, 2, 10, 10));
        goodsCard.setBorder(BorderFactory.createTitledBorder("3. Good Types"));
        String[] goodTypes = {"Staple", "Luxury", "Contraband"};
        String[] defaultGoodTypes = {"Staple", "Staple", "Luxury", "Contraband"};
        for (int i = 0; i < goods.length; i++) {
            JComboBox<String> box = new JComboBox<>(goodTypes);
            box.setSelectedItem(defaultGoodTypes[i]);
            goodSelectors.put(goods[i], box);
            JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT));
            row.add(new JLabel(goods[i] + ":"));
            row.add(box);
            goodsCard.add(row);
        }

        cards.add(merchantCard, stepNames[0]);
        cards.add(portsCard, stepNames[1]);
        cards.add(goodsCard, stepNames[2]);
        add(cards, BorderLayout.CENTER);

        statusLabel = new JLabel(" ");
        backButton = new JButton("Back");
        nextButton = new JButton("Next");
        startButton = new JButton("Start Game");

        backButton.addActionListener(e -> {
            if (step > 0) {
                step--;
                nextStep();
            }
        });

        nextButton.addActionListener(e -> {
            if (step == 0 && merchantNameField.getText().trim().isEmpty()) {
                statusLabel.setText("Enter a merchant name first.");
                return;
            }
            if (step < stepNames.length - 1) {
                step++;
                nextStep();
            }
        });

        JPanel navBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        navBar.add(backButton);
        navBar.add(nextButton);
        navBar.add(startButton);

        JPanel footer = new JPanel(new BorderLayout(6, 6));
        footer.add(statusLabel, BorderLayout.NORTH);
        footer.add(navBar, BorderLayout.SOUTH);
        add(footer, BorderLayout.SOUTH);

        nextStep();
    }

    private void nextStep() {
        statusLabel.setText(" ");
        menuScreens.show(cards, stepNames[step]);
        backButton.setVisible(step > 0);
        nextButton.setVisible(step < stepNames.length - 1);
        startButton.setVisible(step == stepNames.length - 1);
    }

    public String getMerchantName() {
        return merchantNameField.getText().trim();
    }

    public int getStartingCapital() {
        return ((Number) startingCapitalSpinner.getValue()).intValue();
    }

    public double getTargetProfitPercent() {
        return ((Number) targetProfitSpinner.getValue()).doubleValue();
    }

    public Map<String, String> getSelectedPortTypes() {
        Map<String, String> map = new LinkedHashMap<>();
        portSelectors.forEach((k, v) -> map.put(k, (String) v.getSelectedItem()));
        return map;
    }

    public Map<String, String> getSelectedGoodTypes() {
        Map<String, String> map = new LinkedHashMap<>();
        goodSelectors.forEach((k, v) -> map.put(k, (String) v.getSelectedItem()));
        return map;
    }

    public void addStartListener(ActionListener listener) {
        startButton.addActionListener(listener);
    }

    public JLabel getStatusLabel() {
        return statusLabel;
    }


}