package com.sushistream.screens;

import com.sushistream.AppFrame;
import com.sushistream.ButtonPainter;
import com.sushistream.ImageID;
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

public class AdminControlsPanel extends JPanel {

    public AdminControlsPanel(AppFrame frame) {
        setLayout(new BorderLayout(24, 24));
        setBackground(new Color(245, 245, 245));
        setBorder(BorderFactory.createEmptyBorder(48, 48, 48, 48));

        JLabel title = new JLabel("Admin Controls", SwingConstants.CENTER);
        title.setFont(UIStyle.TITLE);
        title.setForeground(UIStyle.BLACK_COLOUR);
        add(title, BorderLayout.NORTH);

        add(Box.createRigidArea(new Dimension(0, 140)), BorderLayout.CENTER);

        JPanel buttonsRow = new JPanel(new GridLayout(1, 3, 28, 0));
        buttonsRow.setOpaque(false);

        buttonsRow.add(createRectangleItem(
                "<html><div style='text-align: center;'>Player<br>Management</div></html>",
                e -> frame.showScreen("playerManagement")));
                
        buttonsRow.add(createMenuItem(
                "<html><div style='text-align: center;'>Reset Overall<br>High Score Table</div></html>",
                ImageID.STAR_BUTTON_3,
                e -> frame.showScreen("resetOverallHighScores")));
                
        buttonsRow.add(createMenuItem(
                "<html><div style='text-align: center;'>Logout</div></html>",
                ImageID.DOOR_BUTTON_3,
                e -> frame.showScreen("mainMenu")));

        add(buttonsRow, BorderLayout.SOUTH);
    }

    private JPanel createMenuItem(String labelText, ImageID iconKey, java.awt.event.ActionListener action) {
        JPanel item = new JPanel();
        item.setOpaque(false);
        item.setLayout(new BoxLayout(item, BoxLayout.Y_AXIS));

        JButton button = new JButton();
        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setBorder(BorderFactory.createEmptyBorder());
        ButtonPainter.paintButton(button, iconKey);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.addActionListener(action);

        JLabel label = new JLabel(labelText, SwingConstants.CENTER);
        label.setFont(UIStyle.BODY_TEXT);
        label.setForeground(UIStyle.BLACK_COLOUR);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setPreferredSize(new Dimension(140, 52));
        label.setMaximumSize(new Dimension(140, 52));

        item.add(button);
        item.add(Box.createRigidArea(new Dimension(0, 12)));
        item.add(label);
        return item;
    }

    private JPanel createRectangleItem(String labelText, java.awt.event.ActionListener action) {
        JPanel item = new JPanel();
        item.setOpaque(false);
        item.setLayout(new BoxLayout(item, BoxLayout.Y_AXIS));

        JButton button = new JButton();
        button.setBackground(Color.LIGHT_GRAY);
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(80, 80));
        button.setMaximumSize(new Dimension(80, 80));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.addActionListener(action);

        JLabel label = new JLabel(labelText, SwingConstants.CENTER);
        label.setFont(UIStyle.BODY_TEXT);
        label.setForeground(UIStyle.BLACK_COLOUR);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setPreferredSize(new Dimension(140, 52));
        label.setMaximumSize(new Dimension(140, 52));

        item.add(button);
        item.add(Box.createRigidArea(new Dimension(0, 12)));
        item.add(label);
        return item;
    }
}
