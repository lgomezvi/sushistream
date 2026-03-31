package com.sushistream.screens;

import com.sushistream.AppFrame;
import com.sushistream.ButtonPainter;
import com.sushistream.ImageID;
import com.sushistream.UIStyle;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class PlayerTypingStatisticsPanel extends JPanel {

    private final AppFrame frame;
    private final JLabel title;

    public PlayerTypingStatisticsPanel(AppFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(24, 24));
        setBackground(new Color(245, 245, 245));
        setBorder(BorderFactory.createEmptyBorder(48, 48, 48, 48));

        title = new JLabel("Typing Statistics", SwingConstants.CENTER);
        title.setFont(UIStyle.TITLE);
        title.setForeground(UIStyle.BLACK_COLOUR);
        add(title, BorderLayout.NORTH);

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                String player = frame.getInspectedPlayerUsername();
                if (player != null) {
                    title.setText("<html><div style='text-align: center;'>Typing Statistics<br>for " + player + "</div></html>");
                } else {
                    title.setText("Typing Statistics");
                }
            }
        });

        // Center Gray Box container
        JPanel centerContainer = new JPanel(new GridBagLayout());
        centerContainer.setOpaque(false);

        JPanel grayBox = new JPanel(new GridBagLayout());
        grayBox.setBackground(new Color(217, 217, 217)); // Wireframe Light Gray
        grayBox.setPreferredSize(new Dimension(600, 300));
        
        JLabel dummyText = new JLabel("[typing statistics space]");
        dummyText.setFont(UIStyle.HEADING_TWO); 
        dummyText.setForeground(Color.BLACK);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0;
        grayBox.add(dummyText, gbc);

        centerContainer.add(grayBox);
        add(centerContainer, BorderLayout.CENTER);

        // Bottom Bar
        JPanel bottomBar = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 0));
        bottomBar.setOpaque(false);
        JButton backBtn = new JButton();
        ButtonPainter.paintButton(backBtn, ImageID.BACK_BUTTON_3);
        backBtn.addActionListener(e -> frame.showScreen("playerManagement"));
        bottomBar.add(backBtn);
        
        add(bottomBar, BorderLayout.SOUTH);
    }
}
