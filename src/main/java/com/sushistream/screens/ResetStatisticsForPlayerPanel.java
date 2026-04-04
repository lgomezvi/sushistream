package com.sushistream.screens;

import com.sushistream.AppFrame;
import com.sushistream.ButtonPainter;
import com.sushistream.ImageID;
import com.sushistream.UIStyle;
import com.sushistream.accounts.Player;
import java.awt.*;
import javax.swing.*;

/**
 * Screen for confirming and executing a reset of a selected player's statistics.
 *
 * <p>This panel is used by administrators to clear a player's gameplay statistics and remove
 * their global high-score entry. It provides a confirmation action, feedback messaging, and
 * navigation back to the admin controls screen.
 * 
 * @author Kathy Dong
 */
public class ResetStatisticsForPlayerPanel extends JPanel {

    /** Main application frame used for navigation and account data access. */
    private final AppFrame frame;

    /** Dynamic title label that includes the selected username when available. */
    private final JLabel titleLabel;

    /** Label used to display confirmation, success, and error messages. */
    private final JLabel confirmationLabel = new JLabel(" ", SwingConstants.CENTER);

    /**
     * Creates the reset-statistics confirmation panel.
     *
     * <p>The constructor initializes layout, confirmation controls, feedback label, and Escape/
     * Back navigation to the player admin controls screen.
     *
     * @param frame application frame used for player context, persistence access, and navigation;
     *              expected to be non-null
     */
    public ResetStatisticsForPlayerPanel(AppFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(24, 24));
        setBackground(UIStyle.WHITE_COLOUR);
        setBorder(BorderFactory.createEmptyBorder(48, 64, 32, 64));

        titleLabel = new JLabel("Reset Statistics for Player", SwingConstants.CENTER);
        titleLabel.setFont(UIStyle.getTitle());
        titleLabel.setForeground(UIStyle.BLACK_COLOUR);
        add(titleLabel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setOpaque(false);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));

        centerPanel.add(Box.createVerticalGlue());

        JLabel sureLabel = new JLabel("Are you sure?", SwingConstants.CENTER);
        sureLabel.setFont(UIStyle.getHeadingOne());
        sureLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerPanel.add(sureLabel);

        centerPanel.add(Box.createRigidArea(new Dimension(0, 32)));

        JButton yesBtn = new JButton("Yes");
        yesBtn.setFont(UIStyle.getBodyText());
        yesBtn.setBackground(UIStyle.BUTTON_COLOUR);
        yesBtn.setForeground(UIStyle.BLACK_COLOUR);
        yesBtn.setOpaque(true);
        yesBtn.setContentAreaFilled(true);
        yesBtn.setBorder(BorderFactory.createEmptyBorder(10, 28, 10, 28));
        yesBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        yesBtn.addActionListener(e -> onResetStats());
        centerPanel.add(yesBtn);

        centerPanel.add(Box.createVerticalGlue());

        confirmationLabel.setFont(UIStyle.getBodyText());
        confirmationLabel.setForeground(UIStyle.BLACK_COLOUR);
        confirmationLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        confirmationLabel.setOpaque(false);
        confirmationLabel.setPreferredSize(new Dimension(500, 80));
        confirmationLabel.setMaximumSize(new Dimension(500, 80));
        
        centerPanel.add(confirmationLabel);
        centerPanel.add(Box.createVerticalStrut(16));

        add(centerPanel, BorderLayout.CENTER);

        JPanel bottomBar = new JPanel(new BorderLayout());
        bottomBar.setOpaque(false);
        JButton backBtn = new JButton();
        ButtonPainter.paintButton(backBtn, ImageID.BACK_BUTTON_3);
        backBtn.addActionListener(e -> {
            confirmationLabel.setText(" ");
            frame.showScreen("playerAdminControls");
        });

        getInputMap(javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW).put(javax.swing.KeyStroke.getKeyStroke("ESCAPE"), "goBack");
        getActionMap().put("goBack", new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                confirmationLabel.setText(" ");
                frame.showScreen("playerAdminControls");
            }
        });
        bottomBar.add(backBtn, BorderLayout.WEST);
        add(bottomBar, BorderLayout.SOUTH);
    }

    /**
     * Refreshes panel content for the currently inspected player.
     *
     * <p>Updates the title text to include the selected username and clears any prior
     * confirmation message.
     */
    public void refresh() {
        String username = frame.getInspectedPlayerUsername();
        if (username != null) {
            titleLabel.setText("Reset Statistics for " + username);
        } else {
            titleLabel.setText("Reset Statistics");
        }
        setConfirmationMessage("");
    }

    /**
     * Updates the confirmation feedback label.
     *
     * <p>Blank or null messages are normalized to a single-space placeholder to preserve layout
     * height.
     *
     * @param msg message to display in the feedback label
     */
    private void setConfirmationMessage(String msg) {
        if (msg == null || msg.trim().isEmpty()) {
            confirmationLabel.setText(" ");
        } else {
            confirmationLabel.setText(msg);
        }
        repaint();
    }

    /**
     * Performs the statistics reset for the currently selected player.
     *
     * <p>The operation validates player selection, clears player stats, removes the player's
     * global high score entry, and persists account data. User feedback is shown in the
     * confirmation label.
     */
    private void onResetStats() {
        String username = frame.getInspectedPlayerUsername();
        if (username == null) {
            setConfirmationMessage("No player selected.");
            return;
        }

        Player player = frame.getAccountData().getPlayers().get(username);
        if (player == null) {
            setConfirmationMessage("Player not found.");
            return;
        }

        player.resetStats();
        frame.getAccountData().removeGlobalHighScore(username);
        try {
            frame.getAccountStore().save(frame.getAccountData());
            setConfirmationMessage("Statistics have been successfully reset.");
        } catch (java.io.IOException ex) {
            ex.printStackTrace();
            setConfirmationMessage("Error saving data.");
        }
    }
}
