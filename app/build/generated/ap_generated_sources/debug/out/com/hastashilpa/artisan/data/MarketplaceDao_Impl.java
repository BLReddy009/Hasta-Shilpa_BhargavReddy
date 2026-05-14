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
import java.lang.Exception;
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
public final class MarketplaceDao_Impl implements MarketplaceDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<MarketplaceItem> __insertionAdapterOfMarketplaceItem;

  private final EntityDeletionOrUpdateAdapter<MarketplaceItem> __deletionAdapterOfMarketplaceItem;

  private final EntityDeletionOrUpdateAdapter<MarketplaceItem> __updateAdapterOfMarketplaceItem;

  public MarketplaceDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfMarketplaceItem = new EntityInsertionAdapter<MarketplaceItem>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `marketplace_items` (`id`,`name`,`description`,`price`,`sold`,`createdAt`,`imageUri`,`material`,`widthCm`,`heightCm`,`depthCm`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final MarketplaceItem entity) {
        statement.bindLong(1, entity.id);
        if (entity.name == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.name);
        }
        if (entity.description == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.description);
        }
        statement.bindDouble(4, entity.price);
        final int _tmp = entity.sold ? 1 : 0;
        statement.bindLong(5, _tmp);
        statement.bindLong(6, entity.createdAt);
        if (entity.imageUri == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.imageUri);
        }
        if (entity.material == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.material);
        }
        statement.bindLong(9, entity.widthCm);
        statement.bindLong(10, entity.heightCm);
        statement.bindLong(11, entity.depthCm);
      }
    };
    this.__deletionAdapterOfMarketplaceItem = new EntityDeletionOrUpdateAdapter<MarketplaceItem>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `marketplace_items` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final MarketplaceItem entity) {
        statement.bindLong(1, entity.id);
      }
    };
    this.__updateAdapterOfMarketplaceItem = new EntityDeletionOrUpdateAdapter<MarketplaceItem>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `marketplace_items` SET `id` = ?,`name` = ?,`description` = ?,`price` = ?,`sold` = ?,`createdAt` = ?,`imageUri` = ?,`material` = ?,`widthCm` = ?,`heightCm` = ?,`depthCm` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final MarketplaceItem entity) {
        statement.bindLong(1, entity.id);
        if (entity.name == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.name);
        }
        if (entity.description == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.description);
        }
        statement.bindDouble(4, entity.price);
        final int _tmp = entity.sold ? 1 : 0;
        statement.bindLong(5, _tmp);
        statement.bindLong(6, entity.createdAt);
        if (entity.imageUri == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.imageUri);
        }
        if (entity.material == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.material);
        }
        statement.bindLong(9, entity.widthCm);
        statement.bindLong(10, entity.heightCm);
        statement.bindLong(11, entity.depthCm);
        statement.bindLong(12, entity.id);
      }
    };
  }

  @Override
  public void insert(final MarketplaceItem item) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfMarketplaceItem.insert(item);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void delete(final MarketplaceItem item) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfMarketplaceItem.handle(item);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(final MarketplaceItem item) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfMarketplaceItem.handle(item);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public LiveData<List<MarketplaceItem>> getAllItems() {
    final String _sql = "SELECT * FROM marketplace_items ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"marketplace_items"}, false, new Callable<List<MarketplaceItem>>() {
      @Override
      @Nullable
      public List<MarketplaceItem> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "price");
          final int _cursorIndexOfSold = CursorUtil.getColumnIndexOrThrow(_cursor, "sold");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfImageUri = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUri");
          final int _cursorIndexOfMaterial = CursorUtil.getColumnIndexOrThrow(_cursor, "material");
          final int _cursorIndexOfWidthCm = CursorUtil.getColumnIndexOrThrow(_cursor, "widthCm");
          final int _cursorIndexOfHeightCm = CursorUtil.getColumnIndexOrThrow(_cursor, "heightCm");
          final int _cursorIndexOfDepthCm = CursorUtil.getColumnIndexOrThrow(_cursor, "depthCm");
          final List<MarketplaceItem> _result = new ArrayList<MarketplaceItem>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final MarketplaceItem _item;
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final double _tmpPrice;
            _tmpPrice = _cursor.getDouble(_cursorIndexOfPrice);
            final boolean _tmpSold;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfSold);
            _tmpSold = _tmp != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final String _tmpImageUri;
            if (_cursor.isNull(_cursorIndexOfImageUri)) {
              _tmpImageUri = null;
            } else {
              _tmpImageUri = _cursor.getString(_cursorIndexOfImageUri);
            }
            final String _tmpMaterial;
            if (_cursor.isNull(_cursorIndexOfMaterial)) {
              _tmpMaterial = null;
            } else {
              _tmpMaterial = _cursor.getString(_cursorIndexOfMaterial);
            }
            final int _tmpWidthCm;
            _tmpWidthCm = _cursor.getInt(_cursorIndexOfWidthCm);
            final int _tmpHeightCm;
            _tmpHeightCm = _cursor.getInt(_cursorIndexOfHeightCm);
            final int _tmpDepthCm;
            _tmpDepthCm = _cursor.getInt(_cursorIndexOfDepthCm);
            _item = new MarketplaceItem(_tmpName,_tmpDescription,_tmpPrice,_tmpSold,_tmpCreatedAt,_tmpImageUri,_tmpMaterial,_tmpWidthCm,_tmpHeightCm,_tmpDepthCm);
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
  public LiveData<List<MarketplaceItem>> getItemsBySoldState(final boolean sold) {
    final String _sql = "SELECT * FROM marketplace_items WHERE sold = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    final int _tmp = sold ? 1 : 0;
    _statement.bindLong(_argIndex, _tmp);
    return __db.getInvalidationTracker().createLiveData(new String[] {"marketplace_items"}, false, new Callable<List<MarketplaceItem>>() {
      @Override
      @Nullable
      public List<MarketplaceItem> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "price");
          final int _cursorIndexOfSold = CursorUtil.getColumnIndexOrThrow(_cursor, "sold");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfImageUri = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUri");
          final int _cursorIndexOfMaterial = CursorUtil.getColumnIndexOrThrow(_cursor, "material");
          final int _cursorIndexOfWidthCm = CursorUtil.getColumnIndexOrThrow(_cursor, "widthCm");
          final int _cursorIndexOfHeightCm = CursorUtil.getColumnIndexOrThrow(_cursor, "heightCm");
          final int _cursorIndexOfDepthCm = CursorUtil.getColumnIndexOrThrow(_cursor, "depthCm");
          final List<MarketplaceItem> _result = new ArrayList<MarketplaceItem>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final MarketplaceItem _item;
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final double _tmpPrice;
            _tmpPrice = _cursor.getDouble(_cursorIndexOfPrice);
            final boolean _tmpSold;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfSold);
            _tmpSold = _tmp_1 != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final String _tmpImageUri;
            if (_cursor.isNull(_cursorIndexOfImageUri)) {
              _tmpImageUri = null;
            } else {
              _tmpImageUri = _cursor.getString(_cursorIndexOfImageUri);
            }
            final String _tmpMaterial;
            if (_cursor.isNull(_cursorIndexOfMaterial)) {
              _tmpMaterial = null;
            } else {
              _tmpMaterial = _cursor.getString(_cursorIndexOfMaterial);
            }
            final int _tmpWidthCm;
            _tmpWidthCm = _cursor.getInt(_cursorIndexOfWidthCm);
            final int _tmpHeightCm;
            _tmpHeightCm = _cursor.getInt(_cursorIndexOfHeightCm);
            final int _tmpDepthCm;
            _tmpDepthCm = _cursor.getInt(_cursorIndexOfDepthCm);
            _item = new MarketplaceItem(_tmpName,_tmpDescription,_tmpPrice,_tmpSold,_tmpCreatedAt,_tmpImageUri,_tmpMaterial,_tmpWidthCm,_tmpHeightCm,_tmpDepthCm);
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
  public int countBlocking() {
    final String _sql = "SELECT COUNT(*) FROM marketplace_items";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _result;
      if (_cursor.moveToFirst()) {
        _result = _cursor.getInt(0);
      } else {
        _result = 0;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
