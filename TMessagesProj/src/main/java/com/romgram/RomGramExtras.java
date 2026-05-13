package com.romgram;

import android.app.AlertDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;

import java.util.Random;

public class RomGramExtras {

    private static SharedPreferences prefs;

    public static void init() {
        prefs = ApplicationLoader.applicationContext.getSharedPreferences("romgram_extras", Context.MODE_PRIVATE);
    }

    public static int getTotalMessagesSent() { return prefs.getInt("total_sent", 0); }
    public static int getTotalMessagesReceived() { return prefs.getInt("total_received", 0); }
    public static int getTotalVoiceSent() { return prefs.getInt("total_voice", 0); }
    public static int getTotalMediaSent() { return prefs.getInt("total_media", 0); }

    public static void incrementStat(String key) {
        int current = prefs.getInt(key, 0);
        prefs.edit().putInt(key, current + 1).apply();
    }

    public static String getChatMood() { return prefs.getString("chat_mood", ""); }
    public static void setChatMood(String mood) { prefs.edit().putString("chat_mood", mood).apply(); }

    public static int getCurrentFont() { return prefs.getInt("custom_font", 0); }
    public static void setCurrentFont(int font) { prefs.edit().putInt("custom_font", font).apply(); }

    public static final String[] FONT_OPTIONS = {
        "Default", "Rounded", "Monospace", "Handwriting", "Retro", "Elegant"
    };

    public static int getMessageEffect() { return prefs.getInt("msg_effect", 0); }
    public static void setMessageEffect(int effect) { prefs.edit().putInt("msg_effect", effect).apply(); }

    public static final String[] MESSAGE_EFFECTS = {
        "None", "\u2728 Sparkle", "\uD83D\uDD25 Fire", "\u2764 Hearts",
        "\u26A1 Lightning", "\uD83C\uDF1F Glow", "\uD83C\uDF08 Rainbow"
    };

    private static final String[] FORTUNES = {
        "Today is your lucky day! \uD83C\uDF40",
        "A great opportunity is coming your way \u2B50",
        "Someone is thinking about you right now \uD83D\uDC95",
        "Your creativity will be rewarded soon \uD83C\uDFA8",
        "An unexpected message will bring joy \uD83D\uDCEC",
        "Trust your instincts today \uD83E\uDDE0",
        "A new friendship is on the horizon \uD83C\uDF1F",
        "Your patience will pay off \u23F3",
        "Something you lost will be found \uD83D\uDD0D",
        "A pleasant surprise awaits you \uD83C\uDF81",
        "Your kindness will come back tenfold \uD83D\uDC9D",
        "Today's challenge is tomorrow's strength \uD83D\uDCAA",
    };

    public static void showFortune(Context context) {
        String fortune = FORTUNES[new Random().nextInt(FORTUNES.length)];
        new AlertDialog.Builder(context)
            .setTitle("\uD83E\uDD60 Fortune Cookie")
            .setMessage(fortune)
            .setPositiveButton("\uD83D\uDE4F Nice!", null)
            .show();
    }

    public static void showStats(Context context) {
        String stats = "\uD83D\uDCCA Your RomGram Stats\n\n"
            + "\uD83D\uDCE4 Messages Sent: " + getTotalMessagesSent() + "\n"
            + "\uD83D\uDCE5 Messages Received: " + getTotalMessagesReceived() + "\n"
            + "\uD83C\uDFA4 Voice Messages: " + getTotalVoiceSent() + "\n"
            + "\uD83D\uDCCE Media Shared: " + getTotalMediaSent() + "\n"
            + "\u2B50 Stars: " + RomGramFeatures.getStarsBalance() + "\n"
            + "\uD83C\uDFAD NFTs: " + RomGramNFTMarket.getOwnedItems().size() + "/" + RomGramNFTMarket.ALL_NFTS.length;

        new AlertDialog.Builder(context)
            .setTitle("\uD83D\uDCCA Statistics")
            .setMessage(stats)
            .setPositiveButton("OK", null)
            .show();
    }

    public static void showStarsGrant(Context context) {
        LinearLayout layout = new LinearLayout(context);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(AndroidUtilities.dp(24), AndroidUtilities.dp(16),
                         AndroidUtilities.dp(24), AndroidUtilities.dp(8));

        TextView label = new TextView(context);
        label.setText("Current balance: \u2B50 " + RomGramFeatures.getStarsBalance());
        label.setTextSize(16);
        layout.addView(label);

        EditText input = new EditText(context);
        input.setHint("Enter amount (any number!)");
        input.setInputType(android.text.InputType.TYPE_CLASS_NUMBER);
        layout.addView(input);

        new AlertDialog.Builder(context)
            .setTitle("\u2B50 Grant Stars")
            .setView(layout)
            .setPositiveButton("Grant", (d, w) -> {
                try {
                    int amount = Integer.parseInt(input.getText().toString());
                    RomGramFeatures.grantCustomStars(context, amount);
                } catch (NumberFormatException e) {
                    Toast.makeText(context, "Invalid number", Toast.LENGTH_SHORT).show();
                }
            })
            .setNeutralButton("+10000 \u2B50", (d, w) -> {
                RomGramFeatures.grantCustomStars(context, 10000);
            })
            .setNegativeButton("Cancel", null)
            .show();
    }
}
