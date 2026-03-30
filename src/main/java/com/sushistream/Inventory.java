package com.sushistream;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Inventory {

    private final List<CosmeticItem> ownedItems;
    private CosmeticItem equippedItem;

    public Inventory() {
        this.ownedItems = new ArrayList<>();
    }

    public void addItem(CosmeticItem item) {
        CosmeticItem nonNullItem = Objects.requireNonNull(item, "item cannot be null");

        if (!ownedItems.contains(nonNullItem)) {
            ownedItems.add(nonNullItem);
        }
    }

    public void equipItem(CosmeticItem item) {
        CosmeticItem nonNullItem = Objects.requireNonNull(item, "item cannot be null");

        if (!ownedItems.contains(nonNullItem)) {
            throw new IllegalArgumentException("Cannot equip an item that is not in inventory");
        }

        equippedItem = nonNullItem;
    }

    public List<CosmeticItem> getOwnedItems() {
        return Collections.unmodifiableList(ownedItems);
    }

    public CosmeticItem getEquippedItem() {
        return equippedItem;
    }

    public void unequipItem() {
        equippedItem = null;
    }

    public boolean isOwned(CosmeticItem item) {
        CosmeticItem nonNullItem = Objects.requireNonNull(item, "item cannot be null");
        return ownedItems.contains(nonNullItem);
    }

    public boolean isEquipped(CosmeticItem item) {
        CosmeticItem nonNullItem = Objects.requireNonNull(item, "item cannot be null");
        return nonNullItem.equals(equippedItem);
    }
}
