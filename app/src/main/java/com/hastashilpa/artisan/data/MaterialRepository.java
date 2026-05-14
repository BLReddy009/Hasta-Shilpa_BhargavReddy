package com.hastashilpa.artisan.data;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.Calendar;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MaterialRepository {
    private final MaterialDao dao;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    public MaterialRepository(Application application) {
        dao = AppDatabase.getInstance(application).materialDao();
    }

    public LiveData<List<MaterialEntry>> getAllEntries() {
        return dao.getAllEntries();
    }

    public LiveData<Integer> getPolesThisWeek() {
        return dao.getPolesUsedSince(startOfWeekMillis());
    }

    public LiveData<Double> getHoursThisWeek() {
        return dao.getHoursSince(startOfWeekMillis());
    }

    public void insert(MaterialEntry entry) {
        executor.execute(() -> dao.insert(entry));
    }

    public void delete(MaterialEntry entry) {
        executor.execute(() -> dao.delete(entry));
    }

    private long startOfWeekMillis() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.DAY_OF_WEEK, calendar.getFirstDayOfWeek());
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTimeInMillis();
    }
}
