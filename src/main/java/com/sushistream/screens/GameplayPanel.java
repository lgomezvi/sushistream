package com.sushistream.screens;

import com.sushistream.AppFrame;
import com.sushistream.AssetLibrary;
import com.sushistream.ButtonPainter;
import com.sushistream.ImageID;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;

public class GameplayPanel extends JPanel {

    private final AppFrame frame;

    public GameplayPanel(AppFrame frame) {
        this.frame = frame;
        
        // Use BorderLayout so we can reliably anchor the button to the bottom left identical to other screens.
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(40, 48, 40, 48));
        
        // Add back button for testing
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        bottomPanel.setOpaque(false);
        
        JButton backBtn = new JButton();
        ButtonPainter.paintButton(backBtn, ImageID.BACK_BUTTON_3);
        backBtn.addActionListener(e -> frame.showScreen("chooseLevel"));
        
        bottomPanel.add(backBtn);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        ImageID bgId;
        int level = frame.getCurrentLevel();
        
        // Select background based on current level
        if (level == 1) {
            bgId = ImageID.BACKGROUND_EASY_1;
        } else if (level == 2) {
            bgId = ImageID.BACKGROUND_MEDIUM_1;
        } else {
            bgId = ImageID.BACKGROUND_HARD_1;
        }

        BufferedImage bg = AssetLibrary.getImage(bgId);
        if (bg != null) {
            // Draw background scaled to the panel's size
            g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
        }
    }
}

