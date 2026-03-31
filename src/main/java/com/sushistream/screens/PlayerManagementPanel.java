package com.sushistream.screens;

import com.sushistream.AppFrame;
import com.sushistream.ButtonPainter;
import com.sushistream.ImageID;
import com.sushistream.UIStyle;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

public class PlayerManagementPanel extends JPanel {

    private final AppFrame frame;
    private final JPanel gridPanel;

    public PlayerManagementPanel(AppFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(16, 16));
        setBackground(UIStyle.WHITE_COLOUR);
        setBorder(BorderFactory.createEmptyBorder(40, 48, 40, 48));

        // Title
        JLabel title = new JLabel("Player Management", SwingConstants.CENTER);
        title.setFont(UIStyle.TITLE);
        title.setForeground(UIStyle.BLACK_COLOUR);
        add(title, BorderLayout.NORTH);

        // Center scroll area
        gridPanel = new JPanel();
        gridPanel.setLayout(new GridLayout(0, 4, 32, 48)); // 4 columns, horizontal and vertical gaps
        gridPanel.setOpaque(false);

        // Populate grid initially
        refreshGrid();

        // Ensure we refresh when the user navigates to this screen
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                refreshGrid();
            }
        });

        // Wrap the gridPanel in a FlowLayout so it doesn't stretch vertically
        JPanel containerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        containerPanel.setOpaque(false);
        containerPanel.add(gridPanel);

        JScrollPane scrollPane = new JScrollPane(containerPanel);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(16); // smoother scrolling
        
        add(scrollPane, BorderLayout.CENTER);

        // Bottom - Back button (Bottom Left)
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        bottomPanel.setOpaque(false);

        JButton backBtn = new JButton();
        ButtonPainter.paintButton(backBtn, ImageID.BACK_BUTTON_3);
        backBtn.addActionListener(e -> frame.showScreen("adminControls")); // Go back to Admin Controls

        bottomPanel.add(backBtn);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void refreshGrid() {
        gridPanel.removeAll();

        // 1. Create New Account Feature
        JPanel createAccountItem = createPlayerBox("+", "<html><center>Create New<br>Account</center></html>", true);
        createAccountItem.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                frame.showScreen("createNewAccount");
            }
            @Override
            public void mouseEntered(MouseEvent e) {
                createAccountItem.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }
        });
        gridPanel.add(createAccountItem);

        // 2. Dynamically pull actual players from accounts
        List<String> usernames = new ArrayList<>(frame.getAccountData().getPlayers().keySet());
        Collections.sort(usernames); // Optional, sorts them alphabetically!

        for (String username : usernames) {
            JPanel playerItem = createPlayerBox("", username, false);
            playerItem.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    frame.setInspectedPlayerUsername(username);
                    frame.showScreen("playerAdminControls");
                }
                @Override
                public void mouseEntered(MouseEvent e) {
                    playerItem.setCursor(new Cursor(Cursor.HAND_CURSOR));
                }
            });
            gridPanel.add(playerItem);
        }

        gridPanel.revalidate();
        gridPanel.repaint();
    }

    private JPanel createPlayerBox(String boxText, String labelText, boolean isPlus) {
        JPanel item = new JPanel();
        item.setOpaque(false);
        item.setLayout(new BoxLayout(item, BoxLayout.Y_AXIS));

        // The gray box
        JPanel box = new JPanel(new BorderLayout());
        box.setBackground(new Color(217, 217, 217)); // Wireframe gray
        box.setPreferredSize(new Dimension(140, 140));
        box.setMaximumSize(new Dimension(140, 140));
        
        if (isPlus) {
            JLabel plusLabel = new JLabel(boxText, SwingConstants.CENTER);
            plusLabel.setFont(new Font("SansSerif", Font.PLAIN, 64));
            plusLabel.setForeground(Color.BLACK);
            box.add(plusLabel, BorderLayout.CENTER);
        }

        // Label below
        JLabel label = new JLabel(labelText, SwingConstants.CENTER);
        label.setFont(UIStyle.BODY_TEXT);
        label.setForeground(UIStyle.BLACK_COLOUR);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);

        box.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        item.add(box);
        item.add(Box.createRigidArea(new Dimension(0, 16)));
        item.add(label);
        
        return item;
    }
}
