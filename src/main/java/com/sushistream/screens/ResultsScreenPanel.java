package com.sushistream.screens;

import com.sushistream.AppFrame;
import com.sushistream.UIStyle;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class ResultsScreenPanel extends JPanel {

    private final AppFrame frame;

    public ResultsScreenPanel(AppFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(24, 24));
        setBackground(new Color(245, 245, 245));
        setBorder(BorderFactory.createEmptyBorder(64, 64, 64, 64));

        // Center Wrapper
        JPanel centerWrapper = new JPanel();
        centerWrapper.setOpaque(false);
        centerWrapper.setLayout(new BoxLayout(centerWrapper, BoxLayout.Y_AXIS));
        centerWrapper.add(Box.createVerticalGlue());
        
        // 1. Title
        JLabel title = new JLabel("[results message]", SwingConstants.CENTER);
        title.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 64));
        title.setForeground(UIStyle.BLACK_COLOUR);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerWrapper.add(title);
        
        centerWrapper.add(Box.createRigidArea(new Dimension(0, 48)));

        // 2. Stats Lines
        centerWrapper.add(createStatLine("Score: [score]"));
        centerWrapper.add(Box.createRigidArea(new Dimension(0, 16)));
        centerWrapper.add(createStatLine("High Score: [high score]"));
        centerWrapper.add(Box.createRigidArea(new Dimension(0, 16)));
        centerWrapper.add(createStatLine("[other typing stats]"));

        centerWrapper.add(Box.createRigidArea(new Dimension(0, 64)));

        // 3. Buttons Row
        JPanel buttonsRow = new JPanel(new GridLayout(1, 3, 48, 0));
        buttonsRow.setOpaque(false);
        buttonsRow.setMaximumSize(new Dimension(500, 180));

        buttonsRow.add(createRectangleItem("<html><div style='text-align: center;'>Next<br>Level</div></html>", e -> {
            // "next level should leave to nothing for now"
        }));
                
        buttonsRow.add(createRectangleItem("Retry", e -> {
            frame.showScreen("gameplay");
        }));
                
        buttonsRow.add(createRectangleItem("Back", e -> {
            frame.showScreen("chooseLevel");
        }));

        centerWrapper.add(buttonsRow);
        centerWrapper.add(Box.createVerticalGlue());
        
        add(centerWrapper, BorderLayout.CENTER);
    }

    private JLabel createStatLine(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(UIStyle.HEADING_TWO); 
        label.setForeground(UIStyle.BLACK_COLOUR);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        return label;
    }

    private JPanel createRectangleItem(String labelText, java.awt.event.ActionListener action) {
        JPanel item = new JPanel();
        item.setOpaque(false);
        item.setLayout(new BoxLayout(item, BoxLayout.Y_AXIS));

        JButton button = new JButton();
        button.setBackground(new Color(217, 217, 217)); // Wireframe Light Gray
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(100, 100)); // Medium square
        button.setMaximumSize(new Dimension(100, 100));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.addActionListener(action);

        JLabel label = new JLabel(labelText, SwingConstants.CENTER);
        label.setFont(UIStyle.HEADING_TWO); 
        label.setForeground(UIStyle.BLACK_COLOUR);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);

        item.add(button);
        item.add(Box.createRigidArea(new Dimension(0, 12)));
        item.add(label);
        return item;
    }
}
