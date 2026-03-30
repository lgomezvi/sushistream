package com.sushistream.screens;

import com.sushistream.AppFrame;
import com.sushistream.AssetLibrary;
import com.sushistream.ButtonPainter;
import com.sushistream.ImageID;
import com.sushistream.UIStyle;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Graphics;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

public class ViewHighScoresPanel extends JPanel {

    public ViewHighScoresPanel(AppFrame frame) {
        setLayout(new BorderLayout(16, 16));
        setBackground(UIStyle.WHITE_COLOUR);
        setBorder(BorderFactory.createEmptyBorder(40, 48, 40, 48));

        // Title
        JLabel title = new JLabel("High Scores!", SwingConstants.CENTER);
        title.setFont(UIStyle.TITLE); // matches MainMenuPanel's title for consistent sizing
        title.setForeground(UIStyle.BLACK_COLOUR);
        add(title, BorderLayout.NORTH);

        // Center scroll area containing the dummy scores
        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setOpaque(false);

        for (int i = 1; i <= 25; i++) {
            JLabel scoreLabel = new JLabel(i + ". [ username ] [ high score ]");
            scoreLabel.setFont(UIStyle.BODY_TEXT);
            scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            scoreLabel.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
            listPanel.add(scoreLabel);
        }

        JScrollPane scrollPane = new JScrollPane(listPanel);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(BorderFactory.createEmptyBorder()); // remove default border
        
        // Add scrollPane to center
        add(scrollPane, BorderLayout.CENTER);

        // Bottom - Back button
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        bottomPanel.setOpaque(false);

        JButton backBtn = new JButton();
        ButtonPainter.paintButton(backBtn, ImageID.BACK_BUTTON_3);
        backBtn.addActionListener(e -> frame.showScreen("mainMenu"));

        bottomPanel.add(backBtn);
        add(bottomPanel, BorderLayout.SOUTH);
    }

}
