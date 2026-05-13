/*
 * RomGram Theme - Dark rum-inspired theme with glass panels
 */

package com.romgram;

import android.graphics.Color;

public class RomGramTheme {

    // === RUM-INSPIRED COLOR PALETTE ===

    // Primary colors (warm amber/gold tones)
    public static final int PRIMARY = 0xFFD4A017;        // Rum gold
    public static final int PRIMARY_DARK = 0xFF8B4513;    // Saddle brown (dark rum)
    public static final int PRIMARY_LIGHT = 0xFFF4C430;   // Saffron (light rum)
    public static final int ACCENT = 0xFFCD7F32;          // Bronze/amber

    // Background colors (deep dark with warm undertone)
    public static final int BG_MAIN = 0xFF0D0D0F;         // Almost black
    public static final int BG_SURFACE = 0xFF1A1A1E;      // Dark surface
    public static final int BG_ELEVATED = 0xFF242428;      // Elevated surface
    public static final int BG_CARD = 0xFF1E1E22;          // Card background

    // Glass panel effect colors
    public static final int GLASS_BG = 0xCC1A1A1E;        // Semi-transparent dark
    public static final int GLASS_BORDER = 0x33D4A017;    // Subtle gold border
    public static final int GLASS_OVERLAY = 0x15FFFFFF;    // Light overlay for glass

    // Text colors
    public static final int TEXT_PRIMARY = 0xFFF5F5F5;     // Near white
    public static final int TEXT_SECONDARY = 0xFFB0B0B0;   // Light gray
    public static final int TEXT_HINT = 0xFF707070;        // Dark gray

    // Message bubbles
    public static final int BUBBLE_OUT = 0xFF2D2520;       // Dark rum for sent messages
    public static final int BUBBLE_OUT_GRADIENT = 0xFF3D3025; // Gradient end
    public static final int BUBBLE_IN = 0xFF1E1E22;        // Dark surface for received
    public static final int BUBBLE_TEXT = 0xFFF5F5F5;       // White text

    // Action bar
    public static final int ACTION_BAR = 0xFF141418;       // Very dark
    public static final int ACTION_BAR_TEXT = 0xFFF4C430;   // Gold text

    // Tab indicator
    public static final int TAB_INDICATOR = 0xFFD4A017;    // Gold indicator
    public static final int TAB_TEXT_ACTIVE = 0xFFD4A017;
    public static final int TAB_TEXT_INACTIVE = 0xFF707070;

    // Status bar
    public static final int STATUS_BAR = 0xFF0A0A0C;

    // Navigation bar
    public static final int NAV_BAR = 0xFF0D0D0F;

    // Dividers
    public static final int DIVIDER = 0xFF2A2A2E;

    // Online indicator
    public static final int ONLINE = 0xFF4CAF50;

    // Unread badge
    public static final int BADGE_BG = 0xFFD4A017;
    public static final int BADGE_TEXT = 0xFF000000;

    // Chat list
    public static final int CHAT_NAME = 0xFFF5F5F5;
    public static final int CHAT_MESSAGE = 0xFFB0B0B0;
    public static final int CHAT_DATE = 0xFF707070;
    public static final int CHAT_UNREAD = 0xFFD4A017;

    // Glass panel blur radius
    public static final float GLASS_BLUR_RADIUS = 25f;
    public static final float GLASS_CORNER_RADIUS = 16f;

    // Gradient for premium-like effects
    public static final int[] PREMIUM_GRADIENT = {
        0xFFD4A017, // Gold
        0xFFCD7F32, // Bronze
        0xFF8B4513, // Dark rum
        0xFFD4A017, // Gold again
    };
}
