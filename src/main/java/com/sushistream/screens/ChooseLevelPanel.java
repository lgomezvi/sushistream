package com.sushistream.screens;

import com.sushistream.AppFrame;
import com.sushistream.ButtonPainter;
import com.sushistream.ImageID;
import com.sushistream.UIStyle;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class ChooseLevelPanel extends JPanel {

    public ChooseLevelPanel(AppFrame frame) {
        setLayout(new BorderLayout(16, 16));
        setBackground(UIStyle.WHITE_COLOUR);
        setBorder(BorderFactory.createEmptyBorder(40, 48, 40, 48));

        // Title
        JLabel title = new JLabel("Levels", SwingConstants.CENTER);
        title.setFont(UIStyle.TITLE);
        title.setForeground(UIStyle.BLACK_COLOUR);
        add(title, BorderLayout.NORTH);

        // Center content - Placeholders for 3 levels
        JPanel centerWrapper = new JPanel();
        centerWrapper.setLayout(new BoxLayout(centerWrapper, BoxLayout.Y_AXIS));
        centerWrapper.setOpaque(false);
        centerWrapper.add(javax.swing.Box.createVerticalGlue());
        
        JPanel levelsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 0));
        levelsPanel.setOpaque(false);

        for (int i = 1; i <= 3; i++) {
            JPanel levelHolder = new JPanel(new BorderLayout(0, 20));
            levelHolder.setOpaque(false);
            
            // Gray square placeholder
            JPanel square = new JPanel();
            square.setPreferredSize(new Dimension(150, 150));
            square.setBackground(UIStyle.BUTTON_COLOUR); // Light gray placeholder
            
            // Number label
            JLabel numberLabel = new JLabel(String.valueOf(i), SwingConstants.CENTER);
            numberLabel.setFont(UIStyle.HEADING_ONE);
            numberLabel.setForeground(UIStyle.BLACK_COLOUR);
            
            levelHolder.add(square, BorderLayout.CENTER);
            levelHolder.add(numberLabel, BorderLayout.SOUTH);
            
            levelsPanel.add(levelHolder);
        }
        
        centerWrapper.add(levelsPanel);
        centerWrapper.add(javax.swing.Box.createVerticalGlue());
        add(centerWrapper, BorderLayout.CENTER);

        // Bottom - Back button
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        bottomPanel.setOpaque(false);

        JButton backBtn = new JButton();
        ButtonPainter.paintButton(backBtn, ImageID.BACK_BUTTON_3);
        backBtn.addActionListener(e -> frame.showScreen("playerScreen"));

        bottomPanel.add(backBtn);
        add(bottomPanel, BorderLayout.SOUTH);
    }
}
