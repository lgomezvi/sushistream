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

    public ItemShopPanel(AppFrame frame) {
        this.frame = frame;

        // Define prices (at least 1000 points)
        itemPrices.put(ImageID.TOP_HAT_2, 1000);
        itemPrices.put(ImageID.BOW_YELLOW_2, 1200);
        itemPrices.put(ImageID.CROWN_2, 2500);
        itemPrices.put(ImageID.MONOCLE_2, 1500);

        setLayout(new BorderLayout(32, 32));
        setBackground(UIStyle.WHITE_COLOUR);
        setBorder(BorderFactory.createEmptyBorder(48, 48, 48, 48));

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
        itemsGrid = new JPanel(new GridLayout(2, 2, 32, 32));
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
        for (ImageID id : new ImageID[] { ImageID.TOP_HAT_2, ImageID.BOW_YELLOW_2, ImageID.CROWN_2,
                ImageID.MONOCLE_2 }) {
            itemsGrid.add(createItemCard(player, id));
        }

        revalidate();
        repaint();
    }

    private JPanel createItemCard(Player player, ImageID id) {
        JPanel card = new JPanel(new BorderLayout(10, 10));
        card.setBackground(new Color(248, 248, 248));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 210, 210), 1),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)));

        // Accessory Name (NORTH)
        String name = id.name().replace("_2", "").replace("_", " ");
        JLabel nameLabel = new JLabel(name, SwingConstants.CENTER);
        nameLabel.setFont(UIStyle.HEADING_TWO);
        card.add(nameLabel, BorderLayout.NORTH);

        // Accessory Icon (CENTER)
        // Load image directly from resources — spritesheets are 1720x320 with small pixel art near centre-left
        java.awt.image.BufferedImage iconImg = null;
        try {
            java.net.URL imgUrl = getClass().getResource("/images/" + id.name() + ".png");
            java.awt.image.BufferedImage sheet = javax.imageio.ImageIO.read(imgUrl);
            // Each sheet has 2 frames side-by-side. First frame occupies left half.
            // The actual accessory art sits inside the frame — crop tightly around visible pixels.
            int frameW = sheet.getWidth() / 2;
            int frameH = sheet.getHeight();
            // Crop the first frame from the sheet
            java.awt.image.BufferedImage firstFrame = sheet.getSubimage(0, 0, frameW, frameH);
            // Find bounding box of non-transparent pixels
            int minX = frameW, minY = frameH, maxX = 0, maxY = 0;
            for (int y = 0; y < frameH; y++) {
                for (int x = 0; x < frameW; x++) {
                    int alpha = (firstFrame.getRGB(x, y) >> 24) & 0xFF;
                    if (alpha > 0) {
                        if (x < minX) minX = x;
                        if (y < minY) minY = y;
                        if (x > maxX) maxX = x;
                        if (y > maxY) maxY = y;
                    }
                }
            }
            if (maxX >= minX && maxY >= minY) {
                // Add small padding around the content
                int pad = 4;
                minX = Math.max(0, minX - pad);
                minY = Math.max(0, minY - pad);
                maxX = Math.min(frameW - 1, maxX + pad);
                maxY = Math.min(frameH - 1, maxY + pad);
                java.awt.image.BufferedImage cropped = firstFrame.getSubimage(minX, minY, maxX - minX + 1, maxY - minY + 1);
                // Scale proportionally to fit within 48x48
                int targetSize = 48;
                int cropW = cropped.getWidth();
                int cropH = cropped.getHeight();
                double scale = Math.min((double) targetSize / cropW, (double) targetSize / cropH);
                int drawW = (int) (cropW * scale);
                int drawH = (int) (cropH * scale);
                int offsetX = (targetSize - drawW) / 2;
                int offsetY = (targetSize - drawH) / 2;
                iconImg = new java.awt.image.BufferedImage(targetSize, targetSize, java.awt.image.BufferedImage.TYPE_INT_ARGB);
                java.awt.Graphics2D g2d = iconImg.createGraphics();
                g2d.setRenderingHint(java.awt.RenderingHints.KEY_INTERPOLATION, java.awt.RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
                g2d.drawImage(cropped, offsetX, offsetY, drawW, drawH, null);
                g2d.dispose();
            }
        } catch (Exception ex) {
            System.out.println("Failed to load icon for " + id.name() + ": " + ex.getMessage());
        }
        JLabel iconLabel = new JLabel(iconImg != null ? new ImageIcon(iconImg) : null, SwingConstants.CENTER);
        iconLabel.setPreferredSize(new Dimension(60, 60));
        card.add(iconLabel, BorderLayout.CENTER);

        // Bottom section for Price and Button (SOUTH)
        JPanel bottomSection = new JPanel(new GridLayout(2, 1, 5, 5));
        bottomSection.setOpaque(false);

        int price = itemPrices.getOrDefault(id, 1000);
        boolean owned = player.getOwnedAccessories().contains(id);
        boolean equipped = player.getEquippedAccessory() == id;

        // Price or Status label
        JLabel statusLabel = new JLabel(owned ? (equipped ? "Equipped" : "Owned") : price + " Points",
                SwingConstants.CENTER);
        statusLabel.setFont(UIStyle.BODY_TEXT);
        bottomSection.add(statusLabel);

        // Action Button
        JButton actionButton = new JButton();
        actionButton.setFont(UIStyle.BODY_TEXT);
        actionButton.setFocusPainted(false);

        if (!owned) {
            actionButton.setText("Buy Item");
            actionButton.setEnabled(player.getPoints() >= price);
            actionButton.addActionListener(e -> {
                if (player.purchaseAccessory(id, price)) {
                    refresh();
                }
            });
        } else {
            actionButton.setText(equipped ? "Unequip" : "Equip");
            actionButton.addActionListener(e -> {
                player.toggleEquip(id);
                refresh();
            });
        }
        bottomSection.add(actionButton);

        card.add(bottomSection, BorderLayout.SOUTH);
        return card;
    }
}
