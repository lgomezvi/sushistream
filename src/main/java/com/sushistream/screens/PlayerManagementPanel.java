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

/**
 * Adminstrative view that lists all players accounts and allows for creation of
 * new accounts.
 * 
 * @author Clara Chen
 */
public class PlayerManagementPanel extends JPanel {

    private final AppFrame frame;
    private final JPanel gridPanel;

    /**
     * Constructs the Player Management screen.
     * <p>
     * Renders a scrollable grid of player account tiles. The first tile is always a
     * "Create New Account" shortcut; the remaining tiles are populated dynamically
     * from
     * the live account data. The grid refreshes every time the panel becomes
     * visible.
     * ESC and the Back button return to the Admin Controls screen.
     *
     * @param frame The main application frame used for navigation and account data
     *              access.
     */
    public PlayerManagementPanel(AppFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(16, 16));
        setBackground(UIStyle.WHITE_COLOUR);
        setBorder(BorderFactory.createEmptyBorder(40, 48, 40, 48));

        // Title
        JLabel title = new JLabel("Player Management", SwingConstants.CENTER);
        title.setFont(UIStyle.getTitle());
        title.setForeground(UIStyle.BLACK_COLOUR);
        add(title, BorderLayout.NORTH);

        // Center scroll area
        gridPanel = new JPanel();
        gridPanel.setLayout(new GridLayout(0, 4, 32, 48));
        gridPanel.setOpaque(false);

        // Populate grid with current account data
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
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        add(scrollPane, BorderLayout.CENTER);

        // Bottom - Back button (Bottom Left)
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        bottomPanel.setOpaque(false);

        JButton backBtn = new JButton();
        ButtonPainter.paintButton(backBtn, ImageID.BACK_BUTTON_3);
        backBtn.addActionListener(e -> frame.showScreen("adminControls"));

        // ESC key also returns to Admin Controls
        getInputMap(javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(javax.swing.KeyStroke.getKeyStroke("ESCAPE"), "goBack");
        getActionMap().put("goBack", new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                frame.showScreen("adminControls");
            }
        });

        bottomPanel.add(backBtn);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    /**
     * Rebuilds the player grid by clearing it and re-populating from live account
     * data.
     * <p>
     * The first cell is always the "Create New Account" tile. Remaining cells are
     * one
     * per player, sorted alphabetically by username. Players without an assigned
     * avatar
     * icon are assigned one randomly and the change is persisted immediately.
     */
    private void refreshGrid() {
        gridPanel.removeAll();

        // First tile: shortcut to create a new player account
        gridPanel.add(createPlayerBox("<html><center>Create New<br>Account</center></html>", null, e -> {
            frame.showScreen("createNewAccount");
        }));

        // Fetch players sorted alphabetically so the grid order is deterministic
        List<String> usernames = new ArrayList<>(frame.getAccountData().getPlayers().keySet());
        Collections.sort(usernames);

        ImageID[] icons = { ImageID.EASY_BUTTON_3, ImageID.MEDIUM_BUTTON_3, ImageID.HARD_BUTTON_3 };
        boolean anyChanged = false;

        for (String username : usernames) {
            com.sushistream.accounts.Player player = frame.getAccountData().getPlayers().get(username);

            // Assign a random avatar icon if the player doesn't have one yet
            if (player.getAvatarIcon() == null) {
                int randomIndex = (int) (Math.random() * icons.length);
                player.setAvatarIcon(icons[randomIndex]);
                anyChanged = true;
            }

            ImageID icon = player.getAvatarIcon();
            gridPanel.add(createPlayerBox(username, icon, e -> {
                frame.setInspectedPlayerUsername(username);
                frame.showScreen("playerAdminControls");
            }));
        }

        // Persist any newly assigned avatar icons
        if (anyChanged) {
            try {
                frame.getAccountStore().save(frame.getAccountData());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        gridPanel.revalidate();
        gridPanel.repaint();
    }

    /**
     * Builds a single player tile for the grid.
     * <p>
     * If {@code icon} is {@code null} a gray box with a "+" is rendered (used for
     * the
     * "Create New Account" tile). Otherwise a {@link ButtonPainter}-styled image
     * button
     * is shown. Both variants fire {@code action} on click.
     *
     * @param labelText The text shown below the tile image.
     * @param icon      The {@link ImageID} for the player's avatar, or {@code null}
     *                  for the add tile.
     * @param action    The action to perform when the tile is clicked.
     * @return A {@link JPanel} representing one player tile.
     */
    private JPanel createPlayerBox(String labelText, ImageID icon, java.awt.event.ActionListener action) {
        JPanel item = new JPanel();
        item.setOpaque(false);
        item.setLayout(new BoxLayout(item, BoxLayout.Y_AXIS));

        javax.swing.JComponent topPiece;
        if (icon == null) {
            // "Create New Account" tile: gray box with a large plus sign
            JPanel box = new JPanel(new BorderLayout());
            box.setBackground(new Color(217, 217, 217));
            box.setPreferredSize(new Dimension(140, 140));
            box.setMaximumSize(new Dimension(140, 140));

            JLabel plusLabel = new JLabel("+", SwingConstants.CENTER);
            plusLabel.setFont(new Font("SansSerif", Font.PLAIN, 64));
            plusLabel.setForeground(Color.BLACK);
            box.add(plusLabel, BorderLayout.CENTER);

            // Attach click and hover cursor to the panel itself (no button wrapper)
            box.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    action.actionPerformed(null);
                }

                @Override
                public void mouseEntered(MouseEvent e) {
                    box.setCursor(new Cursor(Cursor.HAND_CURSOR));
                }
            });
            topPiece = box;
        } else {
            // Existing player tile: use a styled image button
            JButton button = new JButton();
            button.setContentAreaFilled(false);
            button.setBorderPainted(false);
            ButtonPainter.paintButton(button, icon);
            button.addActionListener(action);
            button.setCursor(new Cursor(Cursor.HAND_CURSOR));
            topPiece = button;
        }

        topPiece.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Username / label displayed below the tile image
        JLabel label = new JLabel(labelText, SwingConstants.CENTER);
        label.setFont(UIStyle.getBodyText());
        label.setForeground(UIStyle.BLACK_COLOUR);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);

        item.add(topPiece);
        item.add(Box.createRigidArea(new Dimension(0, 16)));
        item.add(label);

        return item;
    }
}
