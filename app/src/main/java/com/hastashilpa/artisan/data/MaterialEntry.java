package com.hastashilpa.artisan.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "material_entries")
public class MaterialEntry {
    @PrimaryKey(autoGenerate = true)
    public long id;
    public String productName;
    public int bambooPoles;
    public int caneStrips;
    public double hoursWorked;
    public long dateAdded;
    public String batchNote;

    public MaterialEntry(String productName, int bambooPoles, int caneStrips, double hoursWorked, long dateAdded, String batchNote) {
        this.productName = productName;
        this.bambooPoles = bambooPoles;
        this.caneStrips = caneStrips;
        this.hoursWorked = hoursWorked;
        this.dateAdded = dateAdded;
        this.batchNote = batchNote;
    }
}
