package com.hastashilpa.artisan.data;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "marketplace_items")
public class MarketplaceItem {
    @PrimaryKey(autoGenerate = true)
    public long id;
    public String name;
    public String description;
    public double price;
    public boolean sold;
    public long createdAt;
    public String imageUri;
    public String material;
    public int widthCm;
    public int heightCm;
    public int depthCm;

    @Ignore
    public MarketplaceItem(String name, String description, double price, boolean sold, long createdAt) {
        this(name, description, price, sold, createdAt, "", "Bamboo", 30, 15, 10);
    }

    @Ignore
    public MarketplaceItem(String name, String description, double price, boolean sold, long createdAt, String imageUri) {
        this(name, description, price, sold, createdAt, imageUri, "Bamboo", 30, 15, 10);
    }

    public MarketplaceItem(String name, String description, double price, boolean sold, long createdAt, String imageUri, String material, int widthCm, int heightCm, int depthCm) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.sold = sold;
        this.createdAt = createdAt;
        this.imageUri = imageUri;
        this.material = material;
        this.widthCm = widthCm;
        this.heightCm = heightCm;
        this.depthCm = depthCm;
    }
}
