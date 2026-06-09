package com.project.dailydrink.`data`.db

import androidx.room.InvalidationTracker
import androidx.room.RoomOpenDelegate
import androidx.room.migration.AutoMigrationSpec
import androidx.room.migration.Migration
import androidx.room.util.TableInfo
import androidx.room.util.TableInfo.Companion.read
import androidx.room.util.dropFtsSyncTriggers
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL
import javax.`annotation`.processing.Generated
import kotlin.Lazy
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.Map
import kotlin.collections.MutableList
import kotlin.collections.MutableMap
import kotlin.collections.MutableSet
import kotlin.collections.Set
import kotlin.collections.mutableListOf
import kotlin.collections.mutableMapOf
import kotlin.collections.mutableSetOf
import kotlin.reflect.KClass

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class WaterDatabase_Impl : WaterDatabase() {
  private val _waterDao: Lazy<WaterDao> = lazy {
    WaterDao_Impl(this)
  }

  protected override fun createOpenDelegate(): RoomOpenDelegate {
    val _openDelegate: RoomOpenDelegate = object : RoomOpenDelegate(1,
        "e63d865c76ccbedf82e8579c7a968032", "58617dd10f6e76858075288e3bf2175b") {
      public override fun createAllTables(connection: SQLiteConnection) {
        connection.execSQL("CREATE TABLE IF NOT EXISTS `intake_log` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `date` TEXT NOT NULL, `amountMl` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `daily_log` (`date` TEXT NOT NULL, `totalMl` INTEGER NOT NULL, `goalMl` INTEGER NOT NULL, `percentage` INTEGER NOT NULL, `status` TEXT NOT NULL, PRIMARY KEY(`date`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)")
        connection.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'e63d865c76ccbedf82e8579c7a968032')")
      }

      public override fun dropAllTables(connection: SQLiteConnection) {
        connection.execSQL("DROP TABLE IF EXISTS `intake_log`")
        connection.execSQL("DROP TABLE IF EXISTS `daily_log`")
      }

      public override fun onCreate(connection: SQLiteConnection) {
      }

      public override fun onOpen(connection: SQLiteConnection) {
        internalInitInvalidationTracker(connection)
      }

      public override fun onPreMigrate(connection: SQLiteConnection) {
        dropFtsSyncTriggers(connection)
      }

      public override fun onPostMigrate(connection: SQLiteConnection) {
      }

      public override fun onValidateSchema(connection: SQLiteConnection):
          RoomOpenDelegate.ValidationResult {
        val _columnsIntakeLog: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsIntakeLog.put("id", TableInfo.Column("id", "INTEGER", true, 1, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsIntakeLog.put("date", TableInfo.Column("date", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsIntakeLog.put("amountMl", TableInfo.Column("amountMl", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsIntakeLog.put("timestamp", TableInfo.Column("timestamp", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysIntakeLog: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesIntakeLog: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoIntakeLog: TableInfo = TableInfo("intake_log", _columnsIntakeLog,
            _foreignKeysIntakeLog, _indicesIntakeLog)
        val _existingIntakeLog: TableInfo = read(connection, "intake_log")
        if (!_infoIntakeLog.equals(_existingIntakeLog)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |intake_log(com.project.dailydrink.data.db.IntakeLog).
              | Expected:
              |""".trimMargin() + _infoIntakeLog + """
              |
              | Found:
              |""".trimMargin() + _existingIntakeLog)
        }
        val _columnsDailyLog: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsDailyLog.put("date", TableInfo.Column("date", "TEXT", true, 1, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsDailyLog.put("totalMl", TableInfo.Column("totalMl", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsDailyLog.put("goalMl", TableInfo.Column("goalMl", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsDailyLog.put("percentage", TableInfo.Column("percentage", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsDailyLog.put("status", TableInfo.Column("status", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysDailyLog: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesDailyLog: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoDailyLog: TableInfo = TableInfo("daily_log", _columnsDailyLog,
            _foreignKeysDailyLog, _indicesDailyLog)
        val _existingDailyLog: TableInfo = read(connection, "daily_log")
        if (!_infoDailyLog.equals(_existingDailyLog)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |daily_log(com.project.dailydrink.data.db.DailyLog).
              | Expected:
              |""".trimMargin() + _infoDailyLog + """
              |
              | Found:
              |""".trimMargin() + _existingDailyLog)
        }
        return RoomOpenDelegate.ValidationResult(true, null)
      }
    }
    return _openDelegate
  }

  protected override fun createInvalidationTracker(): InvalidationTracker {
    val _shadowTablesMap: MutableMap<String, String> = mutableMapOf()
    val _viewTables: MutableMap<String, Set<String>> = mutableMapOf()
    return InvalidationTracker(this, _shadowTablesMap, _viewTables, "intake_log", "daily_log")
  }

  public override fun clearAllTables() {
    super.performClear(false, "intake_log", "daily_log")
  }

  protected override fun getRequiredTypeConverterClasses(): Map<KClass<*>, List<KClass<*>>> {
    val _typeConvertersMap: MutableMap<KClass<*>, List<KClass<*>>> = mutableMapOf()
    _typeConvertersMap.put(WaterDao::class, WaterDao_Impl.getRequiredConverters())
    return _typeConvertersMap
  }

  public override fun getRequiredAutoMigrationSpecClasses(): Set<KClass<out AutoMigrationSpec>> {
    val _autoMigrationSpecsSet: MutableSet<KClass<out AutoMigrationSpec>> = mutableSetOf()
    return _autoMigrationSpecsSet
  }

  public override
      fun createAutoMigrations(autoMigrationSpecs: Map<KClass<out AutoMigrationSpec>, AutoMigrationSpec>):
      List<Migration> {
    val _autoMigrations: MutableList<Migration> = mutableListOf()
    return _autoMigrations
  }

  public override fun waterDao(): WaterDao = _waterDao.value
}
