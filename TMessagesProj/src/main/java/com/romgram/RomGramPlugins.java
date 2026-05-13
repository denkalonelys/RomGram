package com.romgram;

import android.app.AlertDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.widget.Toast;

import org.telegram.messenger.ApplicationLoader;

public class RomGramPlugins {

    private static SharedPreferences prefs;

    public static class Plugin {
        public String id;
        public String name;
        public String description;
        public String version;
        public String author;
        public boolean enabled;

        public Plugin(String id, String name, String desc, String version, String author) {
            this.id = id;
            this.name = name;
            this.description = desc;
            this.version = version;
            this.author = author;
            this.enabled = false;
        }
    }

    public static final Plugin[] BUILT_IN_PLUGINS = {
        new Plugin("ghost_mode", "\uD83D\uDC7B Ghost Mode Pro",
            "Advanced ghost mode with per-chat settings", "2.0", "RomGram Team"),
        new Plugin("msg_translator", "\uD83C\uDF10 Auto Translator",
            "Automatically translate incoming messages", "1.5", "RomGram Team"),
        new Plugin("media_downloader", "\uD83D\uDCE5 Media Downloader",
            "Download any media without restrictions", "1.3", "RomGram Team"),
        new Plugin("chat_backup", "\uD83D\uDCBE Chat Backup",
            "Backup chats locally with encryption", "1.0", "RomGram Team"),
        new Plugin("spam_guard", "\uD83D\uDEE1 Spam Guard",
            "AI-powered spam detection and filtering", "1.2", "RomGram Team"),
        new Plugin("theme_engine", "\uD83C\uDFA8 Theme Engine",
            "Create and share custom themes with animations", "2.0", "RomGram Team"),
        new Plugin("story_saver", "\uD83D\uDCF8 Story Saver",
            "Save anyone's stories anonymously", "1.1", "RomGram Team"),
        new Plugin("voice_notes_plus", "\uD83C\uDFA4 Voice Notes+",
            "Record voice notes with effects and speed control", "1.0", "RomGram Team"),
        new Plugin("auto_reply", "\uD83E\uDD16 Auto Reply",
            "Set auto-reply messages when you are away", "1.4", "RomGram Team"),
        new Plugin("link_preview_plus", "\uD83D\uDD17 Link Preview+",
            "Enhanced link previews with full page screenshots", "1.0", "RomGram Team"),
    };

    public static void init() {
        prefs = ApplicationLoader.applicationContext.getSharedPreferences("romgram_plugins", Context.MODE_PRIVATE);
        for (Plugin p : BUILT_IN_PLUGINS) {
            p.enabled = prefs.getBoolean("plugin_" + p.id, true);
        }
    }

    public static void togglePlugin(String pluginId, boolean enabled) {
        prefs.edit().putBoolean("plugin_" + pluginId, enabled).apply();
        for (Plugin p : BUILT_IN_PLUGINS) {
            if (p.id.equals(pluginId)) {
                p.enabled = enabled;
                break;
            }
        }
    }

    public static boolean isPluginEnabled(String pluginId) {
        return prefs.getBoolean("plugin_" + pluginId, true);
    }

    public static void showPluginManager(Context context) {
        String[] names = new String[BUILT_IN_PLUGINS.length];
        boolean[] checked = new boolean[BUILT_IN_PLUGINS.length];

        for (int i = 0; i < BUILT_IN_PLUGINS.length; i++) {
            Plugin p = BUILT_IN_PLUGINS[i];
            names[i] = p.name + " v" + p.version + "\n   " + p.description;
            checked[i] = p.enabled;
        }

        new AlertDialog.Builder(context)
            .setTitle("\uD83D\uDD0C Plugin Manager")
            .setMultiChoiceItems(names, checked, (dialog, which, isChecked) -> {
                Plugin p = BUILT_IN_PLUGINS[which];
                togglePlugin(p.id, isChecked);
                Toast.makeText(context,
                    p.name + (isChecked ? " enabled" : " disabled"),
                    Toast.LENGTH_SHORT).show();
            })
            .setPositiveButton("OK", null)
            .setNeutralButton("Enable All", (d, w) -> {
                for (Plugin p : BUILT_IN_PLUGINS) togglePlugin(p.id, true);
                Toast.makeText(context, "All plugins enabled!", Toast.LENGTH_SHORT).show();
            })
            .show();
    }
}
