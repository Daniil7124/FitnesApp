package com.example.fitnessapp.data.repository;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.example.fitnessapp.data.AppDatabase;
import com.example.fitnessapp.data.WorkoutDao;
import com.example.fitnessapp.data.model.BodyMetrics;
import com.example.fitnessapp.data.model.WorkoutLog;
import com.example.fitnessapp.data.model.WorkoutPlan;
import java.util.ArrayList;
import java.util.List;

public class WorkoutRepository {
    private final WorkoutDao workoutDao;

    public WorkoutRepository(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        workoutDao = db.workoutDao();
    }

    public void populateSamplePlansIfEmpty(String userId) {
        if (userId == null || userId.isEmpty()) return;
        AppDatabase.databaseWriteExecutor.execute(() -> {
            if (workoutDao.countPlansByUser(userId) == 0) {
                WorkoutPlan plan1 = new WorkoutPlan("Full Body Basic", userId, List.of(
                        new com.example.fitnessapp.data.model.Exercise("Приседания", "Классические приседания", 3, 12),
                        new com.example.fitnessapp.data.model.Exercise("Отжимания", "От пола, ровная спина", 3, 10),
                        new com.example.fitnessapp.data.model.Exercise("Планка", "Удерживайте корпус ровным", 3, 30)
                ), System.currentTimeMillis());
                WorkoutPlan plan2 = new WorkoutPlan("Кардиотренировка", userId, List.of(
                        new com.example.fitnessapp.data.model.Exercise("Бег на месте", "Умеренный темп", 1, 15),
                        new com.example.fitnessapp.data.model.Exercise("Прыжки со скакалкой", "Если есть скакалка", 3, 50)
                ), System.currentTimeMillis());
                workoutDao.insertPlan(plan1);
                workoutDao.insertPlan(plan2);
            }
        });
    }

    public LiveData<List<WorkoutPlan>> getPlans(String userId) {
        if (userId == null || userId.isEmpty()) {
            MutableLiveData<List<WorkoutPlan>> empty = new MutableLiveData<>();
            empty.setValue(new ArrayList<>());
            return empty;
        }
        populateSamplePlansIfEmpty(userId);
        return workoutDao.getPlansByUser(userId);
    }

    public LiveData<List<WorkoutLog>> getLogs(String userId) {
        if (userId == null || userId.isEmpty()) {
            MutableLiveData<List<WorkoutLog>> empty = new MutableLiveData<>();
            empty.setValue(new ArrayList<>());
            return empty;
        }
        return workoutDao.getLogsByUser(userId);
    }

    public LiveData<BodyMetrics> getLatestMetrics(String userId) {
        if (userId == null || userId.isEmpty()) {
            MutableLiveData<BodyMetrics> empty = new MutableLiveData<>();
            empty.setValue(null);
            return empty;
        }
        return workoutDao.getLatestMetrics(userId);
    }

    public void insertPlan(WorkoutPlan plan) {
        AppDatabase.databaseWriteExecutor.execute(() -> workoutDao.insertPlan(plan));
    }

    public void deletePlan(WorkoutPlan plan) {
        AppDatabase.databaseWriteExecutor.execute(() -> workoutDao.deletePlan(plan));
    }

    public void insertLog(WorkoutLog log) {
        AppDatabase.databaseWriteExecutor.execute(() -> workoutDao.insertLog(log));
    }

    public void insertBodyMetrics(BodyMetrics metrics) {
        AppDatabase.databaseWriteExecutor.execute(() -> workoutDao.insertBodyMetrics(metrics));
    }
}
