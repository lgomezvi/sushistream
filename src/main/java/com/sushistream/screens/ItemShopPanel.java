package com.sushistream.screens;

import com.sushistream.AppFrame;
import com.sushistream.CosmeticItem;
import com.sushistream.Inventory;
import com.sushistream.UIStyle;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ItemShopPanel extends JPanel {

    private static final int ITEMS_PER_AISLE = 4;

    private final AppFrame frame;
    private final Inventory inventory;
    private final List<CosmeticItem> catalog;
    private final Map<String, Set<String>> incompatibleByName;

    private final List<JButton> itemIconButtons;
    private final List<JButton> actionButtons;

    private final JLabel coinsLabel;
    private final JLabel errorLabel;
    private final JLabel aisleLabel;

    private int coins;
    private int currentAisle;

    public ItemShopPanel(AppFrame frame){
        this.frame = frame;
        this.inventory = new Inventory();
        this.catalog = buildCatalog();
        this.incompatibleByName = buildIncompatibilityMap();

        this.itemIconButtons = new ArrayList<>();
        this.actionButtons = new ArrayList<>();

        this.coins = 500;
        this.currentAisle = 0;

        setBackground(UIStyle.WHITE_COLOUR);
        setLayout(new BorderLayout(30, 20));

        JLabel titleLabel = new JLabel("Item Shop", SwingConstants.CENTER);
        titleLabel.setFont(UIStyle.TITLE);
        titleLabel.setForeground(UIStyle.BLACK_COLOUR);
        add(titleLabel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(UIStyle.WHITE_COLOUR);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));

        JPanel itemRow = new JPanel(new GridLayout(1, ITEMS_PER_AISLE, 28, 0));
        itemRow.setBackground(UIStyle.WHITE_COLOUR);

        for (int index = 0; index < ITEMS_PER_AISLE; index++) {
            JPanel itemCard = new JPanel();
            itemCard.setBackground(UIStyle.WHITE_COLOUR);
            itemCard.setLayout(new BoxLayout(itemCard, BoxLayout.Y_AXIS));

            JButton iconButton = new JButton();
            iconButton.setPreferredSize(new Dimension(170, 160));
            iconButton.setMaximumSize(new Dimension(170, 160));
            iconButton.setMinimumSize(new Dimension(170, 160));
            iconButton.setBackground(UIStyle.BUTTON_COLOUR);
            iconButton.setForeground(UIStyle.BLACK_COLOUR);
            iconButton.setFont(UIStyle.BODY_TEXT);
            iconButton.setFocusPainted(false);
            iconButton.setEnabled(false);
            iconButton.setHorizontalTextPosition(SwingConstants.CENTER);
            iconButton.setVerticalTextPosition(SwingConstants.CENTER);
            iconButton.setAlignmentX(Component.CENTER_ALIGNMENT);

            JButton actionButton = new JButton("Buy");
            actionButton.setFont(UIStyle.HEADING_TWO);
            actionButton.setBackground(UIStyle.WHITE_COLOUR);
            actionButton.setForeground(UIStyle.BLACK_COLOUR);
            actionButton.setFocusPainted(false);
            actionButton.setBorderPainted(false);
            actionButton.setContentAreaFilled(false);
            actionButton.setAlignmentX(Component.CENTER_ALIGNMENT);

            final int slot = index;
            actionButton.addActionListener(event -> onItemAction(slot));

            itemIconButtons.add(iconButton);
            actionButtons.add(actionButton);

            itemCard.add(iconButton);
            itemCard.add(Box.createVerticalStrut(12));
            itemCard.add(actionButton);

            itemRow.add(itemCard);
        }

        JPanel infoPanel = new JPanel();
        infoPanel.setBackground(UIStyle.WHITE_COLOUR);
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));

        coinsLabel = new JLabel();
        coinsLabel.setFont(UIStyle.HEADING_ONE);
        coinsLabel.setForeground(UIStyle.BLACK_COLOUR);
        coinsLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        errorLabel = new JLabel(" ");
        errorLabel.setFont(UIStyle.HEADING_TWO);
        errorLabel.setForeground(UIStyle.ACCENT1_COLOUR);
        errorLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        aisleLabel = new JLabel();
        aisleLabel.setFont(UIStyle.HEADING_TWO);
        aisleLabel.setForeground(UIStyle.BLACK_COLOUR);
        aisleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        infoPanel.add(Box.createVerticalStrut(24));
        infoPanel.add(coinsLabel);
        infoPanel.add(Box.createVerticalStrut(14));
        infoPanel.add(errorLabel);
        infoPanel.add(Box.createVerticalStrut(14));
        infoPanel.add(aisleLabel);

        centerPanel.add(itemRow);
        centerPanel.add(infoPanel);

        add(centerPanel, BorderLayout.CENTER);
        add(buildNavigationPanel(), BorderLayout.SOUTH);

        configureEscapeShortcut();
        refreshAisle();
    }

    private JPanel buildNavigationPanel() {
        JPanel navigationPanel = new JPanel(new BorderLayout());
        navigationPanel.setBackground(UIStyle.WHITE_COLOUR);

        JButton leftArrowButton = createArrowButton("◀");
        leftArrowButton.addActionListener(event -> onLeftArrow());

        JButton rightArrowButton = createArrowButton("▶");
        rightArrowButton.addActionListener(event -> onRightArrow());

        navigationPanel.add(leftArrowButton, BorderLayout.WEST);
        navigationPanel.add(rightArrowButton, BorderLayout.EAST);
        navigationPanel.add(Box.createHorizontalStrut(40), BorderLayout.CENTER);

        return navigationPanel;
    }

    private JButton createArrowButton(String symbol) {
        JButton arrowButton = new JButton(symbol);
        arrowButton.setFont(new Font(UIStyle.HEADING_ONE.getName(), Font.BOLD, 66));
        arrowButton.setForeground(UIStyle.BUTTON_COLOUR);
        arrowButton.setBackground(UIStyle.WHITE_COLOUR);
        arrowButton.setBorderPainted(false);
        arrowButton.setFocusPainted(false);
        arrowButton.setContentAreaFilled(false);
        return arrowButton;
    }

    private void configureEscapeShortcut() {
        InputMap inputMap = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = getActionMap();

        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "goToPlayerScreen");
        actionMap.put("goToPlayerScreen", new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent event) {
                frame.showScreen("playerScreen");
            }
        });
    }

    private void onLeftArrow() {
        if (currentAisle == 0) {
            frame.showScreen("playerScreen");
            return;
        }

        currentAisle--;
        errorLabel.setText(" ");
        refreshAisle();
    }

    private void onRightArrow() {
        int aisleCount = getAisleCount();
        if (currentAisle < aisleCount - 1) {
            currentAisle++;
            errorLabel.setText(" ");
            refreshAisle();
        }
    }

    private void onItemAction(int slot) {
        CosmeticItem selectedItem = getAisleItem(slot);
        if (selectedItem == null) {
            return;
        }

        if (!inventory.isOwned(selectedItem)) {
            attemptPurchase(selectedItem);
            refreshAisle();
            return;
        }

        if (inventory.isEquipped(selectedItem)) {
            inventory.unequipItem();
            errorLabel.setText("Unequipped " + selectedItem.getItemName() + ".");
            refreshAisle();
            return;
        }

        equipWithCompatibility(selectedItem);
        refreshAisle();
    }

    private void attemptPurchase(CosmeticItem item) {
        if (coins < item.getPrice()) {
            errorLabel.setText("Not enough coins for " + item.getItemName() + ".");
            return;
        }

        coins -= item.getPrice();
        inventory.addItem(item);
        errorLabel.setText("Purchased " + item.getItemName() + ".");
    }

    private void equipWithCompatibility(CosmeticItem selectedItem) {
        CosmeticItem currentlyEquipped = inventory.getEquippedItem();

        if (currentlyEquipped != null && isIncompatible(currentlyEquipped, selectedItem)) {
            inventory.unequipItem();
        }

        inventory.equipItem(selectedItem);
        errorLabel.setText("Equipped " + selectedItem.getItemName() + ".");
    }

    private boolean isIncompatible(CosmeticItem firstItem, CosmeticItem secondItem) {
        if (firstItem == null || secondItem == null) {
            return false;
        }

        return incompatibleByName
                .getOrDefault(firstItem.getItemName(), new HashSet<>())
                .contains(secondItem.getItemName());
    }

    private CosmeticItem getAisleItem(int slot) {
        int index = currentAisle * ITEMS_PER_AISLE + slot;
        if (index < 0 || index >= catalog.size()) {
            return null;
        }

        return catalog.get(index);
    }

    private int getAisleCount() {
        return (catalog.size() + ITEMS_PER_AISLE - 1) / ITEMS_PER_AISLE;
    }

    private void refreshAisle() {
        for (int slot = 0; slot < ITEMS_PER_AISLE; slot++) {
            CosmeticItem item = getAisleItem(slot);
            JButton iconButton = itemIconButtons.get(slot);
            JButton actionButton = actionButtons.get(slot);

            if (item == null) {
                iconButton.setText("");
                iconButton.setIcon(null);
                iconButton.setEnabled(false);
                actionButton.setText("");
                actionButton.setEnabled(false);
                continue;
            }

            iconButton.setEnabled(true);
            applyItemVisual(iconButton, item);

            actionButton.setEnabled(true);
            if (!inventory.isOwned(item)) {
                actionButton.setText("Buy");
            } else if (inventory.isEquipped(item)) {
                actionButton.setText("Unequip");
            } else {
                actionButton.setText("Equip");
            }
        }

        coinsLabel.setText("Coins: " + coins);
        aisleLabel.setText("Aisle " + (currentAisle + 1));
    }

    private void applyItemVisual(JButton iconButton, CosmeticItem item) {
        ImageIcon spriteIcon = new ImageIcon(item.getSpritePath());
        if (spriteIcon.getIconWidth() > 0 && spriteIcon.getIconHeight() > 0) {
            Image scaledImage = spriteIcon.getImage().getScaledInstance(130, 130, Image.SCALE_SMOOTH);
            iconButton.setIcon(new ImageIcon(scaledImage));
            iconButton.setText("");
            return;
        }

        iconButton.setIcon(null);
        iconButton.setText("<html><div style='text-align:center;'>" + item.getItemName() + "</div></html>");
    }

    private List<CosmeticItem> buildCatalog() {
        return Arrays.asList(
                new CosmeticItem("Chef Hat", 100, "assets/shop/chef_hat.png"),
                new CosmeticItem("Ninja Avatar", 200, "assets/shop/ninja_avatar.png"),
                new CosmeticItem("Ocean Theme", 140, "assets/shop/ocean_theme.png"),
                new CosmeticItem("Retro Theme", 160, "assets/shop/retro_theme.png"),
                new CosmeticItem("Samurai Avatar", 210, "assets/shop/samurai_avatar.png"),
                new CosmeticItem("Dark Theme", 170, "assets/shop/dark_theme.png"),
                new CosmeticItem("Golden Chopsticks", 130, "assets/shop/golden_chopsticks.png"),
                new CosmeticItem("Sakura Theme", 190, "assets/shop/sakura_theme.png")
        );
    }

    private Map<String, Set<String>> buildIncompatibilityMap() {
        Map<String, Set<String>> map = new HashMap<>();

        addIncompatibilityPair(map, "Ninja Avatar", "Samurai Avatar");
        addIncompatibilityPair(map, "Ocean Theme", "Dark Theme");
        addIncompatibilityPair(map, "Retro Theme", "Sakura Theme");

        return map;
    }

    private void addIncompatibilityPair(Map<String, Set<String>> map, String first, String second) {
        map.computeIfAbsent(first, key -> new HashSet<>()).add(second);
        map.computeIfAbsent(second, key -> new HashSet<>()).add(first);
    }
}
