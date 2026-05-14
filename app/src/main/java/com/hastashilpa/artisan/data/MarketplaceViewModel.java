package com.hastashilpa.artisan.data;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

public class MarketplaceViewModel extends AndroidViewModel {
    private final MarketplaceRepository repository;

    public MarketplaceViewModel(@NonNull Application application) {
        super(application);
        repository = new MarketplaceRepository(application);
    }

    public LiveData<List<MarketplaceItem>> getAllItems() {
        return repository.getAllItems();
    }

    public LiveData<List<MarketplaceItem>> getItemsBySoldState(boolean sold) {
        return repository.getItemsBySoldState(sold);
    }

    public void insert(MarketplaceItem item) {
        repository.insert(item);
    }

    public void update(MarketplaceItem item) {
        repository.update(item);
    }

    public void delete(MarketplaceItem item) {
        repository.delete(item);
    }
}
