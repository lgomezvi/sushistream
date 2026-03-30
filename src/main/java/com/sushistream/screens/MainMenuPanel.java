package com.sushistream.screens;

import com.sushistream.AppFrame;
import com.sushistream.UIStyle;
import javax.swing.*;
import java.awt.*;

public class MainMenuPanel extends JPanel {

    public MainMenuPanel(AppFrame frame){
        setLayout(new BorderLayout(10, 10));
        setBackground(UIStyle.BG_COLOR);
        
        // Title: "Sushi Stream!"
        JLabel titleLabel = new JLabel("Sushi Stream!");
        titleLabel.setFont(UIStyle.TITLE_FONT);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(titleLabel, BorderLayout.NORTH);
        
        // Image placeholder (gray box)
        JPanel imagePlaceholder = new JPanel();
        imagePlaceholder.setBackground(new Color(200, 200, 200));
        imagePlaceholder.setPreferredSize(new Dimension(800, 250));
        add(imagePlaceholder, BorderLayout.CENTER);
        
        // Button panel at bottom
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(UIStyle.BG_COLOR);
        
        String[] buttonLabels = {"Login", "High Scores", "How to Play", "Admin Controls", "Learn More", "Exit"};
        for (String label : buttonLabels) {
            JButton btn = new JButton(label);
            btn.setPreferredSize(new Dimension(120, 120));
            buttonPanel.add(btn);
        }
        
        add(buttonPanel, BorderLayout.SOUTH);
    }
}
