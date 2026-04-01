package com.sushistream.screens;

import com.sushistream.AppFrame;
import com.sushistream.ButtonPainter;
import com.sushistream.ImageID;
import com.sushistream.UIStyle;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class PlayerScreenPanel extends JPanel {

    private final AppFrame frame;
    private final JLabel welcomeLabel;

    public PlayerScreenPanel(AppFrame frame){
        this.frame = frame;

        setLayout(new BorderLayout(24, 24));
        setBackground(UIStyle.WHITE_COLOUR);
        setBorder(BorderFactory.createEmptyBorder(48, 48, 48, 48));

        welcomeLabel = new JLabel("Welcome,<br>[username]", SwingConstants.CENTER);
        welcomeLabel.setFont(UIStyle.TITLE);
        welcomeLabel.setForeground(UIStyle.BLACK_COLOUR);
        welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        refreshWelcomeText();
        add(welcomeLabel, BorderLayout.NORTH);

        JPanel buttonsRow = new JPanel(new GridLayout(1, 5, 28, 0));
        buttonsRow.setOpaque(false);

        buttonsRow.add(createMenuItem(
                "New<br>Game",
                ImageID.BEAR_BUTTON_3,
                e -> {
                    String username = frame.getCurrentPlayerUsername();
                    if (username != null) {
                        com.sushistream.accounts.Player p = frame.getAccountData().getPlayers().get(username);
                    }
                    frame.setCurrentLevel(1);
                    frame.showScreen("gameplay");
                }));
        buttonsRow.add(createMenuItem(
                "Select a<br>Level",
                ImageID.STAR_BUTTON_3,
                e -> frame.showScreen("chooseLevel")));
        buttonsRow.add(createMenuItem(
                "Typing<br>Stats",
                ImageID.FISH_BUTTON_3,
                e -> frame.showScreen("typingStatistics")));
        buttonsRow.add(createMenuItem(
                "Item<br>Shop",
                ImageID.LOCK_BUTTON_3,
                e -> frame.showScreen("itemShop")));
        buttonsRow.add(createMenuItem(
                "Logout",
                ImageID.DOOR_BUTTON_3,
                e -> {
                    frame.setCurrentPlayerUsername(null);
                    frame.showScreen("mainMenu");
                }));

        add(buttonsRow, BorderLayout.SOUTH);
    }

    public void refreshWelcomeText() {
        String username = frame.getCurrentPlayerUsername();
        if (username == null || username.isBlank()) {
            username = "[username]";
        }
        welcomeLabel.setText("<html><div style='text-align: center;'>Welcome,<br>" + username + "</div></html>");
    }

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

        JLabel label = new JLabel("<html><div style='text-align: center;'>" + labelText + "</div></html>", SwingConstants.CENTER);
        label.setFont(UIStyle.BODY_TEXT);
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
