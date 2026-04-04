package com.sushistream.screens;

import com.sushistream.AppFrame;
import com.sushistream.ButtonPainter;
import com.sushistream.ImageID;
import com.sushistream.UIStyle;
import com.sushistream.accounts.Player;
import java.awt.*;
import javax.swing.*;

public class ResetStatisticsForPlayerPanel extends JPanel {

    private final AppFrame frame;
    private final JLabel titleLabel;
    private final JLabel confirmationLabel = new JLabel(" ", SwingConstants.CENTER);

    public ResetStatisticsForPlayerPanel(AppFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(24, 24));
        setBackground(UIStyle.WHITE_COLOUR);
        setBorder(BorderFactory.createEmptyBorder(48, 64, 32, 64));

        titleLabel = new JLabel("Reset Statistics for Player", SwingConstants.CENTER);
        titleLabel.setFont(UIStyle.TITLE);
        titleLabel.setForeground(UIStyle.BLACK_COLOUR);
        add(titleLabel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setOpaque(false);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));

        centerPanel.add(Box.createVerticalGlue());

        JLabel sureLabel = new JLabel("Are you sure?", SwingConstants.CENTER);
        sureLabel.setFont(UIStyle.HEADING_ONE);
        sureLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerPanel.add(sureLabel);

        centerPanel.add(Box.createRigidArea(new Dimension(0, 32)));

        JButton yesBtn = new JButton();
        yesBtn.setContentAreaFilled(false);
        yesBtn.setBorderPainted(false);
        yesBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        ButtonPainter.paintButton(yesBtn, ImageID.RETRY_BUTTON_3);
        yesBtn.addActionListener(e -> onResetStats());
        centerPanel.add(yesBtn);

        JLabel yesLabel = new JLabel("Yes", SwingConstants.CENTER);
        yesLabel.setFont(UIStyle.BODY_TEXT);
        yesLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        centerPanel.add(yesLabel);

        centerPanel.add(Box.createVerticalGlue());

        confirmationLabel.setFont(UIStyle.BODY_TEXT);
        confirmationLabel.setForeground(UIStyle.BLACK_COLOUR);
        confirmationLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        confirmationLabel.setOpaque(false);
        confirmationLabel.setBackground(new Color(217, 217, 217)); // Gray bar area for "CONFIRMATION LOCATION"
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

    public void refresh() {
        String username = frame.getInspectedPlayerUsername();
        if (username != null) {
            titleLabel.setText("Reset Statistics for " + username);
        } else {
            titleLabel.setText("Reset Statistics");
        }
        setConfirmationMessage("");
    }

    private void setConfirmationMessage(String msg) {
        if (msg == null || msg.trim().isEmpty()) {
            confirmationLabel.setText(" ");
            confirmationLabel.setOpaque(false);
        } else {
            confirmationLabel.setText(msg);
            confirmationLabel.setOpaque(true);
        }
        repaint();
    }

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
        try {
            frame.getAccountStore().save(frame.getAccountData());
            setConfirmationMessage("Statistics have been successfully reset.");
        } catch (java.io.IOException ex) {
            ex.printStackTrace();
            setConfirmationMessage("Error saving data.");
        }
    }
}
