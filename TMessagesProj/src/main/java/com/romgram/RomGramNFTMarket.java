package com.romgram;

import android.app.AlertDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.widget.Toast;

import org.telegram.messenger.ApplicationLoader;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RomGramNFTMarket {

    private static SharedPreferences prefs;

    public static void init() {
        prefs = ApplicationLoader.applicationContext.getSharedPreferences("romgram_nft_market", Context.MODE_PRIVATE);
    }

    public static class NFTItem {
        public String id;
        public String name;
        public String emoji;
        public String category;
        public int rarity;
        public String description;

        public NFTItem(String id, String name, String emoji, String category, int rarity, String desc) {
            this.id = id;
            this.name = name;
            this.emoji = emoji;
            this.category = category;
            this.rarity = rarity;
            this.description = desc;
        }

        public String getRarityStars() {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < rarity; i++) sb.append("\u2B50");
            return sb.toString();
        }
    }

    public static final NFTItem[] ALL_NFTS = {
        new NFTItem("avatar_golden_skull", "Golden Skull", "\uD83D\uDC80", "Avatars", 5, "Legendary golden skull avatar"),
        new NFTItem("avatar_diamond_crown", "Diamond Crown", "\uD83D\uDC51", "Avatars", 5, "Crown encrusted with diamonds"),
        new NFTItem("avatar_fire_phoenix", "Fire Phoenix", "\uD83D\uDD25", "Avatars", 5, "Phoenix rising from flames"),
        new NFTItem("avatar_ice_dragon", "Ice Dragon", "\uD83D\uDC09", "Avatars", 4, "Frozen dragon of the north"),
        new NFTItem("avatar_shadow_ninja", "Shadow Ninja", "\uD83E\uDD77", "Avatars", 4, "Master of stealth"),
        new NFTItem("avatar_cyber_wolf", "Cyber Wolf", "\uD83D\uDC3A", "Avatars", 4, "Digital wolf from the future"),
        new NFTItem("avatar_neon_cat", "Neon Cat", "\uD83D\uDC31", "Avatars", 3, "Glowing neon cat"),
        new NFTItem("avatar_pixel_warrior", "Pixel Warrior", "\u2694", "Avatars", 3, "8-bit warrior hero"),
        new NFTItem("avatar_space_explorer", "Space Explorer", "\uD83D\uDE80", "Avatars", 3, "Journey through the cosmos"),
        new NFTItem("avatar_ocean_spirit", "Ocean Spirit", "\uD83C\uDF0A", "Avatars", 2, "Spirit of the deep sea"),
        new NFTItem("bg_galaxy", "Galaxy Swirl", "\uD83C\uDF0C", "Backgrounds", 5, "Spinning galaxy background"),
        new NFTItem("bg_aurora", "Aurora Borealis", "\uD83C\uDF0C", "Backgrounds", 5, "Northern lights animation"),
        new NFTItem("bg_matrix", "Matrix Rain", "\uD83D\uDDA5", "Backgrounds", 4, "Green code rain effect"),
        new NFTItem("bg_sakura", "Sakura Petals", "\uD83C\uDF38", "Backgrounds", 4, "Falling cherry blossoms"),
        new NFTItem("bg_neon_city", "Neon City", "\uD83C\uDF03", "Backgrounds", 4, "Cyberpunk cityscape"),
        new NFTItem("bg_underwater", "Underwater", "\uD83D\uDC20", "Backgrounds", 3, "Deep ocean scene"),
        new NFTItem("bg_sunset", "Golden Sunset", "\uD83C\uDF05", "Backgrounds", 3, "Beautiful sunset gradient"),
        new NFTItem("bg_snow", "Snow Storm", "\u2744", "Backgrounds", 2, "Peaceful snowfall"),
        new NFTItem("bg_rain", "Rain Drops", "\uD83C\uDF27", "Backgrounds", 2, "Gentle rain animation"),
        new NFTItem("bg_stars", "Starfield", "\u2B50", "Backgrounds", 1, "Twinkling star field"),
        new NFTItem("emoji_premium_gold", "Premium Gold Pack", "\uD83C\uDF1F", "Emoji Packs", 5, "50 exclusive gold emojis"),
        new NFTItem("emoji_anime", "Anime Pack", "\uD83C\uDF80", "Emoji Packs", 4, "Cute anime-style emojis"),
        new NFTItem("emoji_memes", "Meme Lord Pack", "\uD83E\uDD21", "Emoji Packs", 4, "Classic meme emojis"),
        new NFTItem("emoji_flags", "Rare Flags", "\uD83C\uDFF4", "Emoji Packs", 3, "Exclusive flag designs"),
        new NFTItem("emoji_food", "Gourmet Pack", "\uD83C\uDF5C", "Emoji Packs", 2, "Fancy food emojis"),
        new NFTItem("frame_diamond", "Diamond Frame", "\uD83D\uDC8E", "Profile Frames", 5, "Sparkling diamond profile border"),
        new NFTItem("frame_fire", "Fire Frame", "\uD83D\uDD25", "Profile Frames", 5, "Burning flame animation"),
        new NFTItem("frame_rainbow", "Rainbow Frame", "\uD83C\uDF08", "Profile Frames", 4, "Colorful rainbow border"),
        new NFTItem("frame_electric", "Electric Frame", "\u26A1", "Profile Frames", 4, "Lightning bolt animation"),
        new NFTItem("frame_nature", "Nature Frame", "\uD83C\uDF3F", "Profile Frames", 3, "Green leaves border"),
        new NFTItem("frame_ice", "Ice Frame", "\u2744", "Profile Frames", 3, "Frozen crystal border"),
        new NFTItem("frame_gold", "Gold Frame", "\uD83E\uDD47", "Profile Frames", 2, "Classic gold border"),
        new NFTItem("frame_silver", "Silver Frame", "\uD83E\uDD48", "Profile Frames", 1, "Clean silver border"),
        new NFTItem("sticker_pepe_rare", "Rare Pepe Collection", "\uD83D\uDC38", "Sticker Packs", 5, "Ultra-rare Pepe stickers"),
        new NFTItem("sticker_doge", "Doge Collection", "\uD83D\uDC36", "Sticker Packs", 4, "Much wow stickers"),
        new NFTItem("sticker_cats", "Cat Lords", "\uD83D\uDC31", "Sticker Packs", 3, "Majestic cat stickers"),
        new NFTItem("sticker_skull", "Skull Gang", "\uD83D\uDC80", "Sticker Packs", 3, "Edgy skull stickers"),
        new NFTItem("theme_cyberpunk", "Cyberpunk 2077", "\uD83E\uDD16", "Chat Themes", 5, "Neon cyberpunk chat theme"),
        new NFTItem("theme_retro", "Retro Wave", "\uD83C\uDF1F", "Chat Themes", 4, "80s synthwave aesthetic"),
        new NFTItem("theme_minimalist", "Ultra Minimal", "\u25AA", "Chat Themes", 3, "Clean minimal design"),
        new NFTItem("theme_dark_purple", "Dark Purple", "\uD83D\uDC9C", "Chat Themes", 3, "Deep purple vibes"),
        new NFTItem("theme_forest", "Forest Green", "\uD83C\uDF32", "Chat Themes", 2, "Peaceful forest colors"),
        new NFTItem("effect_confetti", "Confetti Burst", "\uD83C\uDF89", "Effects", 4, "Confetti on message send"),
        new NFTItem("effect_hearts", "Heart Rain", "\u2764", "Effects", 3, "Hearts falling animation"),
        new NFTItem("effect_sparkle", "Sparkle Trail", "\u2728", "Effects", 3, "Sparkle effect on scroll"),
        new NFTItem("effect_lightning", "Lightning Flash", "\u26A1", "Effects", 2, "Flash on new message"),
        new NFTItem("namecolor_rainbow", "Rainbow Name", "\uD83C\uDF08", "Name Colors", 5, "Rainbow gradient username"),
        new NFTItem("namecolor_gold", "Golden Name", "\uD83E\uDD47", "Name Colors", 4, "Gold shimmering username"),
        new NFTItem("namecolor_neon", "Neon Name", "\uD83D\uDCA1", "Name Colors", 3, "Bright neon glow"),
        new NFTItem("namecolor_ice", "Ice Name", "\u2744", "Name Colors", 2, "Frosty blue name"),
    };

    public static Set<String> getOwnedItems() {
        return prefs.getStringSet("owned_items", new HashSet<>());
    }

    public static void claimItem(String itemId) {
        Set<String> owned = new HashSet<>(getOwnedItems());
        owned.add(itemId);
        prefs.edit().putStringSet("owned_items", owned).apply();
    }

    public static void claimAll() {
        Set<String> owned = new HashSet<>();
        for (NFTItem item : ALL_NFTS) {
            owned.add(item.id);
        }
        prefs.edit().putStringSet("owned_items", owned).apply();
    }

    public static boolean isOwned(String itemId) {
        return getOwnedItems().contains(itemId);
    }

    public static String getEquippedAvatar() { return prefs.getString("equipped_avatar", ""); }
    public static String getEquippedBackground() { return prefs.getString("equipped_bg", ""); }
    public static String getEquippedFrame() { return prefs.getString("equipped_frame", ""); }
    public static String getEquippedNameColor() { return prefs.getString("equipped_namecolor", ""); }

    public static void equipItem(String category, String itemId) {
        switch (category) {
            case "Avatars": prefs.edit().putString("equipped_avatar", itemId).apply(); break;
            case "Backgrounds": prefs.edit().putString("equipped_bg", itemId).apply(); break;
            case "Profile Frames": prefs.edit().putString("equipped_frame", itemId).apply(); break;
            case "Name Colors": prefs.edit().putString("equipped_namecolor", itemId).apply(); break;
        }
    }

    public static void showMarketplace(Context context) {
        String[] categories = {"\uD83C\uDFA8 All Items", "\uD83D\uDC64 Avatars", "\uD83D\uDDBC Backgrounds",
            "\uD83D\uDE00 Emoji Packs", "\uD83D\uDDBC Profile Frames", "\uD83C\uDFAD Sticker Packs",
            "\uD83C\uDFA8 Chat Themes", "\u2728 Effects", "\uD83C\uDF08 Name Colors",
            "\uD83C\uDF81 CLAIM ALL FREE"};

        new AlertDialog.Builder(context)
            .setTitle("\uD83D\uDECD RomGram NFT Market")
            .setItems(categories, (dialog, which) -> {
                if (which == categories.length - 1) {
                    claimAll();
                    Toast.makeText(context, "\uD83C\uDF89 All " + ALL_NFTS.length + " NFTs claimed for FREE!", Toast.LENGTH_LONG).show();
                } else {
                    String filter = which == 0 ? null : categories[which].substring(2).trim();
                    showCategory(context, filter);
                }
            })
            .show();
    }

    public static void showCategory(Context context, String categoryFilter) {
        List<NFTItem> filtered = new ArrayList<>();
        for (NFTItem item : ALL_NFTS) {
            if (categoryFilter == null || item.category.equals(categoryFilter)) {
                filtered.add(item);
            }
        }

        String[] names = new String[filtered.size()];
        for (int i = 0; i < filtered.size(); i++) {
            NFTItem item = filtered.get(i);
            boolean owned = isOwned(item.id);
            names[i] = item.emoji + " " + item.name + " " + item.getRarityStars()
                + (owned ? " [OWNED]" : " [FREE]");
        }

        String title = categoryFilter != null ? categoryFilter : "All Items";
        new AlertDialog.Builder(context)
            .setTitle("\uD83D\uDECD " + title + " (" + filtered.size() + ")")
            .setItems(names, (dialog, which) -> {
                NFTItem item = filtered.get(which);
                showItemDetail(context, item);
            })
            .show();
    }

    public static void showItemDetail(Context context, NFTItem item) {
        boolean owned = isOwned(item.id);
        String msg = item.emoji + " " + item.name + "\n\n"
            + "Category: " + item.category + "\n"
            + "Rarity: " + item.getRarityStars() + "\n"
            + "Description: " + item.description + "\n\n"
            + (owned ? "\u2705 You own this item!" : "\uD83C\uDD93 FREE - Claim it now!");

        AlertDialog.Builder builder = new AlertDialog.Builder(context)
            .setTitle(item.name)
            .setMessage(msg);

        if (!owned) {
            builder.setPositiveButton("\uD83C\uDF81 Claim Free", (d, w) -> {
                claimItem(item.id);
                Toast.makeText(context, "\u2705 " + item.name + " is now yours!", Toast.LENGTH_SHORT).show();
            });
        } else {
            builder.setPositiveButton("\uD83D\uDC55 Equip", (d, w) -> {
                equipItem(item.category, item.id);
                Toast.makeText(context, "\uD83D\uDC4D Equipped: " + item.name, Toast.LENGTH_SHORT).show();
            });
        }
        builder.setNegativeButton("Close", null);
        builder.show();
    }
}
