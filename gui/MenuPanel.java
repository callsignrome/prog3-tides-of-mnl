package gui;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JSpinner;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.BorderFactory;
import javax.swing.SpinnerNumberModel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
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

    /** The Map associating each port name with its port-type selector dropdown. */
    private final Map<String, JComboBox<String>> portSelectors = new LinkedHashMap<>();
    /** Map associating each good name with its good-type selector dropdown. */
    private final Map<String, JComboBox<String>> goodSelectors = new LinkedHashMap<>();

    /** The button that will make the screen return to the previous setup screen. */
    private final JButton backButton;
    /** The button that will make the screen proceed to the next setup screen. */
    private final JButton nextButton;
    /** The button that will finalize the assignments and start the game at Day 0.*/
    private final JButton startButton;
    /** The label for displaying any feedback message from the system. */
    private final JLabel statusLabel;

    /** The step number indicating which part of the setup the menu is in. */
    private int step = 0;
    /** The array of step names of the menu setup process. */
    private final String[] stepNames = {"MERCHANT", "PORTS", "GOODS"};
    /** The array of Port names. */
    private final String[] ports = {"Tondo", "Manila", "Pandakan", "Sapa"};
    /** The array of Good names. */
    private final String[] goods = {"Coconut", "Rice", "Silk", "Gun"};

    /**
     * Creates a MenuPanel that starts at Merchant details step. Adds the
     * corresponding cards for the Port-assignment and Good-assignment steps,
     * the buttons and status label and packs it into this component.
     */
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

    /**
     * Switches the screen to the next step of the menu setup process.
     */
    private void nextStep() {
        statusLabel.setText(" ");
        menuScreens.show(cards, stepNames[step]);
        backButton.setVisible(step > 0);
        nextButton.setVisible(step < stepNames.length - 1);
        startButton.setVisible(step == stepNames.length - 1);
    }

    /**
     * Gets the Merchant name entered into the text field.
     * @return  the Merchant name.
     */
    public String getMerchantName() {
        return merchantNameField.getText().trim();
    }

    /**
     * Gets the starting capital chosen from the dropdown or entered into the text field.
     * @return  the starting capital.
     */
    public int getStartingCapital() {
        return ((Number) startingCapitalSpinner.getValue()).intValue();
    }

    /**
     * Gets the target profit chosen from the dropdown or entered into the text field.
     * @return  the target profit.
     */
    public double getTargetProfitPercent() {
        return ((Number) targetProfitSpinner.getValue()).doubleValue();
    }

    /**
     * Gets the map that has the port name and its corresponding port type that was selected by the player.
     * @return the map of the port name string key and port type value.
     */
    public Map<String, String> getSelectedPortTypes() {
        Map<String, String> map = new LinkedHashMap<>();
        portSelectors.forEach((k, v) -> map.put(k, (String) v.getSelectedItem()));
        return map;
    }

    /**
     * Gets the map that has the good name and its corresponding good type that was selected by the player.
     * @return the map of the good name string key and good type value.
     */
    public Map<String, String> getSelectedGoodTypes() {
        Map<String, String> map = new LinkedHashMap<>();
        goodSelectors.forEach((k, v) -> map.put(k, (String) v.getSelectedItem()));
        return map;
    }

    /**
     * Adds an ActionListener to this component's start button.
     * @param listener  the ActionListener to be added.
     */
    public void addStartListener(ActionListener listener) {
        startButton.addActionListener(listener);
    }

    /**
     * Gets the status label of this component.
     * @return  the status label.
     */
    public JLabel getStatusLabel() {
        return statusLabel;
    }
}