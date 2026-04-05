package com.sushistream.screens;

import com.sushistream.AppFrame;
import com.sushistream.ButtonPainter;
import com.sushistream.ImageID;
import com.sushistream.UIStyle;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Admin controls for each player when selected in Player Management.
 * 
 * @author Laura Gomez
 */
public class PlayerAdminControlsPanel extends JPanel {

    // Reference to the main application frame for screen switching and player context:
    private final AppFrame frame;
    // Dynamic title label updated with the inspected player's username when the panel is shown:
    private final JLabel title;

    /**
     * Constructs the PlayerAdminControlsPanel. The title dynamically updates to show
     * the inspected player's username when the panel becomes visible.
     * @param frame the main application frame used for screen navigation and player context
     */
    public PlayerAdminControlsPanel(AppFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(24, 24));
        setBackground(new Color(245, 245, 245));
        setBorder(BorderFactory.createEmptyBorder(48, 48, 48, 48));

        title = new JLabel("Admin Controls", SwingConstants.CENTER);
        title.setFont(UIStyle.getTitle());
        title.setForeground(UIStyle.BLACK_COLOUR);
        add(title, BorderLayout.NORTH);

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                String player = frame.getInspectedPlayerUsername();
                if (player != null) {
                    title.setText("Admin Controls for " + player);
                } else {
                    title.setText("Admin Controls");
                }
            }
        });

        // Center Wrapper
        JPanel centerWrapper = new JPanel();
        centerWrapper.setOpaque(false);
        centerWrapper.setLayout(new BoxLayout(centerWrapper, BoxLayout.Y_AXIS));
        centerWrapper.add(Box.createVerticalGlue());
        
        JPanel buttonsRow = new JPanel(new GridLayout(1, 3, 28, 0));
        buttonsRow.setOpaque(false);
        buttonsRow.setMaximumSize(new Dimension(600, 200));

        buttonsRow.add(createMenuItem(
                "<html><div style='text-align: center;'>Typing<br>Statistics</div></html>",
                ImageID.FISH_BUTTON_3,
                e -> frame.showScreen("playerTypingStatistics")));
                
        buttonsRow.add(createMenuItem(
                "<html><div style='text-align: center;'>Reset<br>Password</div></html>",
                ImageID.RETRY_BUTTON_3,
                e -> frame.showScreen("resetPasswordForPlayer")));
                
        buttonsRow.add(createMenuItem(
                "<html><div style='text-align: center;'>Reset Typing<br>Statistics</div></html>",
                ImageID.RETRY_BUTTON_3,
                e -> frame.showScreen("resetStatisticsForPlayer")));

        centerWrapper.add(buttonsRow);
        centerWrapper.add(Box.createVerticalGlue());
        
        add(centerWrapper, BorderLayout.CENTER);

        // Bottom Bar
        JPanel bottomBar = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 0));
        bottomBar.setOpaque(false);
        JButton backBtn = new JButton();
        ButtonPainter.paintButton(backBtn, ImageID.BACK_BUTTON_3);
        backBtn.addActionListener(e -> frame.showScreen("playerManagement"));

        getInputMap(javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW).put(javax.swing.KeyStroke.getKeyStroke("ESCAPE"), "goBack");
        getActionMap().put("goBack", new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                frame.showScreen("playerManagement");
            }
        });
        bottomBar.add(backBtn);
        
        add(bottomBar, BorderLayout.SOUTH);
    }

    /**
     * Creates a menu item composed of an icon button and a text label.
     * @param labelText the HTML-formatted text to display below the button
     * @param iconKey the ImageID of the icon to paint on the button
     * @param action the action to perform when the button is clicked
     * @return a JPanel containing the icon button and label
     */
    private JPanel createMenuItem(String labelText, ImageID iconKey, java.awt.event.ActionListener action) {
        JPanel item = new JPanel();
        item.setOpaque(false);
        item.setLayout(new BoxLayout(item, BoxLayout.Y_AXIS));

        JButton button = new JButton();
        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setBorder(BorderFactory.createEmptyBorder());
        ButtonPainter.paintButton(button, iconKey);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.addActionListener(action);

        JLabel label = new JLabel(labelText, SwingConstants.CENTER);
        label.setFont(UIStyle.getBodyText());
        label.setForeground(UIStyle.BLACK_COLOUR);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setPreferredSize(new Dimension(140, 52));
        label.setMaximumSize(new Dimension(140, 52));

        item.add(button);
        item.add(Box.createRigidArea(new Dimension(0, 12)));
        item.add(label);
        return item;
    }


}
