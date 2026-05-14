package com.hastashilpa.artisan.util;

import com.hastashilpa.artisan.data.MarketplaceItem;

import java.util.Locale;

public final class AiDesignAssistant {
    private AiDesignAssistant() {
    }

    public static MarketplaceItem enrich(MarketplaceItem item) {
        String name = item.name == null ? "" : item.name.toLowerCase(Locale.US);
        String description = item.description == null ? "" : item.description.toLowerCase(Locale.US);
        String text = name + " " + description;

        if (isBlank(item.material)) {
            item.material = text.contains("cane") || text.contains("woven") || text.contains("basket") || text.contains("rack") ? "Cane" : "Bamboo";
        }
        if (item.widthCm <= 0 || item.heightCm <= 0 || item.depthCm <= 0) {
            Dimensions dimensions = suggestDimensions(text);
            item.widthCm = dimensions.width;
            item.heightCm = dimensions.height;
            item.depthCm = dimensions.depth;
        }
        if (isBlank(item.description)) {
            item.description = "AI draft: " + item.material + " artisan product with a modern practical form.";
        }
        return item;
    }

    public static String priceAdvice(PriceCalculator.Result result, String productType) {
        String band = result.profitMargin >= 55 ? "healthy" : "tight";
        return "AI guidance: " + productType + " has a " + band + " margin. Keep the selling price near INR "
                + Math.round(result.suggestedPrice) + " and mention handmade finish, local material, and custom sizing.";
    }

    public static String imagePrompt(MarketplaceItem item) {
        return "AI concept image generated locally for " + item.name + ": " + item.material
                + " product, Western Ghats craft style, clean marketplace background.";
    }

    private static Dimensions suggestDimensions(String text) {
        if (text.contains("bookshelf") || text.contains("shelf")) {
            return new Dimensions(60, 90, 25);
        }
        if (text.contains("lamp")) {
            return new Dimensions(22, 28, 22);
        }
        if (text.contains("basket") || text.contains("storage")) {
            return new Dimensions(38, 24, 28);
        }
        if (text.contains("rack")) {
            return new Dimensions(34, 26, 16);
        }
        if (text.contains("phone")) {
            return new Dimensions(12, 9, 8);
        }
        if (text.contains("stand")) {
            return new Dimensions(30, 15, 10);
        }
        return new Dimensions(30, 20, 12);
    }

    private static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public static class Dimensions {
        public final int width;
        public final int height;
        public final int depth;

        Dimensions(int width, int height, int depth) {
            this.width = width;
            this.height = height;
            this.depth = depth;
        }
    }
}
