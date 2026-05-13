/*
 * RomGram Glass Panel - Glassmorphism effect helper
 * Provides iOS-like frosted glass panels on Android
 */

package com.romgram;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.view.View;

import org.telegram.messenger.AndroidUtilities;

public class GlassPanel {

    private static final int GLASS_BG = 0xCC1A1A1E;
    private static final int GLASS_BORDER = 0x33D4A017;
    private static final int GLASS_HIGHLIGHT = 0x0DFFFFFF;
    private static final float CORNER_RADIUS = AndroidUtilities.dp(16);

    private final Paint bgPaint;
    private final Paint borderPaint;
    private final Paint highlightPaint;
    private final Paint shadowPaint;
    private final RectF rect;
    private final Path path;

    public GlassPanel() {
        bgPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        bgPaint.setColor(GLASS_BG);

        borderPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        borderPaint.setStyle(Paint.Style.STROKE);
        borderPaint.setStrokeWidth(AndroidUtilities.dp(0.5f));
        borderPaint.setColor(GLASS_BORDER);

        highlightPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        highlightPaint.setColor(GLASS_HIGHLIGHT);

        shadowPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        shadowPaint.setColor(0x33000000);
        shadowPaint.setMaskFilter(new BlurMaskFilter(AndroidUtilities.dp(8), BlurMaskFilter.Blur.NORMAL));

        rect = new RectF();
        path = new Path();
    }

    /**
     * Draw a glass panel at the given coordinates
     */
    public void draw(Canvas canvas, float left, float top, float right, float bottom) {
        rect.set(left, top, right, bottom);

        // Shadow
        canvas.drawRoundRect(
            left + AndroidUtilities.dp(2),
            top + AndroidUtilities.dp(2),
            right + AndroidUtilities.dp(2),
            bottom + AndroidUtilities.dp(2),
            CORNER_RADIUS, CORNER_RADIUS, shadowPaint
        );

        // Background
        canvas.drawRoundRect(rect, CORNER_RADIUS, CORNER_RADIUS, bgPaint);

        // Top highlight (glass reflection)
        path.reset();
        path.addRoundRect(left, top, right, top + (bottom - top) * 0.4f,
            CORNER_RADIUS, CORNER_RADIUS, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(path);
        highlightPaint.setShader(new LinearGradient(
            left, top, left, top + (bottom - top) * 0.4f,
            GLASS_HIGHLIGHT, 0x00FFFFFF, Shader.TileMode.CLAMP
        ));
        canvas.drawRoundRect(rect, CORNER_RADIUS, CORNER_RADIUS, highlightPaint);
        canvas.restore();

        // Border
        canvas.drawRoundRect(rect, CORNER_RADIUS, CORNER_RADIUS, borderPaint);
    }

    /**
     * Draw glass panel with gold accent border
     */
    public void drawGold(Canvas canvas, float left, float top, float right, float bottom) {
        borderPaint.setColor(0x55D4A017);
        borderPaint.setStrokeWidth(AndroidUtilities.dp(1));
        draw(canvas, left, top, right, bottom);
        borderPaint.setColor(GLASS_BORDER);
        borderPaint.setStrokeWidth(AndroidUtilities.dp(0.5f));
    }

    /**
     * Set custom background alpha
     */
    public void setAlpha(int alpha) {
        bgPaint.setAlpha(alpha);
    }

    /**
     * Set custom corner radius
     */
    public static float getCornerRadius() {
        return CORNER_RADIUS;
    }
}
