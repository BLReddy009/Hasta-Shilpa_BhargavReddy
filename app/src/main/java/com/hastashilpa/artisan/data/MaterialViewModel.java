package com.hastashilpa.artisan.data;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

public class MaterialViewModel extends AndroidViewModel {
    private final MaterialRepository repository;

    public MaterialViewModel(@NonNull Application application) {
        super(application);
        repository = new MaterialRepository(application);
    }

    public LiveData<List<MaterialEntry>> getAllEntries() {
        return repository.getAllEntries();
    }

    public LiveData<Integer> getPolesThisWeek() {
        return repository.getPolesThisWeek();
    }

    public LiveData<Double> getHoursThisWeek() {
        return repository.getHoursThisWeek();
    }

    public void insert(MaterialEntry entry) {
        repository.insert(entry);
    }

    public void delete(MaterialEntry entry) {
        repository.delete(entry);
    }
}
