package com.hastashilpa.artisan.ui;

public class DesignItem {
    public final int id;
    public final String name;
    public final String material;
    public final int width;
    public final int height;
    public final int depth;

    public DesignItem(int id, String name, String material, int width, int height, int depth) {
        this.id = id;
        this.name = name;
        this.material = material;
        this.width = width;
        this.height = height;
        this.depth = depth;
    }
}
