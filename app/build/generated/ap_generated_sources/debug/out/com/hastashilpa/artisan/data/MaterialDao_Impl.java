package com.hastashilpa.artisan.data;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Double;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class MaterialDao_Impl implements MaterialDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<MaterialEntry> __insertionAdapterOfMaterialEntry;

  private final EntityDeletionOrUpdateAdapter<MaterialEntry> __deletionAdapterOfMaterialEntry;

  public MaterialDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfMaterialEntry = new EntityInsertionAdapter<MaterialEntry>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `material_entries` (`id`,`productName`,`bambooPoles`,`caneStrips`,`hoursWorked`,`dateAdded`,`batchNote`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final MaterialEntry entity) {
        statement.bindLong(1, entity.id);
        if (entity.productName == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.productName);
        }
        statement.bindLong(3, entity.bambooPoles);
        statement.bindLong(4, entity.caneStrips);
        statement.bindDouble(5, entity.hoursWorked);
        statement.bindLong(6, entity.dateAdded);
        if (entity.batchNote == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.batchNote);
        }
      }
    };
    this.__deletionAdapterOfMaterialEntry = new EntityDeletionOrUpdateAdapter<MaterialEntry>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `material_entries` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final MaterialEntry entity) {
        statement.bindLong(1, entity.id);
      }
    };
  }

  @Override
  public void insert(final MaterialEntry entry) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfMaterialEntry.insert(entry);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void delete(final MaterialEntry entry) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfMaterialEntry.handle(entry);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public LiveData<List<MaterialEntry>> getAllEntries() {
    final String _sql = "SELECT * FROM material_entries ORDER BY dateAdded DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"material_entries"}, false, new Callable<List<MaterialEntry>>() {
      @Override
      @Nullable
      public List<MaterialEntry> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
          final int _cursorIndexOfBambooPoles = CursorUtil.getColumnIndexOrThrow(_cursor, "bambooPoles");
          final int _cursorIndexOfCaneStrips = CursorUtil.getColumnIndexOrThrow(_cursor, "caneStrips");
          final int _cursorIndexOfHoursWorked = CursorUtil.getColumnIndexOrThrow(_cursor, "hoursWorked");
          final int _cursorIndexOfDateAdded = CursorUtil.getColumnIndexOrThrow(_cursor, "dateAdded");
          final int _cursorIndexOfBatchNote = CursorUtil.getColumnIndexOrThrow(_cursor, "batchNote");
          final List<MaterialEntry> _result = new ArrayList<MaterialEntry>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final MaterialEntry _item;
            final String _tmpProductName;
            if (_cursor.isNull(_cursorIndexOfProductName)) {
              _tmpProductName = null;
            } else {
              _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
            }
            final int _tmpBambooPoles;
            _tmpBambooPoles = _cursor.getInt(_cursorIndexOfBambooPoles);
            final int _tmpCaneStrips;
            _tmpCaneStrips = _cursor.getInt(_cursorIndexOfCaneStrips);
            final double _tmpHoursWorked;
            _tmpHoursWorked = _cursor.getDouble(_cursorIndexOfHoursWorked);
            final long _tmpDateAdded;
            _tmpDateAdded = _cursor.getLong(_cursorIndexOfDateAdded);
            final String _tmpBatchNote;
            if (_cursor.isNull(_cursorIndexOfBatchNote)) {
              _tmpBatchNote = null;
            } else {
              _tmpBatchNote = _cursor.getString(_cursorIndexOfBatchNote);
            }
            _item = new MaterialEntry(_tmpProductName,_tmpBambooPoles,_tmpCaneStrips,_tmpHoursWorked,_tmpDateAdded,_tmpBatchNote);
            _item.id = _cursor.getLong(_cursorIndexOfId);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public List<MaterialEntry> getAllEntriesBlocking() {
    final String _sql = "SELECT * FROM material_entries ORDER BY dateAdded DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
      final int _cursorIndexOfBambooPoles = CursorUtil.getColumnIndexOrThrow(_cursor, "bambooPoles");
      final int _cursorIndexOfCaneStrips = CursorUtil.getColumnIndexOrThrow(_cursor, "caneStrips");
      final int _cursorIndexOfHoursWorked = CursorUtil.getColumnIndexOrThrow(_cursor, "hoursWorked");
      final int _cursorIndexOfDateAdded = CursorUtil.getColumnIndexOrThrow(_cursor, "dateAdded");
      final int _cursorIndexOfBatchNote = CursorUtil.getColumnIndexOrThrow(_cursor, "batchNote");
      final List<MaterialEntry> _result = new ArrayList<MaterialEntry>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final MaterialEntry _item;
        final String _tmpProductName;
        if (_cursor.isNull(_cursorIndexOfProductName)) {
          _tmpProductName = null;
        } else {
          _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
        }
        final int _tmpBambooPoles;
        _tmpBambooPoles = _cursor.getInt(_cursorIndexOfBambooPoles);
        final int _tmpCaneStrips;
        _tmpCaneStrips = _cursor.getInt(_cursorIndexOfCaneStrips);
        final double _tmpHoursWorked;
        _tmpHoursWorked = _cursor.getDouble(_cursorIndexOfHoursWorked);
        final long _tmpDateAdded;
        _tmpDateAdded = _cursor.getLong(_cursorIndexOfDateAdded);
        final String _tmpBatchNote;
        if (_cursor.isNull(_cursorIndexOfBatchNote)) {
          _tmpBatchNote = null;
        } else {
          _tmpBatchNote = _cursor.getString(_cursorIndexOfBatchNote);
        }
        _item = new MaterialEntry(_tmpProductName,_tmpBambooPoles,_tmpCaneStrips,_tmpHoursWorked,_tmpDateAdded,_tmpBatchNote);
        _item.id = _cursor.getLong(_cursorIndexOfId);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public LiveData<Integer> getPolesUsedSince(final long start) {
    final String _sql = "SELECT COALESCE(SUM(bambooPoles), 0) FROM material_entries WHERE dateAdded >= ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, start);
    return __db.getInvalidationTracker().createLiveData(new String[] {"material_entries"}, false, new Callable<Integer>() {
      @Override
      @Nullable
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<Double> getHoursSince(final long start) {
    final String _sql = "SELECT COALESCE(SUM(hoursWorked), 0) FROM material_entries WHERE dateAdded >= ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, start);
    return __db.getInvalidationTracker().createLiveData(new String[] {"material_entries"}, false, new Callable<Double>() {
      @Override
      @Nullable
      public Double call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Double _result;
          if (_cursor.moveToFirst()) {
            final Double _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getDouble(0);
            }
            _result = _tmp;
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
