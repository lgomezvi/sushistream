package com.sushistream.screens;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.io.IOException;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.SwingConstants;

import com.sushistream.AppFrame;
import com.sushistream.ButtonPainter;
import com.sushistream.ImageID;
import com.sushistream.UIStyle;
import com.sushistream.accounts.Player;
import com.sushistream.persistence.AccountData;

/**
 * Screen for resetting the password of the currently selected player account.
 *
 * <p>This panel is intended for administrative use. It lets an admin enter a replacement
 * password, validates the input, applies the update to the selected player, and persists
 * changes through the account store.
 * 
 * @author Kathy Dong
 */
public class ResetPasswordForPlayerPanel extends JPanel {

    /** Main application frame used for screen navigation and data access. */
    private final AppFrame frame;

    /** Dynamic title that includes the selected player's username when available. */
    private final JLabel titleLabel;

    /** Input field used to enter the replacement password. */
    private final JPasswordField passwordField = new JPasswordField();

    /** Status message label for validation, success, and persistence feedback. */
    private final JLabel messageLabel = new JLabel(" ", SwingConstants.CENTER);

    /**
     * Creates the reset-password panel and initializes all UI controls.
     *
     * <p>The constructor wires submit/back actions and configures the Escape key to return to
     * the player admin controls screen.
     *
     * @param frame application frame used for player context, persistence access, and navigation;
     *              expected to be non-null
     */
    public ResetPasswordForPlayerPanel(AppFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(16, 16));
        setBackground(UIStyle.WHITE_COLOUR);
        setBorder(BorderFactory.createEmptyBorder(36, 56, 28, 56));

        titleLabel = new JLabel("Reset Password for Player", SwingConstants.CENTER);
        titleLabel.setFont(UIStyle.TITLE);
        titleLabel.setForeground(UIStyle.BLACK_COLOUR);
        add(titleLabel, BorderLayout.NORTH);

        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        center.add(Box.createRigidArea(new Dimension(0, 32)));

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(14, 12, 14, 12);
        c.anchor = GridBagConstraints.WEST;

        c.gridx = 0;
        c.gridy = 0;
        JLabel pLabel = new JLabel("New password: ");
        pLabel.setFont(UIStyle.BODY_TEXT);
        form.add(pLabel, c);

        c.gridx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        passwordField.setFont(UIStyle.BODY_TEXT);
        passwordField.setPreferredSize(new Dimension(400, 48));
        passwordField.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
        passwordField.setBackground(new Color(224, 224, 224));
        form.add(passwordField, c);

        Dimension formSize = form.getPreferredSize();
        form.setMaximumSize(formSize);
        form.setAlignmentX(CENTER_ALIGNMENT);

        center.add(form);
        center.add(Box.createRigidArea(new Dimension(0, 24)));

        JButton resetBtn = new JButton("Submit");
        resetBtn.setFont(UIStyle.BODY_TEXT);
        resetBtn.setBackground(UIStyle.BUTTON_COLOUR);
        resetBtn.setForeground(UIStyle.BLACK_COLOUR);
        resetBtn.setOpaque(true);
        resetBtn.setContentAreaFilled(true);
        resetBtn.setBorder(BorderFactory.createEmptyBorder(10, 28, 10, 28));
        resetBtn.setAlignmentX(CENTER_ALIGNMENT);

        resetBtn.addActionListener(this::onResetPassword);

        messageLabel.setFont(UIStyle.BODY_TEXT);
        messageLabel.setForeground(UIStyle.ACCENT1_COLOUR);
        messageLabel.setAlignmentX(CENTER_ALIGNMENT);
        messageLabel.setPreferredSize(new Dimension(800, 40));
        messageLabel.setMaximumSize(new Dimension(800, 40));

        center.add(resetBtn);
        center.add(Box.createRigidArea(new Dimension(0, 24)));
        center.add(messageLabel);

        add(center, BorderLayout.CENTER);

        JPanel bottomBar = new JPanel(new BorderLayout());
        bottomBar.setOpaque(false);
        JButton backBtn = new JButton();
        ButtonPainter.paintButton(backBtn, ImageID.BACK_BUTTON_3);
        backBtn.addActionListener(e -> {
            messageLabel.setText(" ");
            passwordField.setText("");
            frame.showScreen("playerAdminControls");
        });

        getInputMap(javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW).put(javax.swing.KeyStroke.getKeyStroke("ESCAPE"), "goBack");
        getActionMap().put("goBack", new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                messageLabel.setText(" ");
                passwordField.setText("");
                frame.showScreen("playerAdminControls");
            }
        });
        bottomBar.add(backBtn, BorderLayout.WEST);
        add(bottomBar, BorderLayout.SOUTH);
    }

    /**
     * Refreshes the panel state for the currently inspected player.
     *
     * <p>This resets the password input and status message, and updates the title to reflect
     * the selected username when one is available.
     */
    public void refresh() {
        String username = frame.getInspectedPlayerUsername();
        if (username != null) {
            titleLabel.setText("Reset Password for " + username);
        } else {
            titleLabel.setText("Reset Password");
        }
        passwordField.setText("");
        messageLabel.setText(" ");
    }

    /**
     * Handles password reset submission from the UI.
     *
     * <p>Validation includes non-empty password and presence of a selected player. On success,
     * the player's password is updated and saved to persistent storage.
     *
     * @param e action event produced by the submit button
     */
    private void onResetPassword(ActionEvent e) {
        String pass = new String(passwordField.getPassword()).trim();
        String username = frame.getInspectedPlayerUsername();

        if (pass.isEmpty()) {
            messageLabel.setForeground(UIStyle.ACCENT1_COLOUR);
            messageLabel.setText("New password cannot be empty.");
            return;
        }

        if (username == null) {
            messageLabel.setForeground(UIStyle.ACCENT1_COLOUR);
            messageLabel.setText("No player selected.");
            return;
        }

        AccountData data = frame.getAccountData();
        Player player = data.getPlayers().get(username);

        if (player == null) {
            messageLabel.setForeground(UIStyle.ACCENT1_COLOUR);
            messageLabel.setText("Player not found in records.");
            return;
        }

        player.updatePassword(pass);

        try {
            frame.getAccountStore().save(data);
            messageLabel.setForeground(new Color(0, 153, 0)); // Success green color
            messageLabel.setText("Password has been successfully reset.");
            passwordField.setText("");
        } catch (IOException ex) {
            ex.printStackTrace();
            messageLabel.setForeground(UIStyle.ACCENT1_COLOUR);
            messageLabel.setText("Error saving: " + ex.getMessage());
        }
    }
}