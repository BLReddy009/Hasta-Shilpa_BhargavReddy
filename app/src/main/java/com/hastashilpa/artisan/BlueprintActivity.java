package com.hastashilpa.artisan;

import android.content.ContentValues;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.github.chrisbanes.photoview.PhotoView;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.snackbar.Snackbar;
import com.hastashilpa.artisan.ui.DesignItem;
import com.hastashilpa.artisan.ui.SampleDesigns;
import com.hastashilpa.artisan.ui.TextAdapter;

import java.io.OutputStream;
import java.util.Arrays;

public class BlueprintActivity extends AppCompatActivity {
    public static final String EXTRA_PRODUCT_NAME = "product_name";
    public static final String EXTRA_PRODUCT_ID = "product_id";
    public static final String EXTRA_MATERIAL = "material";
    public static final String EXTRA_WIDTH_CM = "width_cm";
    public static final String EXTRA_HEIGHT_CM = "height_cm";
    public static final String EXTRA_DEPTH_CM = "depth_cm";

    private Bitmap blueprintBitmap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_blueprint);

        String productName = getIntent() == null ? null : getIntent().getStringExtra(EXTRA_PRODUCT_NAME);
        int productId = getIntent() == null ? 1 : getIntent().getIntExtra(EXTRA_PRODUCT_ID, 1);
        DesignItem design = SampleDesigns.find(productId, productName);
        if (getIntent() != null && getIntent().hasExtra(EXTRA_WIDTH_CM)) {
            design = new DesignItem(productId,
                    productName == null ? design.name : productName,
                    getIntent().getStringExtra(EXTRA_MATERIAL) == null ? design.material : getIntent().getStringExtra(EXTRA_MATERIAL),
                    getIntent().getIntExtra(EXTRA_WIDTH_CM, design.width),
                    getIntent().getIntExtra(EXTRA_HEIGHT_CM, design.height),
                    getIntent().getIntExtra(EXTRA_DEPTH_CM, design.depth));
        }

        MaterialToolbar toolbar = findViewById(R.id.blueprintToolbar);
        toolbar.setTitle(design.name);
        toolbar.setNavigationIcon(androidx.appcompat.R.drawable.abc_ic_ab_back_material);
        toolbar.setNavigationOnClickListener(v -> finish());

        blueprintBitmap = BlueprintView.createBitmap(design);
        PhotoView photoView = findViewById(R.id.photoView);
        photoView.setImageBitmap(blueprintBitmap);

        findViewById(R.id.zoomIn).setOnClickListener(v -> photoView.setScale(Math.min(photoView.getScale() + 0.35f, 4f), true));
        findViewById(R.id.zoomOut).setOnClickListener(v -> photoView.setScale(Math.max(photoView.getScale() - 0.35f, 1f), true));

        TextView dimensions = findViewById(R.id.dimensionsText);
        dimensions.setText("Dimensions: " + design.width + "cm x " + design.height + "cm x " + design.depth + "cm");

        RecyclerView materials = findViewById(R.id.materialsRecycler);
        materials.setLayoutManager(new LinearLayoutManager(this));
        materials.setAdapter(new TextAdapter(Arrays.asList(
                design.material + " frame: " + Math.max(2, design.width / 12) + " seasoned pieces",
                "Cane strips: " + Math.max(8, design.width + design.depth) + " woven braces",
                "Natural resin finish and cotton binding"
        )));

        findViewById(R.id.downloadButton).setOnClickListener(this::saveBlueprint);
    }

    private void saveBlueprint(View anchor) {
        try {
            ContentValues values = new ContentValues();
            values.put(MediaStore.Images.Media.DISPLAY_NAME, "hasta_shilpa_blueprint_" + System.currentTimeMillis() + ".png");
            values.put(MediaStore.Images.Media.MIME_TYPE, "image/png");
            values.put(MediaStore.Images.Media.RELATIVE_PATH, "Pictures/Hasta-Shilpa");
            Uri uri = getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
            if (uri == null) {
                Snackbar.make(anchor, "Could not create gallery image", Snackbar.LENGTH_LONG).show();
                return;
            }
            try (OutputStream stream = getContentResolver().openOutputStream(uri)) {
                if (stream == null || !blueprintBitmap.compress(Bitmap.CompressFormat.PNG, 100, stream)) {
                    Snackbar.make(anchor, "Could not save blueprint", Snackbar.LENGTH_LONG).show();
                    return;
                }
            }
            Snackbar.make(anchor, "Blueprint saved to Gallery", Snackbar.LENGTH_LONG).show();
        } catch (Exception ex) {
            Snackbar.make(anchor, "Save failed: " + ex.getMessage(), Snackbar.LENGTH_LONG).show();
        }
    }

    public static class BlueprintView {
        private BlueprintView() {
        }

        public static Bitmap createBitmap(DesignItem item) {
            Bitmap bitmap = Bitmap.createBitmap(1200, 850, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmap);
            canvas.drawColor(Color.WHITE);

            Paint title = new Paint(Paint.ANTI_ALIAS_FLAG);
            title.setColor(Color.rgb(27, 107, 58));
            title.setTextSize(46f);
            title.setFakeBoldText(true);
            canvas.drawText(item.name + " Blueprint", 80, 80, title);

            Paint line = new Paint(Paint.ANTI_ALIAS_FLAG);
            line.setColor(Color.rgb(33, 33, 33));
            line.setStrokeWidth(5f);
            line.setStyle(Paint.Style.STROKE);

            Paint grain = new Paint(Paint.ANTI_ALIAS_FLAG);
            grain.setColor(Color.rgb(130, 94, 48));
            grain.setStrokeWidth(2f);

            Paint dashed = new Paint(Paint.ANTI_ALIAS_FLAG);
            dashed.setColor(Color.rgb(27, 107, 58));
            dashed.setStrokeWidth(3f);
            dashed.setStyle(Paint.Style.STROKE);
            dashed.setPathEffect(new DashPathEffect(new float[]{18, 12}, 0));

            float left = 180, top = 170, right = 950, bottom = 560;
            canvas.drawRect(left, top, right, bottom, line);
            canvas.drawLine(left + 90, top, left + 90, bottom, dashed);
            canvas.drawLine(right - 90, top, right - 90, bottom, dashed);
            canvas.drawLine(left, top + 120, right, top + 120, dashed);
            canvas.drawLine(left, bottom - 120, right, bottom - 120, dashed);

            for (int i = 0; i < 26; i++) {
                float y = top + 18 + i * 14;
                canvas.drawLine(left + 18, y, right - 18, y + (i % 2 == 0 ? 8 : -8), grain);
            }

            drawArrow(canvas, left, bottom + 70, right, bottom + 70, item.width + " cm");
            drawArrow(canvas, right + 70, top, right + 70, bottom, item.height + " cm");
            drawArrow(canvas, left + 80, top - 50, left + 260, top - 120, item.depth + " cm depth");

            Paint label = new Paint(Paint.ANTI_ALIAS_FLAG);
            label.setColor(Color.rgb(27, 107, 58));
            label.setTextSize(30f);
            canvas.drawText("Dashed lines: internal cane/bamboo support ribs", 80, 700, label);
            canvas.drawText("Grain lines show recommended split direction", 80, 750, label);
            return bitmap;
        }

        private static void drawArrow(Canvas canvas, float x1, float y1, float x2, float y2, String text) {
            Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
            paint.setColor(Color.rgb(244, 162, 35));
            paint.setStrokeWidth(5f);
            paint.setStyle(Paint.Style.STROKE);
            canvas.drawLine(x1, y1, x2, y2, paint);
            float angle = (float) Math.atan2(y2 - y1, x2 - x1);
            drawHead(canvas, paint, x1, y1, angle + (float) Math.PI);
            drawHead(canvas, paint, x2, y2, angle);
            Paint textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
            textPaint.setColor(Color.rgb(33, 33, 33));
            textPaint.setTextSize(30f);
            canvas.drawText(text, (x1 + x2) / 2f - 65, (y1 + y2) / 2f - 12, textPaint);
        }

        private static void drawHead(Canvas canvas, Paint paint, float x, float y, float angle) {
            float len = 24f;
            canvas.drawLine(x, y, x - len * (float) Math.cos(angle - 0.5f), y - len * (float) Math.sin(angle - 0.5f), paint);
            canvas.drawLine(x, y, x - len * (float) Math.cos(angle + 0.5f), y - len * (float) Math.sin(angle + 0.5f), paint);
        }
    }
}
