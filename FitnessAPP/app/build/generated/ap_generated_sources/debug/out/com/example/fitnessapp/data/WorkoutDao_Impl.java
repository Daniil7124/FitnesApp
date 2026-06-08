package com.example.fitnessapp.data;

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
import com.example.fitnessapp.data.model.BodyMetrics;
import com.example.fitnessapp.data.model.Exercise;
import com.example.fitnessapp.data.model.WorkoutLog;
import com.example.fitnessapp.data.model.WorkoutPlan;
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
public final class WorkoutDao_Impl implements WorkoutDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<WorkoutPlan> __insertionAdapterOfWorkoutPlan;

  private final EntityInsertionAdapter<WorkoutLog> __insertionAdapterOfWorkoutLog;

  private final EntityInsertionAdapter<BodyMetrics> __insertionAdapterOfBodyMetrics;

  private final EntityDeletionOrUpdateAdapter<WorkoutPlan> __deletionAdapterOfWorkoutPlan;

  private final EntityDeletionOrUpdateAdapter<WorkoutLog> __deletionAdapterOfWorkoutLog;

  public WorkoutDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfWorkoutPlan = new EntityInsertionAdapter<WorkoutPlan>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `workout_plans` (`id`,`name`,`userId`,`exercises`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final WorkoutPlan entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
        if (entity.getUserId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getUserId());
        }
        final String _tmp = Converters.fromExerciseList(entity.getExercises());
        if (_tmp == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, _tmp);
        }
        statement.bindLong(5, entity.getCreatedAt());
      }
    };
    this.__insertionAdapterOfWorkoutLog = new EntityInsertionAdapter<WorkoutLog>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `workout_logs` (`id`,`userId`,`plan_name`,`completed_at`,`exercises_log`,`duration`,`notes`,`weight`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final WorkoutLog entity) {
        statement.bindLong(1, entity.id);
        if (entity.userId == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.userId);
        }
        if (entity.planName == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.planName);
        }
        statement.bindLong(4, entity.completedAt);
        final String _tmp = Converters.fromLogList(entity.exercisesLog);
        if (_tmp == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, _tmp);
        }
        if (entity.duration == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.duration);
        }
        if (entity.notes == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.notes);
        }
        statement.bindDouble(8, entity.weight);
      }
    };
    this.__insertionAdapterOfBodyMetrics = new EntityInsertionAdapter<BodyMetrics>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `body_metrics` (`id`,`userId`,`weight`,`fatPercentage`,`waistCircumference`,`height`,`bmi`,`timestamp`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final BodyMetrics entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getUserId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getUserId());
        }
        statement.bindDouble(3, entity.getWeight());
        statement.bindDouble(4, entity.getFatPercentage());
        statement.bindDouble(5, entity.getWaistCircumference());
        statement.bindDouble(6, entity.getHeight());
        statement.bindDouble(7, entity.getBmi());
        statement.bindLong(8, entity.getTimestamp());
      }
    };
    this.__deletionAdapterOfWorkoutPlan = new EntityDeletionOrUpdateAdapter<WorkoutPlan>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `workout_plans` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final WorkoutPlan entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__deletionAdapterOfWorkoutLog = new EntityDeletionOrUpdateAdapter<WorkoutLog>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `workout_logs` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final WorkoutLog entity) {
        statement.bindLong(1, entity.id);
      }
    };
  }

  @Override
  public long insertPlan(final WorkoutPlan plan) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfWorkoutPlan.insertAndReturnId(plan);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public long insertLog(final WorkoutLog log) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfWorkoutLog.insertAndReturnId(log);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public long insertBodyMetrics(final BodyMetrics metrics) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfBodyMetrics.insertAndReturnId(metrics);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deletePlan(final WorkoutPlan plan) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfWorkoutPlan.handle(plan);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void deleteLog(final WorkoutLog log) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfWorkoutLog.handle(log);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public LiveData<List<WorkoutPlan>> getPlansByUser(final String userId) {
    final String _sql = "SELECT * FROM workout_plans WHERE userId = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (userId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, userId);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"workout_plans"}, false, new Callable<List<WorkoutPlan>>() {
      @Override
      @Nullable
      public List<WorkoutPlan> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfExercises = CursorUtil.getColumnIndexOrThrow(_cursor, "exercises");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<WorkoutPlan> _result = new ArrayList<WorkoutPlan>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final WorkoutPlan _item;
            _item = new WorkoutPlan();
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            _item.setId(_tmpId);
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            _item.setName(_tmpName);
            final String _tmpUserId;
            if (_cursor.isNull(_cursorIndexOfUserId)) {
              _tmpUserId = null;
            } else {
              _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            }
            _item.setUserId(_tmpUserId);
            final List<Exercise> _tmpExercises;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfExercises)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfExercises);
            }
            _tmpExercises = Converters.toExerciseList(_tmp);
            _item.setExercises(_tmpExercises);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item.setCreatedAt(_tmpCreatedAt);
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
  public int countPlansByUser(final String userId) {
    final String _sql = "SELECT COUNT(*) FROM workout_plans WHERE userId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (userId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, userId);
    }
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

  @Override
  public LiveData<List<WorkoutLog>> getLogsByUser(final String userId) {
    final String _sql = "SELECT * FROM workout_logs WHERE userId = ? ORDER BY completed_at DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (userId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, userId);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"workout_logs"}, false, new Callable<List<WorkoutLog>>() {
      @Override
      @Nullable
      public List<WorkoutLog> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfPlanName = CursorUtil.getColumnIndexOrThrow(_cursor, "plan_name");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completed_at");
          final int _cursorIndexOfExercisesLog = CursorUtil.getColumnIndexOrThrow(_cursor, "exercises_log");
          final int _cursorIndexOfDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "duration");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "weight");
          final List<WorkoutLog> _result = new ArrayList<WorkoutLog>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final WorkoutLog _item;
            _item = new WorkoutLog();
            _item.id = _cursor.getInt(_cursorIndexOfId);
            if (_cursor.isNull(_cursorIndexOfUserId)) {
              _item.userId = null;
            } else {
              _item.userId = _cursor.getString(_cursorIndexOfUserId);
            }
            if (_cursor.isNull(_cursorIndexOfPlanName)) {
              _item.planName = null;
            } else {
              _item.planName = _cursor.getString(_cursorIndexOfPlanName);
            }
            _item.completedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfExercisesLog)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfExercisesLog);
            }
            _item.exercisesLog = Converters.toLogList(_tmp);
            if (_cursor.isNull(_cursorIndexOfDuration)) {
              _item.duration = null;
            } else {
              _item.duration = _cursor.getString(_cursorIndexOfDuration);
            }
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _item.notes = null;
            } else {
              _item.notes = _cursor.getString(_cursorIndexOfNotes);
            }
            _item.weight = _cursor.getFloat(_cursorIndexOfWeight);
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
  public LiveData<BodyMetrics> getLatestMetrics(final String userId) {
    final String _sql = "SELECT * FROM body_metrics WHERE userId = ? ORDER BY timestamp DESC LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (userId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, userId);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"body_metrics"}, false, new Callable<BodyMetrics>() {
      @Override
      @Nullable
      public BodyMetrics call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "weight");
          final int _cursorIndexOfFatPercentage = CursorUtil.getColumnIndexOrThrow(_cursor, "fatPercentage");
          final int _cursorIndexOfWaistCircumference = CursorUtil.getColumnIndexOrThrow(_cursor, "waistCircumference");
          final int _cursorIndexOfHeight = CursorUtil.getColumnIndexOrThrow(_cursor, "height");
          final int _cursorIndexOfBmi = CursorUtil.getColumnIndexOrThrow(_cursor, "bmi");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final BodyMetrics _result;
          if (_cursor.moveToFirst()) {
            _result = new BodyMetrics();
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            _result.setId(_tmpId);
            final String _tmpUserId;
            if (_cursor.isNull(_cursorIndexOfUserId)) {
              _tmpUserId = null;
            } else {
              _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            }
            _result.setUserId(_tmpUserId);
            final float _tmpWeight;
            _tmpWeight = _cursor.getFloat(_cursorIndexOfWeight);
            _result.setWeight(_tmpWeight);
            final float _tmpFatPercentage;
            _tmpFatPercentage = _cursor.getFloat(_cursorIndexOfFatPercentage);
            _result.setFatPercentage(_tmpFatPercentage);
            final float _tmpWaistCircumference;
            _tmpWaistCircumference = _cursor.getFloat(_cursorIndexOfWaistCircumference);
            _result.setWaistCircumference(_tmpWaistCircumference);
            final float _tmpHeight;
            _tmpHeight = _cursor.getFloat(_cursorIndexOfHeight);
            _result.setHeight(_tmpHeight);
            final float _tmpBmi;
            _tmpBmi = _cursor.getFloat(_cursorIndexOfBmi);
            _result.setBmi(_tmpBmi);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            _result.setTimestamp(_tmpTimestamp);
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
