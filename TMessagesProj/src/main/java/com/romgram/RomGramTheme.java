package com.romgram;

import android.content.Context;
import android.content.SharedPreferences;

import org.telegram.messenger.ApplicationLoader;
import org.telegram.ui.ActionBar.Theme;

public class RomGramTheme {

    private static final String PREFS_NAME = "romgram_theme";
    private static final String KEY_THEME_APPLIED = "theme_applied_v4";

    public static void applyDefaultThemeIfNeeded() {
        try {
            SharedPreferences prefs = ApplicationLoader.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
            if (!prefs.getBoolean(KEY_THEME_APPLIED, false)) {
                Theme.ThemeInfo darkTheme = null;
                for (Theme.ThemeInfo info : Theme.themes) {
                    if (info.getKey().contains("Dark Blue")) {
                        darkTheme = info;
                        break;
                    }
                }
                if (darkTheme != null) {
                    Theme.selectedAutoNightType = Theme.AUTO_NIGHT_TYPE_NONE;
                    Theme.applyTheme(darkTheme, true, true);
                }
                prefs.edit().putBoolean(KEY_THEME_APPLIED, true).apply();
            }
        } catch (Exception e) {
            // Ignore errors on first launch
        }
    }
}
