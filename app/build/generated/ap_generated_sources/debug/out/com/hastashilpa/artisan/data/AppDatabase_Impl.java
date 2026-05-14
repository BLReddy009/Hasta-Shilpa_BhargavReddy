package com.hastashilpa.artisan.data;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile MaterialDao _materialDao;

  private volatile MarketplaceDao _marketplaceDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(3) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `material_entries` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `productName` TEXT, `bambooPoles` INTEGER NOT NULL, `caneStrips` INTEGER NOT NULL, `hoursWorked` REAL NOT NULL, `dateAdded` INTEGER NOT NULL, `batchNote` TEXT)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `marketplace_items` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT, `description` TEXT, `price` REAL NOT NULL, `sold` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `imageUri` TEXT, `material` TEXT, `widthCm` INTEGER NOT NULL, `heightCm` INTEGER NOT NULL, `depthCm` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '12853d02bbded9262e0ad88745fa3434')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `material_entries`");
        db.execSQL("DROP TABLE IF EXISTS `marketplace_items`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsMaterialEntries = new HashMap<String, TableInfo.Column>(7);
        _columnsMaterialEntries.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMaterialEntries.put("productName", new TableInfo.Column("productName", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMaterialEntries.put("bambooPoles", new TableInfo.Column("bambooPoles", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMaterialEntries.put("caneStrips", new TableInfo.Column("caneStrips", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMaterialEntries.put("hoursWorked", new TableInfo.Column("hoursWorked", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMaterialEntries.put("dateAdded", new TableInfo.Column("dateAdded", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMaterialEntries.put("batchNote", new TableInfo.Column("batchNote", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMaterialEntries = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesMaterialEntries = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoMaterialEntries = new TableInfo("material_entries", _columnsMaterialEntries, _foreignKeysMaterialEntries, _indicesMaterialEntries);
        final TableInfo _existingMaterialEntries = TableInfo.read(db, "material_entries");
        if (!_infoMaterialEntries.equals(_existingMaterialEntries)) {
          return new RoomOpenHelper.ValidationResult(false, "material_entries(com.hastashilpa.artisan.data.MaterialEntry).\n"
                  + " Expected:\n" + _infoMaterialEntries + "\n"
                  + " Found:\n" + _existingMaterialEntries);
        }
        final HashMap<String, TableInfo.Column> _columnsMarketplaceItems = new HashMap<String, TableInfo.Column>(11);
        _columnsMarketplaceItems.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMarketplaceItems.put("name", new TableInfo.Column("name", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMarketplaceItems.put("description", new TableInfo.Column("description", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMarketplaceItems.put("price", new TableInfo.Column("price", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMarketplaceItems.put("sold", new TableInfo.Column("sold", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMarketplaceItems.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMarketplaceItems.put("imageUri", new TableInfo.Column("imageUri", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMarketplaceItems.put("material", new TableInfo.Column("material", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMarketplaceItems.put("widthCm", new TableInfo.Column("widthCm", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMarketplaceItems.put("heightCm", new TableInfo.Column("heightCm", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsMarketplaceItems.put("depthCm", new TableInfo.Column("depthCm", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysMarketplaceItems = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesMarketplaceItems = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoMarketplaceItems = new TableInfo("marketplace_items", _columnsMarketplaceItems, _foreignKeysMarketplaceItems, _indicesMarketplaceItems);
        final TableInfo _existingMarketplaceItems = TableInfo.read(db, "marketplace_items");
        if (!_infoMarketplaceItems.equals(_existingMarketplaceItems)) {
          return new RoomOpenHelper.ValidationResult(false, "marketplace_items(com.hastashilpa.artisan.data.MarketplaceItem).\n"
                  + " Expected:\n" + _infoMarketplaceItems + "\n"
                  + " Found:\n" + _existingMarketplaceItems);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "12853d02bbded9262e0ad88745fa3434", "c295bb4c38b352cb156de8f688264c51");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "material_entries","marketplace_items");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `material_entries`");
      _db.execSQL("DELETE FROM `marketplace_items`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(MaterialDao.class, MaterialDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(MarketplaceDao.class, MarketplaceDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public MaterialDao materialDao() {
    if (_materialDao != null) {
      return _materialDao;
    } else {
      synchronized(this) {
        if(_materialDao == null) {
          _materialDao = new MaterialDao_Impl(this);
        }
        return _materialDao;
      }
    }
  }

  @Override
  public MarketplaceDao marketplaceDao() {
    if (_marketplaceDao != null) {
      return _marketplaceDao;
    } else {
      synchronized(this) {
        if(_marketplaceDao == null) {
          _marketplaceDao = new MarketplaceDao_Impl(this);
        }
        return _marketplaceDao;
      }
    }
  }
}
