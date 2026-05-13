package com.romgram;

import android.app.AlertDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.HeaderCell;
import org.telegram.ui.Cells.TextCell;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.RecyclerListView;

import java.util.Random;

public class RomGramSettingsActivity extends BaseFragment {

    private RecyclerListView listView;

    private int rowCount = 0;

    private int trollHeaderRow;
    private int fakeTypingRow;
    private int fakeOnlineRow;
    private int invisibleReadRow;
    private int antiDeleteRow;
    private int stealthScreenshotRow;
    private int trollDividerRow;

    private int nftHeaderRow;
    private int nftMarketRow;
    private int claimAllNFTRow;
    private int nftDividerRow;

    private int starsHeaderRow;
    private int starsBalanceRow;
    private int grantStarsRow;
    private int grant10kStarsRow;
    private int starsDividerRow;

    private int pluginsHeaderRow;
    private int ghostModeRow;
    private int autoTranslatorRow;
    private int mediaDownloaderRow;
    private int spamGuardRow;
    private int storySaverRow;
    private int autoReplyRow;
    private int pluginsDividerRow;

    private int extrasHeaderRow;
    private int chatStatsRow;
    private int fortuneRow;
    private int bamBamRow;
    private int extrasDividerRow;

    private SharedPreferences trollPrefs;
    private SharedPreferences nftPrefs;
    private SharedPreferences starsPrefs;
    private SharedPreferences pluginPrefs;

    private int newRow() {
        return rowCount++;
    }

    private void updateRowsId() {
        rowCount = 0;

        trollHeaderRow = newRow();
        fakeTypingRow = newRow();
        fakeOnlineRow = newRow();
        invisibleReadRow = newRow();
        antiDeleteRow = newRow();
        stealthScreenshotRow = newRow();
        trollDividerRow = newRow();

        nftHeaderRow = newRow();
        nftMarketRow = newRow();
        claimAllNFTRow = newRow();
        nftDividerRow = newRow();

        starsHeaderRow = newRow();
        starsBalanceRow = newRow();
        grantStarsRow = newRow();
        grant10kStarsRow = newRow();
        starsDividerRow = newRow();

        pluginsHeaderRow = newRow();
        ghostModeRow = newRow();
        autoTranslatorRow = newRow();
        mediaDownloaderRow = newRow();
        spamGuardRow = newRow();
        storySaverRow = newRow();
        autoReplyRow = newRow();
        pluginsDividerRow = newRow();

        extrasHeaderRow = newRow();
        chatStatsRow = newRow();
        fortuneRow = newRow();
        bamBamRow = newRow();
        extrasDividerRow = newRow();
    }

    @Override
    public View createView(Context context) {
        trollPrefs = context.getSharedPreferences("romgram_trolling", Context.MODE_PRIVATE);
        nftPrefs = context.getSharedPreferences("romgram_nft_market", Context.MODE_PRIVATE);
        starsPrefs = context.getSharedPreferences("romgram_stars", Context.MODE_PRIVATE);
        pluginPrefs = context.getSharedPreferences("romgram_plugins", Context.MODE_PRIVATE);

        actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        actionBar.setTitle("\uD83C\uDF79 RomGram");
        actionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() {
            @Override
            public void onItemClick(int id) {
                if (id == -1) {
                    finishFragment();
                }
            }
        });

        updateRowsId();

        fragmentView = new LinearLayout(context);
        ((LinearLayout) fragmentView).setOrientation(LinearLayout.VERTICAL);
        fragmentView.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundGray));

        listView = new RecyclerListView(context);
        listView.setLayoutManager(new LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false));
        listView.setAdapter(new ListAdapter(context));
        ((LinearLayout) fragmentView).addView(listView, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.MATCH_PARENT));

        listView.setOnItemClickListener((view, position) -> {
            if (position == fakeTypingRow || position == fakeOnlineRow || position == invisibleReadRow ||
                    position == antiDeleteRow || position == stealthScreenshotRow) {
                handleTrollToggle(view, position);
            } else if (position == ghostModeRow || position == autoTranslatorRow || position == mediaDownloaderRow ||
                    position == spamGuardRow || position == storySaverRow || position == autoReplyRow) {
                handlePluginToggle(view, position);
            } else if (position == nftMarketRow) {
                showNFTMarket(context);
            } else if (position == claimAllNFTRow) {
                claimAllNFTs(context);
            } else if (position == grantStarsRow) {
                showGrantStarsDialog(context);
            } else if (position == grant10kStarsRow) {
                grantStars(10000, context);
            } else if (position == chatStatsRow) {
                Toast.makeText(context, "\uD83D\uDCCA Chat Stats: coming soon!", Toast.LENGTH_SHORT).show();
            } else if (position == fortuneRow) {
                showFortune(context);
            } else if (position == bamBamRow) {
                Toast.makeText(context, "\uD83D\uDCA5 Bam-Bam: \u0412 \u0440\u0430\u0437\u0440\u0430\u0431\u043E\u0442\u043A\u0435", Toast.LENGTH_SHORT).show();
            }
        });

        return fragmentView;
    }

    private void handleTrollToggle(View view, int position) {
        String key = "";
        if (position == fakeTypingRow) key = "fake_typing";
        else if (position == fakeOnlineRow) key = "fake_online";
        else if (position == invisibleReadRow) key = "invisible_read";
        else if (position == antiDeleteRow) key = "anti_delete";
        else if (position == stealthScreenshotRow) key = "stealth_screenshot";

        boolean current = trollPrefs.getBoolean(key, false);
        trollPrefs.edit().putBoolean(key, !current).apply();
        if (view instanceof TextCheckCell) {
            ((TextCheckCell) view).setChecked(!current);
        }
    }

    private void handlePluginToggle(View view, int position) {
        String key = "";
        if (position == ghostModeRow) key = "ghost_mode";
        else if (position == autoTranslatorRow) key = "auto_translator";
        else if (position == mediaDownloaderRow) key = "media_downloader";
        else if (position == spamGuardRow) key = "spam_guard";
        else if (position == storySaverRow) key = "story_saver";
        else if (position == autoReplyRow) key = "auto_reply";

        boolean current = pluginPrefs.getBoolean(key, false);
        pluginPrefs.edit().putBoolean(key, !current).apply();
        if (view instanceof TextCheckCell) {
            ((TextCheckCell) view).setChecked(!current);
        }
    }

    private void showNFTMarket(Context context) {
        String[] categories = {"Avatars", "Backgrounds", "Emoji Packs", "Profile Frames", "Sticker Packs", "Chat Themes", "Effects", "Name Colors"};
        int claimed = nftPrefs.getInt("claimed_count", 0);
        new AlertDialog.Builder(context)
                .setTitle("\uD83C\uDFA8 NFT Market")
                .setMessage("Total NFTs: 50+\nClaimed: " + claimed + "\nCategories: " + String.join(", ", categories) + "\n\nAll items are FREE!")
                .setPositiveButton("OK", null)
                .show();
    }

    private void claimAllNFTs(Context context) {
        nftPrefs.edit().putInt("claimed_count", 50).putBoolean("all_claimed", true).apply();
        Toast.makeText(context, "\u2705 All 50+ NFTs claimed!", Toast.LENGTH_SHORT).show();
        listView.getAdapter().notifyDataSetChanged();
    }

    private void showGrantStarsDialog(Context context) {
        EditText input = new EditText(context);
        input.setHint("Enter amount");
        input.setInputType(android.text.InputType.TYPE_CLASS_NUMBER);
        input.setPadding(AndroidUtilities.dp(20), AndroidUtilities.dp(10), AndroidUtilities.dp(20), AndroidUtilities.dp(10));

        new AlertDialog.Builder(context)
                .setTitle("\u2B50 Grant Stars")
                .setMessage("Current balance: " + starsPrefs.getInt("balance", 0) + " \u2B50")
                .setView(input)
                .setPositiveButton("Grant", (d, w) -> {
                    try {
                        int amount = Integer.parseInt(input.getText().toString());
                        grantStars(amount, context);
                    } catch (NumberFormatException e) {
                        Toast.makeText(context, "Invalid number", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void grantStars(int amount, Context context) {
        int current = starsPrefs.getInt("balance", 0);
        starsPrefs.edit().putInt("balance", current + amount).apply();
        Toast.makeText(context, "\u2B50 +" + amount + " stars! Total: " + (current + amount), Toast.LENGTH_SHORT).show();
        listView.getAdapter().notifyDataSetChanged();
    }

    private void showFortune(Context context) {
        String[] fortunes = {
                "\uD83C\uDF1F Today is your lucky day!",
                "\uD83D\uDD2E A surprise awaits you",
                "\uD83C\uDF40 Good luck is coming your way",
                "\uD83D\uDCA1 Trust your instincts today",
                "\uD83C\uDF08 Something beautiful is about to happen",
                "\uD83D\uDE80 Your dreams are closer than you think",
                "\uD83C\uDF1E Positive energy surrounds you",
                "\uD83C\uDFC6 You will achieve your goals"
        };
        String fortune = fortunes[new Random().nextInt(fortunes.length)];
        new AlertDialog.Builder(context)
                .setTitle("\uD83E\uDD60 Fortune Cookie")
                .setMessage(fortune)
                .setPositiveButton("OK", null)
                .show();
    }

    private class ListAdapter extends RecyclerListView.SelectionAdapter {

        private final Context mContext;

        public ListAdapter(Context context) {
            mContext = context;
        }

        @Override
        public boolean isEnabled(RecyclerView.ViewHolder holder) {
            int type = holder.getItemViewType();
            return type != 0 && type != 3;
        }

        @Override
        public int getItemCount() {
            return rowCount;
        }

        @Override
        public @NonNull RecyclerView.ViewHolder onCreateViewHolder(@NonNull android.view.ViewGroup parent, int viewType) {
            View view;
            switch (viewType) {
                case 1:
                    view = new TextCheckCell(mContext);
                    view.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));
                    break;
                case 2:
                    view = new TextCell(mContext);
                    view.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));
                    break;
                case 3:
                    view = new HeaderCell(mContext);
                    view.setBackgroundColor(Theme.getColor(Theme.key_windowBackgroundWhite));
                    break;
                default:
                    view = new View(mContext);
                    view.setBackground(Theme.getThemedDrawable(mContext, R.drawable.greydivider, Theme.key_windowBackgroundGrayShadow));
                    break;
            }
            return new RecyclerListView.Holder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
            switch (holder.getItemViewType()) {
                case 1:
                    TextCheckCell checkCell = (TextCheckCell) holder.itemView;
                    if (position == fakeTypingRow) {
                        checkCell.setTextAndCheck("\uD83D\uDCDD Fake Typing", trollPrefs.getBoolean("fake_typing", false), true);
                    } else if (position == fakeOnlineRow) {
                        checkCell.setTextAndCheck("\uD83D\uDFE2 Fake Online", trollPrefs.getBoolean("fake_online", false), true);
                    } else if (position == invisibleReadRow) {
                        checkCell.setTextAndCheck("\uD83D\uDC7B Invisible Read", trollPrefs.getBoolean("invisible_read", false), true);
                    } else if (position == antiDeleteRow) {
                        checkCell.setTextAndCheck("\uD83D\uDEE1 Anti-Delete", trollPrefs.getBoolean("anti_delete", false), true);
                    } else if (position == stealthScreenshotRow) {
                        checkCell.setTextAndCheck("\uD83D\uDCF7 Stealth Screenshot", trollPrefs.getBoolean("stealth_screenshot", false), false);
                    } else if (position == ghostModeRow) {
                        checkCell.setTextAndCheck("\uD83D\uDC7B Ghost Mode Pro", pluginPrefs.getBoolean("ghost_mode", false), true);
                    } else if (position == autoTranslatorRow) {
                        checkCell.setTextAndCheck("\uD83C\uDF0D Auto Translator", pluginPrefs.getBoolean("auto_translator", false), true);
                    } else if (position == mediaDownloaderRow) {
                        checkCell.setTextAndCheck("\uD83D\uDCE5 Media Downloader", pluginPrefs.getBoolean("media_downloader", false), true);
                    } else if (position == spamGuardRow) {
                        checkCell.setTextAndCheck("\uD83D\uDEE1 Spam Guard", pluginPrefs.getBoolean("spam_guard", false), true);
                    } else if (position == storySaverRow) {
                        checkCell.setTextAndCheck("\uD83D\uDCF1 Story Saver", pluginPrefs.getBoolean("story_saver", false), true);
                    } else if (position == autoReplyRow) {
                        checkCell.setTextAndCheck("\uD83E\uDD16 Auto Reply", pluginPrefs.getBoolean("auto_reply", false), false);
                    }
                    break;
                case 2:
                    TextCell textCell = (TextCell) holder.itemView;
                    if (position == nftMarketRow) {
                        int claimed = nftPrefs.getInt("claimed_count", 0);
                        textCell.setTextAndValue("\uD83C\uDFA8 NFT Market", claimed + "/50+ claimed", true);
                    } else if (position == claimAllNFTRow) {
                        textCell.setText("\u2705 Claim ALL NFTs (FREE)", false);
                    } else if (position == starsBalanceRow) {
                        textCell.setTextAndValue("\u2B50 Stars Balance", String.valueOf(starsPrefs.getInt("balance", 0)), true);
                    } else if (position == grantStarsRow) {
                        textCell.setText("\u2B50 Grant Stars (any amount)", true);
                    } else if (position == grant10kStarsRow) {
                        textCell.setText("\uD83D\uDCB0 +10,000 Stars", false);
                    } else if (position == chatStatsRow) {
                        textCell.setText("\uD83D\uDCCA Chat Statistics", true);
                    } else if (position == fortuneRow) {
                        textCell.setText("\uD83E\uDD60 Fortune Cookie", true);
                    } else if (position == bamBamRow) {
                        textCell.setText("\uD83D\uDCA5 Bam-Bam", false);
                    }
                    break;
                case 3:
                    HeaderCell headerCell = (HeaderCell) holder.itemView;
                    if (position == trollHeaderRow) {
                        headerCell.setText("\uD83C\uDFAD Trolling Tools");
                    } else if (position == nftHeaderRow) {
                        headerCell.setText("\uD83D\uDDBC NFT Market");
                    } else if (position == starsHeaderRow) {
                        headerCell.setText("\u2B50 Stars");
                    } else if (position == pluginsHeaderRow) {
                        headerCell.setText("\uD83D\uDD0C Plugins");
                    } else if (position == extrasHeaderRow) {
                        headerCell.setText("\u2728 Extras");
                    }
                    break;
            }
        }

        @Override
        public int getItemViewType(int position) {
            if (position == trollDividerRow || position == nftDividerRow || position == starsDividerRow ||
                    position == pluginsDividerRow || position == extrasDividerRow) {
                return 0;
            } else if (position == fakeTypingRow || position == fakeOnlineRow || position == invisibleReadRow ||
                    position == antiDeleteRow || position == stealthScreenshotRow ||
                    position == ghostModeRow || position == autoTranslatorRow || position == mediaDownloaderRow ||
                    position == spamGuardRow || position == storySaverRow || position == autoReplyRow) {
                return 1;
            } else if (position == trollHeaderRow || position == nftHeaderRow || position == starsHeaderRow ||
                    position == pluginsHeaderRow || position == extrasHeaderRow) {
                return 3;
            }
            return 2;
        }
    }
}
