package com.hastashilpa.artisan.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.Delete;

import java.util.List;

@Dao
public interface MarketplaceDao {
    @Insert
    void insert(MarketplaceItem item);

    @Update
    void update(MarketplaceItem item);

    @Delete
    void delete(MarketplaceItem item);

    @Query("SELECT * FROM marketplace_items ORDER BY createdAt DESC")
    LiveData<List<MarketplaceItem>> getAllItems();

    @Query("SELECT * FROM marketplace_items WHERE sold = :sold ORDER BY createdAt DESC")
    LiveData<List<MarketplaceItem>> getItemsBySoldState(boolean sold);

    @Query("SELECT COUNT(*) FROM marketplace_items")
    int countBlocking();
}
