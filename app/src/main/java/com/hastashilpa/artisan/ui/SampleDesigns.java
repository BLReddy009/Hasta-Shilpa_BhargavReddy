package com.hastashilpa.artisan.ui;

import java.util.Arrays;
import java.util.List;

public final class SampleDesigns {
    private SampleDesigns() {
    }

    public static List<DesignItem> all() {
        return Arrays.asList(
                new DesignItem(1, "Bamboo Laptop Stand", "Bamboo", 30, 15, 10),
                new DesignItem(2, "Modern Lamp Shade", "Bamboo", 22, 28, 22),
                new DesignItem(3, "Woven Magazine Rack", "Cane", 34, 26, 16),
                new DesignItem(4, "Cane Bookshelf", "Cane", 60, 90, 25),
                new DesignItem(5, "Bamboo Phone Holder", "Bamboo", 12, 9, 8),
                new DesignItem(6, "Cane Storage Basket", "Cane", 38, 24, 28)
        );
    }

    public static DesignItem find(int id, String fallbackName) {
        for (DesignItem item : all()) {
            if (item.id == id) {
                return item;
            }
        }
        return new DesignItem(id, fallbackName == null ? "Bamboo Product" : fallbackName, "Bamboo", 30, 15, 10);
    }
}
