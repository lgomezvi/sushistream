package com.sushistream.screens;

import com.sushistream.AppFrame;
import com.sushistream.ButtonPainter;
import com.sushistream.ImageID;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JPanel;

public class MainMenuDataPanel extends JPanel {

    public MainMenuDataPanel(AppFrame frame) {
        setLayout(new BorderLayout());
        setOpaque(false);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 24, 24));
        bottomPanel.setOpaque(false);
        
        JButton backBtn = new JButton();
        ButtonPainter.paintButton(backBtn, ImageID.BACK_BUTTON_3);
        backBtn.addActionListener(e -> frame.showScreen("mainMenu"));
        
        bottomPanel.add(backBtn);
        add(bottomPanel, BorderLayout.SOUTH);
    }
}
