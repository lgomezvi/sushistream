package com.sushistream.screens;

import com.sushistream.AppFrame;
import com.sushistream.ButtonPainter;
import com.sushistream.ImageID;
import com.sushistream.UIStyle;
import com.sushistream.accounts.Player;
import java.awt.*;

import java.util.HashMap;
import java.util.Map;
import javax.swing.*;

public class ItemShopPanel extends JPanel {

    private final AppFrame frame;
    private final JLabel pointsLabel;
    private final JPanel itemsGrid;
    private final Map<ImageID, Integer> itemPrices = new HashMap<>();
    private final Map<ImageID, ImageID> iconToAccessory = new HashMap<>();

    public ItemShopPanel(AppFrame frame) {
        this.frame = frame;

        // Define prices and mapping
        iconToAccessory.put(ImageID.ICON_TOP_HAT_3, ImageID.TOP_HAT_2);
        iconToAccessory.put(ImageID.ICON_BOW_YELLOW_3, ImageID.BOW_YELLOW_2);
        iconToAccessory.put(ImageID.ICON_CROWN_3, ImageID.CROWN_2);
        iconToAccessory.put(ImageID.ICON_MONOCLE_3, ImageID.MONOCLE_2);

        itemPrices.put(ImageID.ICON_TOP_HAT_3, 1000);
        itemPrices.put(ImageID.ICON_BOW_YELLOW_3, 1200);
        itemPrices.put(ImageID.ICON_CROWN_3, 2500);
        itemPrices.put(ImageID.ICON_MONOCLE_3, 1500);

        setLayout(new BorderLayout(16, 16));
        setBackground(UIStyle.WHITE_COLOUR);
        setBorder(BorderFactory.createEmptyBorder(16, 48, 16, 48));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel title = new JLabel("Item Shop", SwingConstants.LEFT);
        title.setFont(UIStyle.TITLE);
        title.setForeground(UIStyle.BLACK_COLOUR);
        header.add(title, BorderLayout.WEST);

        pointsLabel = new JLabel("Points: 0", SwingConstants.RIGHT);
        pointsLabel.setFont(UIStyle.HEADING_ONE);
        pointsLabel.setForeground(UIStyle.ACCENT2_COLOUR);
        header.add(pointsLabel, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // Items Grid
        itemsGrid = new JPanel(new GridLayout(2, 2, 16, 16));
        itemsGrid.setOpaque(false);
        add(itemsGrid, BorderLayout.CENTER);

        // Footer / Back Button
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.LEFT));
        footer.setOpaque(false);
        JButton backButton = new JButton();
        backButton.setOpaque(false);
        backButton.setContentAreaFilled(false);
        backButton.setBorder(BorderFactory.createEmptyBorder());
        ButtonPainter.paintButton(backButton, ImageID.BACK_BUTTON_3);
        backButton.addActionListener(e -> frame.showScreen("playerScreen"));
        footer.add(backButton);
        add(footer, BorderLayout.SOUTH);
    }

    public void refresh() {
        String username = frame.getCurrentPlayerUsername();
        if (username == null)
            return;
        Player player = frame.getAccountData().getPlayers().get(username);
        if (player == null)
            return;

        pointsLabel.setText("Points: " + player.getPoints());

        itemsGrid.removeAll();
        for (ImageID iconId : new ImageID[] { 
            ImageID.ICON_TOP_HAT_3, 
            ImageID.ICON_BOW_YELLOW_3, 
            ImageID.ICON_CROWN_3,
            ImageID.ICON_MONOCLE_3 
        }) {
            itemsGrid.add(createItemCard(player, iconId));
        }

        revalidate();
        repaint();
    }

    private JPanel createItemCard(Player player, ImageID iconId) {
        ImageID accessoryId = iconToAccessory.get(iconId);
        
        JPanel card = new JPanel(new BorderLayout(4, 4));
        card.setOpaque(false);

        // Accessory Name (NORTH)
        String name = iconId.name()
                .replace("ICON_", "")
                .replace("_3", "")
                .replace("_", " ");
        JLabel nameLabel = new JLabel(name, SwingConstants.CENTER);
        nameLabel.setFont(UIStyle.HEADING_TWO);
        card.add(nameLabel, BorderLayout.NORTH);

        // Action Button using visual icon (CENTER)
        JButton actionButton = new JButton();
        actionButton.setOpaque(false);
        actionButton.setContentAreaFilled(false);
        actionButton.setBorder(BorderFactory.createEmptyBorder());
        ButtonPainter.paintButton(actionButton, iconId);

        boolean owned = player.getOwnedAccessories().contains(accessoryId);
        boolean equipped = player.getEquippedAccessory() == accessoryId;
        int price = itemPrices.getOrDefault(iconId, 1000);

        actionButton.addActionListener(e -> {
            if (!owned) {
                if (player.purchaseAccessory(accessoryId, price)) {
                    refresh();
                }
            } else {
                player.toggleEquip(accessoryId);
                refresh();
            }
        });
        card.add(actionButton, BorderLayout.CENTER);

        // Status Label (SOUTH)
        String statusText;
        Color statusColor;
        if (equipped) {
            statusText = "Equipped";
            statusColor = UIStyle.ACCENT2_COLOUR;
        } else if (owned) {
            statusText = "Owned";
            statusColor = UIStyle.BLACK_COLOUR;
        } else {
            statusText = price + " Points";
            statusColor = (player.getPoints() >= price) ? UIStyle.ACCENT1_COLOUR : Color.GRAY;
            if (player.getPoints() < price) {
                actionButton.setEnabled(false);
            }
        }

        JLabel statusLabel = new JLabel(statusText, SwingConstants.CENTER);
        statusLabel.setFont(UIStyle.BODY_TEXT);
        statusLabel.setForeground(statusColor);
        card.add(statusLabel, BorderLayout.SOUTH);

        return card;
    }
}

