package com.project.dailydrink.`data`.db

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import javax.`annotation`.processing.Generated
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class WaterDao_Impl(
  __db: RoomDatabase,
) : WaterDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfIntakeLog: EntityInsertAdapter<IntakeLog>

  private val __insertAdapterOfDailyLog: EntityInsertAdapter<DailyLog>

  private val __converters: Converters = Converters()

  private val __deleteAdapterOfIntakeLog: EntityDeleteOrUpdateAdapter<IntakeLog>
  init {
    this.__db = __db
    this.__insertAdapterOfIntakeLog = object : EntityInsertAdapter<IntakeLog>() {
      protected override fun createQuery(): String =
          "INSERT OR REPLACE INTO `intake_log` (`id`,`date`,`amountMl`,`timestamp`) VALUES (nullif(?, 0),?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: IntakeLog) {
        statement.bindLong(1, entity.id.toLong())
        statement.bindText(2, entity.date)
        statement.bindLong(3, entity.amountMl.toLong())
        statement.bindLong(4, entity.timestamp)
      }
    }
    this.__insertAdapterOfDailyLog = object : EntityInsertAdapter<DailyLog>() {
      protected override fun createQuery(): String =
          "INSERT OR REPLACE INTO `daily_log` (`date`,`totalMl`,`goalMl`,`percentage`,`status`) VALUES (?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: DailyLog) {
        statement.bindText(1, entity.date)
        statement.bindLong(2, entity.totalMl.toLong())
        statement.bindLong(3, entity.goalMl.toLong())
        statement.bindLong(4, entity.percentage.toLong())
        val _tmp: String = __converters.fromStatus(entity.status)
        statement.bindText(5, _tmp)
      }
    }
    this.__deleteAdapterOfIntakeLog = object : EntityDeleteOrUpdateAdapter<IntakeLog>() {
      protected override fun createQuery(): String = "DELETE FROM `intake_log` WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: IntakeLog) {
        statement.bindLong(1, entity.id.toLong())
      }
    }
  }

  public override suspend fun insertIntake(intake: IntakeLog): Unit = performSuspending(__db, false,
      true) { _connection ->
    __insertAdapterOfIntakeLog.insert(_connection, intake)
  }

  public override suspend fun upsertDailyLog(dailyLog: DailyLog): Unit = performSuspending(__db,
      false, true) { _connection ->
    __insertAdapterOfDailyLog.insert(_connection, dailyLog)
  }

  public override suspend fun deleteIntake(intake: IntakeLog): Unit = performSuspending(__db, false,
      true) { _connection ->
    __deleteAdapterOfIntakeLog.handle(_connection, intake)
  }

  public override fun getIntakesForDate(date: String): Flow<List<IntakeLog>> {
    val _sql: String = "SELECT * FROM intake_log WHERE date = ? ORDER BY timestamp DESC"
    return createFlow(__db, false, arrayOf("intake_log")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, date)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfAmountMl: Int = getColumnIndexOrThrow(_stmt, "amountMl")
        val _columnIndexOfTimestamp: Int = getColumnIndexOrThrow(_stmt, "timestamp")
        val _result: MutableList<IntakeLog> = mutableListOf()
        while (_stmt.step()) {
          val _item: IntakeLog
          val _tmpId: Int
          _tmpId = _stmt.getLong(_columnIndexOfId).toInt()
          val _tmpDate: String
          _tmpDate = _stmt.getText(_columnIndexOfDate)
          val _tmpAmountMl: Int
          _tmpAmountMl = _stmt.getLong(_columnIndexOfAmountMl).toInt()
          val _tmpTimestamp: Long
          _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp)
          _item = IntakeLog(_tmpId,_tmpDate,_tmpAmountMl,_tmpTimestamp)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getAllDailyLogs(): Flow<List<DailyLog>> {
    val _sql: String = "SELECT * FROM daily_log ORDER BY date DESC"
    return createFlow(__db, false, arrayOf("daily_log")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfTotalMl: Int = getColumnIndexOrThrow(_stmt, "totalMl")
        val _columnIndexOfGoalMl: Int = getColumnIndexOrThrow(_stmt, "goalMl")
        val _columnIndexOfPercentage: Int = getColumnIndexOrThrow(_stmt, "percentage")
        val _columnIndexOfStatus: Int = getColumnIndexOrThrow(_stmt, "status")
        val _result: MutableList<DailyLog> = mutableListOf()
        while (_stmt.step()) {
          val _item: DailyLog
          val _tmpDate: String
          _tmpDate = _stmt.getText(_columnIndexOfDate)
          val _tmpTotalMl: Int
          _tmpTotalMl = _stmt.getLong(_columnIndexOfTotalMl).toInt()
          val _tmpGoalMl: Int
          _tmpGoalMl = _stmt.getLong(_columnIndexOfGoalMl).toInt()
          val _tmpPercentage: Int
          _tmpPercentage = _stmt.getLong(_columnIndexOfPercentage).toInt()
          val _tmpStatus: WaterStatus
          val _tmp: String
          _tmp = _stmt.getText(_columnIndexOfStatus)
          _tmpStatus = __converters.toStatus(_tmp)
          _item = DailyLog(_tmpDate,_tmpTotalMl,_tmpGoalMl,_tmpPercentage,_tmpStatus)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getDailyLog(date: String): DailyLog? {
    val _sql: String = "SELECT * FROM daily_log WHERE date = ? LIMIT 1"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, date)
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfTotalMl: Int = getColumnIndexOrThrow(_stmt, "totalMl")
        val _columnIndexOfGoalMl: Int = getColumnIndexOrThrow(_stmt, "goalMl")
        val _columnIndexOfPercentage: Int = getColumnIndexOrThrow(_stmt, "percentage")
        val _columnIndexOfStatus: Int = getColumnIndexOrThrow(_stmt, "status")
        val _result: DailyLog?
        if (_stmt.step()) {
          val _tmpDate: String
          _tmpDate = _stmt.getText(_columnIndexOfDate)
          val _tmpTotalMl: Int
          _tmpTotalMl = _stmt.getLong(_columnIndexOfTotalMl).toInt()
          val _tmpGoalMl: Int
          _tmpGoalMl = _stmt.getLong(_columnIndexOfGoalMl).toInt()
          val _tmpPercentage: Int
          _tmpPercentage = _stmt.getLong(_columnIndexOfPercentage).toInt()
          val _tmpStatus: WaterStatus
          val _tmp: String
          _tmp = _stmt.getText(_columnIndexOfStatus)
          _tmpStatus = __converters.toStatus(_tmp)
          _result = DailyLog(_tmpDate,_tmpTotalMl,_tmpGoalMl,_tmpPercentage,_tmpStatus)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getTotalForDate(date: String): Int? {
    val _sql: String = "SELECT SUM(amountMl) FROM intake_log WHERE date = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, date)
        val _result: Int?
        if (_stmt.step()) {
          val _tmp: Int?
          if (_stmt.isNull(0)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(0).toInt()
          }
          _result = _tmp
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deleteAllIntakesForDate(date: String) {
    val _sql: String = "DELETE FROM intake_log WHERE date = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, date)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
