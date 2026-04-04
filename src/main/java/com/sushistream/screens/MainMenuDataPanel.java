package com.sushistream.screens;

import com.sushistream.AppFrame;
import com.sushistream.ButtonPainter;
import com.sushistream.ImageID;
import com.sushistream.UIStyle;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Informational screen that shows project team details and background information.
 * 
 * @author Laura Gomez
 */
public class MainMenuDataPanel extends JPanel {

    /**
     * Constructs the MainMenuDataPanel, displaying team information and a back button.
     * @param frame the main application frame used for screen navigation
     */
    public MainMenuDataPanel(AppFrame frame) {
        setLayout(new BorderLayout(24, 24));
        setBackground(new Color(245, 245, 245));
        setBorder(BorderFactory.createEmptyBorder(48, 48, 48, 48));

        // Top Title
        JLabel title = new JLabel("About Us", SwingConstants.CENTER);
        title.setFont(UIStyle.getTitle());
        title.setForeground(UIStyle.BLACK_COLOUR);
        add(title, BorderLayout.NORTH);

        // Center Content Block
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(UIStyle.WHITE_COLOUR);
        centerPanel.setPreferredSize(new Dimension(500, 300));
        
        JLabel content = new JLabel("<html><div style='text-align: center;'>" + "Western University <br>" +
    "CS2212 Winter 2026 - Group 63<br>" + "<br>" +
    "Clara Chen<br>" +
    "Sarina Cheng<br>" +
    "Kathy Dong<br>" +
    "Laura Gomez<br>" +
    "Anqi Wu<br>" +
"</div></html>", SwingConstants.CENTER);
        content.setFont(UIStyle.getHeadingTwo());
        content.setForeground(UIStyle.BLACK_COLOUR);
        centerPanel.add(content);
        
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setOpaque(false);
        wrapper.add(centerPanel);
        
        add(wrapper, BorderLayout.CENTER);

        // Bottom Left Back Button
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        bottomPanel.setOpaque(false);
        
        JButton backBtn = new JButton();
        ButtonPainter.paintButton(backBtn, ImageID.BACK_BUTTON_3);
        backBtn.addActionListener(e -> frame.showScreen("mainMenu"));

        getInputMap(javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW).put(javax.swing.KeyStroke.getKeyStroke("ESCAPE"), "goBack");
        getActionMap().put("goBack", new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                frame.showScreen("mainMenu");
            }
        });
        
        bottomPanel.add(backBtn);
        add(bottomPanel, BorderLayout.SOUTH);
    }
}
