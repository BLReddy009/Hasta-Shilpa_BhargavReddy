package com.hastashilpa.artisan.util;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;

import com.hastashilpa.artisan.data.MarketplaceItem;

public final class ProductArtGenerator {
    private ProductArtGenerator() {
    }

    public static Bitmap create(MarketplaceItem item, int width, int height) {
        Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        canvas.drawColor(Color.rgb(250, 250, 247));

        paint.setColor(Color.rgb(232, 241, 234));
        canvas.drawRoundRect(new RectF(18, 18, width - 18, height - 18), 26, 26, paint);

        boolean cane = item.material != null && item.material.toLowerCase().contains("cane");
        paint.setStrokeWidth(10f);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(cane ? Color.rgb(174, 126, 62) : Color.rgb(27, 107, 58));

        String name = item.name == null ? "" : item.name.toLowerCase();
        float cx = width / 2f;
        float cy = height / 2f + 6;
        if (name.contains("basket") || name.contains("storage")) {
            canvas.drawRoundRect(new RectF(cx - 92, cy - 42, cx + 92, cy + 62), 28, 28, paint);
            for (int i = -70; i <= 70; i += 28) canvas.drawLine(cx + i, cy - 35, cx + i + 18, cy + 54, paint);
            for (int i = -24; i <= 42; i += 28) canvas.drawLine(cx - 80, cy + i, cx + 80, cy + i, paint);
        } else if (name.contains("lamp")) {
            canvas.drawLine(cx, cy + 74, cx, cy - 8, paint);
            canvas.drawRoundRect(new RectF(cx - 82, cy - 86, cx + 82, cy - 6), 20, 20, paint);
            paint.setColor(Color.rgb(244, 162, 35));
            canvas.drawCircle(cx, cy - 42, 22, paint);
        } else if (name.contains("shelf") || name.contains("rack")) {
            for (int i = -64; i <= 64; i += 64) canvas.drawLine(cx - 94, cy + i, cx + 94, cy + i, paint);
            canvas.drawLine(cx - 94, cy - 80, cx - 94, cy + 80, paint);
            canvas.drawLine(cx + 94, cy - 80, cx + 94, cy + 80, paint);
        } else {
            canvas.drawRoundRect(new RectF(cx - 96, cy - 32, cx + 96, cy + 22), 16, 16, paint);
            canvas.drawLine(cx - 70, cy + 22, cx - 112, cy + 88, paint);
            canvas.drawLine(cx + 70, cy + 22, cx + 112, cy + 88, paint);
        }

        paint.setStyle(Paint.Style.FILL);
        paint.setColor(Color.rgb(33, 33, 33));
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTextSize(28f);
        String title = item.name == null || item.name.isEmpty() ? "Product" : item.name;
        canvas.drawText(title.length() > 22 ? title.substring(0, 22) : title, cx, height - 28, paint);
        return bitmap;
    }
}
