/*
 * RomGram Features - NFT, Stars, Bam-Bam, and more
 */

package com.romgram;

import android.app.AlertDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.widget.Toast;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class RomGramFeatures {

    private static SharedPreferences prefs;

    public static void init() {
        prefs = ApplicationLoader.applicationContext.getSharedPreferences("romgram_features", Context.MODE_PRIVATE);
    }

    // ======== LOCAL NFT ========
    
    public static class LocalNFT {
        public String name;
        public String description;
        public int rarity; // 1=Common, 2=Rare, 3=Epic, 4=Legendary
        public int color;
        public long timestamp;

        public LocalNFT(String name, String description, int rarity) {
            this.name = name;
            this.description = description;
            this.rarity = rarity;
            this.timestamp = System.currentTimeMillis();
            switch (rarity) {
                case 4: this.color = 0xFFFFD700; break; // Gold - Legendary
                case 3: this.color = 0xFF9B59B6; break; // Purple - Epic
                case 2: this.color = 0xFF3498DB; break; // Blue - Rare
                default: this.color = 0xFF95A5A6; break; // Gray - Common
            }
        }

        public String getRarityName() {
            switch (rarity) {
                case 4: return "Legendary";
                case 3: return "Epic";
                case 2: return "Rare";
                default: return "Common";
            }
        }
    }

    // Predefined NFT collection
    public static final LocalNFT[] NFT_COLLECTION = {
        new LocalNFT("Golden Rum", "A bottle of the finest aged rum", 4),
        new LocalNFT("Captain\'s Hat", "The captain\'s legendary hat", 4),
        new LocalNFT("Treasure Map", "X marks the spot", 3),
        new LocalNFT("Pirate Flag", "Jolly Roger flying high", 3),
        new LocalNFT("Ancient Compass", "Points to treasure", 3),
        new LocalNFT("Rum Barrel", "Full of the good stuff", 2),
        new LocalNFT("Ship Wheel", "Steer your destiny", 2),
        new LocalNFT("Anchor", "Hold your ground", 2),
        new LocalNFT("Parrot", "Polly wants a cracker", 1),
        new LocalNFT("Coconut", "Tropical vibes", 1),
        new LocalNFT("Seashell", "Sounds of the ocean", 1),
        new LocalNFT("Palm Tree", "Island life", 1),
    };

    public static Set<String> getOwnedNFTs() {
        return prefs.getStringSet("owned_nfts", new HashSet<>());
    }

    public static void mintNFT(String nftName) {
        Set<String> owned = new HashSet<>(getOwnedNFTs());
        owned.add(nftName);
        prefs.edit().putStringSet("owned_nfts", owned).apply();
    }

    public static void mintRandomNFT(Context context) {
        Random random = new Random();
        LocalNFT nft = NFT_COLLECTION[random.nextInt(NFT_COLLECTION.length)];
        mintNFT(nft.name);
        Toast.makeText(context,
            "\uD83C\uDF1F Minted: " + nft.name + " [" + nft.getRarityName() + "]",
            Toast.LENGTH_LONG).show();
    }

    // ======== LOCAL STARS ========

    public static int getStarsBalance() {
        return prefs.getInt("stars_balance", 100); // Start with 100 stars
    }

    public static void addStars(int amount) {
        int current = getStarsBalance();
        prefs.edit().putInt("stars_balance", current + amount).apply();
    }

    public static void grantDailyStars(Context context) {
        // RomGram: unlimited stars for everyone!
        int bonus = 500 + new Random().nextInt(500); // 500-999 stars each time
        addStars(bonus);
        Toast.makeText(context,
            "\u2B50 Bonus: +" + bonus + " Stars! Total: " + getStarsBalance(),
            Toast.LENGTH_LONG).show();
    }

    public static void grantCustomStars(Context context, int amount) {
        addStars(amount);
        Toast.makeText(context,
            "\u2B50 +" + amount + " Stars! Total: " + getStarsBalance(),
            Toast.LENGTH_LONG).show();
    }

    public static void setStarsBalance(int amount) {
        prefs.edit().putInt("stars_balance", amount).apply();
    }

    // ======== BAM-BAM ========

    public static void showBamBam(Context context) {
        new AlertDialog.Builder(context)
            .setTitle("\uD83D\uDCA5 Bam-Bam")
            .setMessage("\uD83D\uDEA7 This feature is in development!\n\nComing soon in RomGram updates.")
            .setPositiveButton("OK", null)
            .show();
    }

    // ======== DRAW METHODS ========

    /**
     * Draw stars indicator on profile
     */
    public static void drawStarsIndicator(Canvas canvas, float x, float y, float size) {
        Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        paint.setShader(new LinearGradient(x, y, x + size * 3, y + size,
            0xFFFFD700, 0xFFFFA500, Shader.TileMode.CLAMP));

        RectF rect = new RectF(x, y, x + size * 3, y + size);
        canvas.drawRoundRect(rect, size / 2, size / 2, paint);

        Paint textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        textPaint.setColor(Color.WHITE);
        textPaint.setTextSize(size * 0.6f);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setFakeBoldText(true);

        int balance = getStarsBalance();
        canvas.drawText("\u2B50 " + balance, x + size * 1.5f, y + size * 0.7f, textPaint);
    }

    /**
     * Draw NFT badge on profile
     */
    public static void drawNFTBadge(Canvas canvas, float x, float y, float size, LocalNFT nft) {
        if (nft == null) return;

        Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        paint.setColor(nft.color);
        paint.setAlpha(200);

        RectF rect = new RectF(x, y, x + size * 4, y + size);
        canvas.drawRoundRect(rect, size / 2, size / 2, paint);

        Paint textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        textPaint.setColor(Color.WHITE);
        textPaint.setTextSize(size * 0.55f);
        textPaint.setTextAlign(Paint.Align.CENTER);
        canvas.drawText(nft.name, x + size * 2, y + size * 0.7f, textPaint);
    }
}
