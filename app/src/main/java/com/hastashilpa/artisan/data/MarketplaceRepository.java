package com.hastashilpa.artisan.data;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MarketplaceRepository {
    private final MarketplaceDao dao;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    public MarketplaceRepository(Application application) {
        dao = AppDatabase.getInstance(application).marketplaceDao();
        executor.execute(() -> {
            if (dao.countBlocking() == 0) {
                long now = System.currentTimeMillis();
                dao.insert(new MarketplaceItem("Bamboo Laptop Stand", "Foldable desk stand with woven side braces", 1850, false, now));
                dao.insert(new MarketplaceItem("Cane Storage Basket", "Natural cane basket for home organization", 1350, false, now - 1));
                dao.insert(new MarketplaceItem("Modern Lamp Shade", "Warm amber shade with bamboo rib structure", 2100, true, now - 2));
            }
        });
    }

    public LiveData<List<MarketplaceItem>> getAllItems() {
        return dao.getAllItems();
    }

    public LiveData<List<MarketplaceItem>> getItemsBySoldState(boolean sold) {
        return dao.getItemsBySoldState(sold);
    }

    public void insert(MarketplaceItem item) {
        executor.execute(() -> dao.insert(item));
    }

    public void update(MarketplaceItem item) {
        executor.execute(() -> dao.update(item));
    }

    public void delete(MarketplaceItem item) {
        executor.execute(() -> dao.delete(item));
    }
}
