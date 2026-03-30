package com.sushistream;

import java.util.Objects;

public class CosmeticItem {

    private final String itemName;
    private final int price;
    private final String spritePath;

    public CosmeticItem(String itemName, int price, String spritePath) {
        this.itemName = Objects.requireNonNull(itemName, "itemName cannot be null");
        this.spritePath = Objects.requireNonNull(spritePath, "spritePath cannot be null");

        if (price < 0) {
            throw new IllegalArgumentException("price cannot be negative");
        }

        this.price = price;
    }

    public String getItemName() {
        return itemName;
    }

    public int getPrice() {
        return price;
    }

    public String getSpritePath() {
        return spritePath;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        CosmeticItem other = (CosmeticItem) obj;
        return itemName.equals(other.itemName);
    }

    @Override
    public int hashCode() {
        return itemName.hashCode();
    }
}
