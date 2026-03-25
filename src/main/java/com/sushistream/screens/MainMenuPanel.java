package com.sushistream.screens;

import com.sushistream.AppFrame;
import com.sushistream.UIStyle;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class MainMenuPanel extends JPanel {

    public MainMenuPanel(AppFrame frame) {
        setLayout(new BorderLayout(24, 24));
        setBackground(UIStyle.WHITE_COLOUR);
        setBorder(BorderFactory.createEmptyBorder(48, 48, 48, 48));

        JLabel title = new JLabel("SushiStream", SwingConstants.CENTER);
        title.setFont(UIStyle.TITLE);
        title.setForeground(UIStyle.BLACK_COLOUR);
        add(title, BorderLayout.NORTH);

        JPanel row = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 0));
        row.setOpaque(false);
        JButton playerBtn = new JButton("Player login");
        JButton adminBtn = new JButton("Admin login");
        playerBtn.setFont(UIStyle.BODY_TEXT);
        adminBtn.setFont(UIStyle.BODY_TEXT);
        playerBtn.addActionListener(e -> frame.showScreen("login"));
        adminBtn.addActionListener(e -> frame.showScreen("adminLogin"));
        row.add(playerBtn);
        row.add(adminBtn);
        add(row, BorderLayout.CENTER);
    }
}
