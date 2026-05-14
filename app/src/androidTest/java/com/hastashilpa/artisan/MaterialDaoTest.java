package com.hastashilpa.artisan;

import static org.junit.Assert.assertEquals;

import android.content.Context;

import androidx.room.Room;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.hastashilpa.artisan.data.AppDatabase;
import com.hastashilpa.artisan.data.MaterialDao;
import com.hastashilpa.artisan.data.MaterialEntry;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class MaterialDaoTest {
    private AppDatabase database;
    private MaterialDao dao;

    @Before
    public void setUp() {
        Context context = ApplicationProvider.getApplicationContext();
        database = Room.inMemoryDatabaseBuilder(context, AppDatabase.class).allowMainThreadQueries().build();
        dao = database.materialDao();
    }

    @After
    public void tearDown() {
        database.close();
    }

    @Test
    public void insertAndReadMaterialEntry() {
        dao.insert(new MaterialEntry("Test Stand", 2, 10, 3.5, System.currentTimeMillis(), "Trial batch"));

        assertEquals(1, dao.getAllEntriesBlocking().size());
        assertEquals("Test Stand", dao.getAllEntriesBlocking().get(0).productName);
    }
}
