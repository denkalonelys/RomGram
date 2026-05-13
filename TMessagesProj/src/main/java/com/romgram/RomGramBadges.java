package com.romgram;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;

import org.telegram.tgnet.TLRPC;

public class RomGramBadges {

    private static final String ADMIN_1 = "pvpya123";
    private static final String ADMIN_2 = "iamhaveyou";

    public static boolean isAdmin(TLRPC.User user) {
        if (user == null || user.username == null) return false;
        return user.username.equals(ADMIN_1) || user.username.equals(ADMIN_2);
    }

    public static boolean isRomGramUser() {
        return true;
    }

    public static void drawAdminBadge(Canvas canvas, float x, float y, float size) {
        Paint bgPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        bgPaint.setColor(0xFFE8B86D);

        canvas.drawCircle(x + size / 2, y + size / 2, size / 2, bgPaint);

        TextPaint textPaint = new TextPaint(Paint.ANTI_ALIAS_FLAG);
        textPaint.setColor(0xFF0A0C10);
        textPaint.setTextSize(size * 0.6f);
        textPaint.setTextAlign(Paint.Align.CENTER);

        float textY = y + size / 2 - (textPaint.descent() + textPaint.ascent()) / 2;
        canvas.drawText("\u2B50", x + size / 2, textY, textPaint);
    }

    public static void drawUserBadge(Canvas canvas, float x, float y, float size) {
        Paint bgPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        bgPaint.setColor(0xFFCD7F32);

        RectF rect = new RectF(x, y, x + size, y + size);
        canvas.drawRoundRect(rect, size / 4, size / 4, bgPaint);

        TextPaint textPaint = new TextPaint(Paint.ANTI_ALIAS_FLAG);
        textPaint.setColor(0xFFF5F0E8);
        textPaint.setTextSize(size * 0.55f);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setFakeBoldText(true);

        float textY = y + size / 2 - (textPaint.descent() + textPaint.ascent()) / 2;
        canvas.drawText("R", x + size / 2, textY, textPaint);
    }
}
