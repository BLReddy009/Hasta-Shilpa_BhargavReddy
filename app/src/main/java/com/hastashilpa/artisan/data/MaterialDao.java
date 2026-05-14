package com.hastashilpa.artisan.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface MaterialDao {
    @Insert
    void insert(MaterialEntry entry);

    @Delete
    void delete(MaterialEntry entry);

    @Query("SELECT * FROM material_entries ORDER BY dateAdded DESC")
    LiveData<List<MaterialEntry>> getAllEntries();

    @Query("SELECT * FROM material_entries ORDER BY dateAdded DESC")
    List<MaterialEntry> getAllEntriesBlocking();

    @Query("SELECT COALESCE(SUM(bambooPoles), 0) FROM material_entries WHERE dateAdded >= :start")
    LiveData<Integer> getPolesUsedSince(long start);

    @Query("SELECT COALESCE(SUM(hoursWorked), 0) FROM material_entries WHERE dateAdded >= :start")
    LiveData<Double> getHoursSince(long start);
}
