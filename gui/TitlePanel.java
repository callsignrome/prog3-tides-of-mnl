package gui;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.Box;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionListener;

/**
 * This class represents the title screen of the game. It displays the title card,
 * and the corresponding action buttons for starting and quitting.
 */
public class TitlePanel extends JPanel{
    /** The button that will start the game when clicked. */
    private JButton startButton;
    /** The button that will terminate the game when clicked. */
    private JButton quitButton;
    /** The display label for the game's title. */
    private JLabel title;

    /**
     * Creates a TitlePanel with the game title and the two buttons. It sets the corresponding
     * font for the title and buttons and dimensions and packs it into this component.
     */
    public TitlePanel() {
        super(new BorderLayout(12, 12));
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

    /**
     * Adds an ActionListener to this component's start button.
     *
     * @param listener  the ActionListener to be added.
     */
    public void addStartListener(ActionListener listener) {
        startButton.addActionListener(listener);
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
