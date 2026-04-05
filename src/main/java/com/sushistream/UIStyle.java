package com.sushistream;

import java.awt.*;

/**
 * Centralized UI constants for colors, fonts, and shared styling values.
 * Use the getter methods (e.g. {@link #getTitle()}) when you want fonts that
 * respect the player's chosen accessibility font scale.
 *
 * @author Sarina Cheng
 */
public class UIStyle {

    // -----------------------------------------------------------------------
    // Font scale (accessibility)
    // -----------------------------------------------------------------------

    /**
     * Available font size presets for the accessibility setting.
     */
    public enum FontScale {
        SMALL(0.75f),
        NORMAL(1.0f),
        LARGE(1.35f);

        private final float multiplier;
        FontScale(float multiplier) { this.multiplier = multiplier; }
        public float getMultiplier() { return multiplier; }
    }

    /** Currently active scale — defaults to NORMAL. */
    private static FontScale currentScale = FontScale.NORMAL;

    public static void setScale(FontScale scale) {
        if (scale != null) currentScale = scale;
    }

    public static FontScale getScale() {
        return currentScale;
    }

    // -----------------------------------------------------------------------
    // Base (unscaled) font sizes
    // -----------------------------------------------------------------------
    private static final int BASE_TITLE       = 48;
    private static final int BASE_HEADING_ONE = 28;
    private static final int BASE_HEADING_TWO = 20;
    private static final int BASE_BODY_TEXT   = 16;

    // -----------------------------------------------------------------------
    // Static final constants (kept for backward compatibility)
    // -----------------------------------------------------------------------
    public static final Font TITLE       = new Font("SansSerif", Font.BOLD,  BASE_TITLE);
    public static final Font HEADING_ONE = new Font("SansSerif", Font.BOLD,  BASE_HEADING_ONE);
    public static final Font HEADING_TWO = new Font("SansSerif", Font.PLAIN, BASE_HEADING_TWO);
    public static final Font BODY_TEXT   = new Font("SansSerif", Font.PLAIN, BASE_BODY_TEXT);

    // -----------------------------------------------------------------------
    // Scaled font getters — use these in panels so font respects player choice
    // -----------------------------------------------------------------------

    /** Returns the title font scaled to the current accessibility setting. */
    public static Font getTitle() {
        return TITLE.deriveFont((float) Math.round(BASE_TITLE * currentScale.getMultiplier()));
    }

    /** Returns heading-one font scaled to the current accessibility setting. */
    public static Font getHeadingOne() {
        return HEADING_ONE.deriveFont((float) Math.round(BASE_HEADING_ONE * currentScale.getMultiplier()));
    }

    /** Returns heading-two font scaled to the current accessibility setting. */
    public static Font getHeadingTwo() {
        return HEADING_TWO.deriveFont((float) Math.round(BASE_HEADING_TWO * currentScale.getMultiplier()));
    }

    /** Returns body-text font scaled to the current accessibility setting. */
    public static Font getBodyText() {
        return BODY_TEXT.deriveFont((float) Math.round(BASE_BODY_TEXT * currentScale.getMultiplier()));
    }

    // -----------------------------------------------------------------------
    // Colour palette
    // -----------------------------------------------------------------------
    public static final Color WHITE_COLOUR   = Color.WHITE;
    public static final Color BLACK_COLOUR   = Color.BLACK;
    public static final Color ACCENT1_COLOUR = new Color(144, 161,  23);  // green
    public static final Color ACCENT2_COLOUR = new Color(181, 129, 193);  // purple
    public static final Color BUTTON_COLOUR  = new Color(200, 200, 200);  // gray
}
