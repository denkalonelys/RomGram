/*
 * RomGram for Android
 * Custom Telegram client with premium features
 */

package com.romgram;

import android.content.Context;
import android.content.SharedPreferences;
import org.telegram.messenger.ApplicationLoader;
import java.util.HashSet;
import java.util.Set;

public class RomGramConfig {

    private static SharedPreferences preferences;
    private static final String PREFS_NAME = "romgram_config";

    // Admin usernames
    public static final String[] ADMIN_USERNAMES = {"pvpya123", "iamhaveyou"};

    // Features
    public static boolean localPremium;
    public static boolean unlimitedPins;
    public static boolean localNFT;
    public static boolean localStars;
    public static boolean glassTheme;
    public static boolean autoProxy;

    // Blocked users (admin feature)
    private static Set<String> blockedUsers;

    public static void init() {
        preferences = ApplicationLoader.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        localPremium = preferences.getBoolean("localPremium", true);
        unlimitedPins = preferences.getBoolean("unlimitedPins", true);
        localNFT = preferences.getBoolean("localNFT", true);
        localStars = preferences.getBoolean("localStars", true);
        glassTheme = preferences.getBoolean("glassTheme", true);
        autoProxy = preferences.getBoolean("autoProxy", true);
        blockedUsers = preferences.getStringSet("blockedUsers", new HashSet<>());
    }

    public static boolean isAdmin(String username) {
        if (username == null) return false;
        username = username.toLowerCase().replace("@", "");
        for (String admin : ADMIN_USERNAMES) {
            if (admin.equalsIgnoreCase(username)) return true;
        }
        return false;
    }

    public static boolean isUserBlocked(String username) {
        if (username == null || blockedUsers == null) return false;
        return blockedUsers.contains(username.toLowerCase());
    }

    public static void blockUser(String username) {
        if (username == null) return;
        if (blockedUsers == null) blockedUsers = new HashSet<>();
        blockedUsers.add(username.toLowerCase());
        preferences.edit().putStringSet("blockedUsers", blockedUsers).apply();
    }

    public static void unblockUser(String username) {
        if (username == null || blockedUsers == null) return;
        blockedUsers.remove(username.toLowerCase());
        preferences.edit().putStringSet("blockedUsers", blockedUsers).apply();
    }

    public static Set<String> getBlockedUsers() {
        return blockedUsers != null ? blockedUsers : new HashSet<>();
    }

    public static void setFeature(String key, boolean value) {
        preferences.edit().putBoolean(key, value).apply();
        switch (key) {
            case "localPremium": localPremium = value; break;
            case "unlimitedPins": unlimitedPins = value; break;
            case "localNFT": localNFT = value; break;
            case "localStars": localStars = value; break;
            case "glassTheme": glassTheme = value; break;
            case "autoProxy": autoProxy = value; break;
        }
    }
}
