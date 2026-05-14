package com.hastashilpa.artisan.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.provider.MediaStore;
import android.widget.ImageView;

import com.hastashilpa.artisan.data.MarketplaceItem;

public final class ProductImageLoader {
    private ProductImageLoader() {
    }

    public static void load(ImageView imageView, MarketplaceItem item, int width, int height) {
        imageView.setImageDrawable(null);
        String imageUri = item.imageUri == null ? "" : item.imageUri.trim();
        if (!imageUri.isEmpty()) {
            try {
                Context context = imageView.getContext();
                Bitmap bitmap = MediaStore.Images.Media.getBitmap(context.getContentResolver(), Uri.parse(imageUri));
                imageView.setImageBitmap(bitmap);
                return;
            } catch (Exception ignored) {
                // Fall through to generated product art when the selected image cannot be decoded.
            }
        }
        imageView.setImageBitmap(ProductArtGenerator.create(item, width, height));
    }
}
