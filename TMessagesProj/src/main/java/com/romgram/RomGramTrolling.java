package com.romgram;

import android.app.AlertDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;

import org.telegram.messenger.ApplicationLoader;

import java.util.Random;

public class RomGramTrolling {

    private static SharedPreferences prefs;
    private static final Handler handler = new Handler(Looper.getMainLooper());
    private static final Random random = new Random();

    public static void init() {
        prefs = ApplicationLoader.applicationContext.getSharedPreferences("romgram_trolling", Context.MODE_PRIVATE);
    }

    public static boolean isFakeTypingEnabled() {
        return prefs.getBoolean("fake_typing", false);
    }

    public static void setFakeTyping(boolean enabled) {
        prefs.edit().putBoolean("fake_typing", enabled).apply();
    }

    public static boolean isFakeOnlineEnabled() {
        return prefs.getBoolean("fake_online", false);
    }

    public static void setFakeOnline(boolean enabled) {
        prefs.edit().putBoolean("fake_online", enabled).apply();
    }

    public static boolean isInvisibleReadEnabled() {
        return prefs.getBoolean("invisible_read", false);
    }

    public static void setInvisibleRead(boolean enabled) {
        prefs.edit().putBoolean("invisible_read", enabled).apply();
    }

    public static boolean isAntiDeleteEnabled() {
        return prefs.getBoolean("anti_delete", true);
    }

    public static void setAntiDelete(boolean enabled) {
        prefs.edit().putBoolean("anti_delete", enabled).apply();
    }

    public static boolean isFakeLastSeenEnabled() {
        return prefs.getBoolean("fake_last_seen", false);
    }

    public static void setFakeLastSeen(boolean enabled) {
        prefs.edit().putBoolean("fake_last_seen", enabled).apply();
    }

    public static int getVoiceEffect() {
        return prefs.getInt("voice_effect", 0);
    }

    public static void setVoiceEffect(int effect) {
        prefs.edit().putInt("voice_effect", effect).apply();
    }

    public static String[] VOICE_EFFECTS = {
        "Normal", "Deep", "Helium", "Robot", "Echo", "Whisper", "Chipmunk"
    };

    public static boolean isFakeLocationEnabled() {
        return prefs.getBoolean("fake_location", false);
    }

    public static void setFakeLocation(boolean enabled) {
        prefs.edit().putBoolean("fake_location", enabled).apply();
    }

    public static boolean isStealthScreenshotEnabled() {
        return prefs.getBoolean("stealth_screenshot", true);
    }

    public static void setStealthScreenshot(boolean enabled) {
        prefs.edit().putBoolean("stealth_screenshot", enabled).apply();
    }

    public static String getCustomStatus() {
        return prefs.getString("custom_status", "");
    }

    public static void setCustomStatus(String status) {
        prefs.edit().putString("custom_status", status).apply();
    }

    public static void showTrollMenu(Context context) {
        String[] items = {
            "\uD83D\uDCDD Fake Typing (sends 'typing...' forever)",
            "\uD83D\uDFE2 Fake Online (always online)",
            "\uD83D\uDC7B Invisible Read (no blue checks)",
            "\uD83D\uDEAB Anti-Delete (save deleted msgs)",
            "\uD83D\uDD70 Fake Last Seen",
            "\uD83C\uDFA4 Voice Changer",
            "\uD83D\uDCCD Fake Location",
            "\uD83D\uDCF8 Stealth Screenshots",
            "\uD83C\uDFAD Custom Status (any emoji)",
        };
        boolean[] states = {
            isFakeTypingEnabled(),
            isFakeOnlineEnabled(),
            isInvisibleReadEnabled(),
            isAntiDeleteEnabled(),
            isFakeLastSeenEnabled(),
            getVoiceEffect() > 0,
            isFakeLocationEnabled(),
            isStealthScreenshotEnabled(),
            getCustomStatus().length() > 0,
        };

        new AlertDialog.Builder(context)
            .setTitle("\uD83D\uDE08 Troll Tools")
            .setMultiChoiceItems(items, states, (dialog, which, isChecked) -> {
                switch (which) {
                    case 0: setFakeTyping(isChecked); break;
                    case 1: setFakeOnline(isChecked); break;
                    case 2: setInvisibleRead(isChecked); break;
                    case 3: setAntiDelete(isChecked); break;
                    case 4: setFakeLastSeen(isChecked); break;
                    case 6: setFakeLocation(isChecked); break;
                    case 7: setStealthScreenshot(isChecked); break;
                }
                Toast.makeText(context, isChecked ? "Enabled" : "Disabled", Toast.LENGTH_SHORT).show();
            })
            .setPositiveButton("OK", null)
            .show();
    }
}
