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

/**
 * Displays the in-game item shop where players can buy and equip cosmetic accessories.
 *
 * <p>This panel shows the player's current coin total, a fixed grid of available accessory
 * items, and a Back button to return to the player screen. Each item card reflects one of three
 * states: purchasable (with price), owned, or equipped.
 * 
 * @author Kathy Dong
 */
public class ItemShopPanel extends JPanel {
    /** Main application frame used for navigation and account/player lookups. */
    private final AppFrame frame;

    /** Label displaying the currently selected player's coin total. */
    private final JLabel coinsLabel;

    /** Container holding all accessory item cards. */
    private final JPanel itemsGrid;

    /** Mapping from item icon identifier to its purchase price in coins. */
    private final Map<ImageID, Integer> itemPrices = new HashMap<>();

    /** Mapping from icon button artwork to the actual accessory image identifier. */
    private final Map<ImageID, ImageID> iconToAccessory = new HashMap<>();

    /**
     * Constructs the item shop panel and initializes static UI structure.
     *
     * <p>The constructor sets up item-to-accessory mappings, price definitions, the panel layout,
     * and Back navigation bindings. Dynamic player-specific values are populated in
     * {@link #refresh()}.
     *
     * @param frame application frame used for screen switching and account data access; expected
     *              to be non-null
     */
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
        JPanel header = new JPanel(new BorderLayout(0, 8));
        header.setOpaque(false);
        JLabel title = new JLabel("Item Shop", SwingConstants.LEFT);
        title.setFont(UIStyle.getTitle());
        title.setForeground(UIStyle.BLACK_COLOUR);
        header.add(title, BorderLayout.NORTH);

        coinsLabel = new JLabel("Coins: 0", SwingConstants.LEFT);
        coinsLabel.setFont(UIStyle.getHeadingOne());
        coinsLabel.setForeground(UIStyle.ACCENT2_COLOUR);
        header.add(coinsLabel, BorderLayout.CENTER);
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

        getInputMap(javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW).put(javax.swing.KeyStroke.getKeyStroke("ESCAPE"), "goBack");
        getActionMap().put("goBack", new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                frame.showScreen("playerScreen");
            }
        });
        footer.add(backButton);
        add(footer, BorderLayout.SOUTH);
    }

    /**
     * Reloads player-specific shop content.
     *
     * <p>This method resolves the currently logged-in player, updates the coin label, and rebuilds
     * the item grid so ownership/equipment/pricing state is current.
     */
    public void refresh() {
        String username = frame.getCurrentPlayerUsername();
        if (username == null)
            return;
        Player player = frame.getAccountData().getPlayers().get(username);
        if (player == null)
            return;

        coinsLabel.setText("Coins: " + player.getCoins());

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

    /**
     * Creates a single accessory card for display in the shop grid.
     *
     * <p>The card includes accessory name, icon-based action button, and a status label that
     * changes based on whether the item is equipped, owned, or still purchasable.
     *
     * @param player active player whose inventory and coins determine card state
     * @param iconId icon identifier used for rendering the accessory's shop button
     * @return a configured panel representing one accessory card
     */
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
        nameLabel.setFont(UIStyle.getHeadingTwo());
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
            statusText = price + " Coins";
            statusColor = (player.getCoins() >= price) ? UIStyle.ACCENT1_COLOUR : Color.GRAY;
            if (player.getCoins() < price) {
                actionButton.setEnabled(false);
            }
        }

        JLabel statusLabel = new JLabel(statusText, SwingConstants.CENTER);
        statusLabel.setFont(UIStyle.getBodyText());
        statusLabel.setForeground(statusColor);
        card.add(statusLabel, BorderLayout.SOUTH);

        return card;
    }
}

