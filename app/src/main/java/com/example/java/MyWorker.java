package com.example.java;

import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.work.Data;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import java.util.concurrent.TimeUnit;

public class MyWorker extends Worker {

    public MyWorker(@NonNull Context context, @NonNull WorkerParameters workerParams) {
        super(context, workerParams);
    }

    @NonNull
    @Override
    public Result doWork() {

        Data data = getInputData();
        int countingLimit = data.getInt("max_limit", 0);

        // Count to max_limit
        for (int i = 0; i < countingLimit; i++) {
            Log.i("TAGY", "Count is: " + i);
        }

        // Kirim hasil sukses
        Data dataToSend = new Data.Builder()
                .putString("msg", "Task Done Successfully")
                .build();

        return Result.success(dataToSend);
    }
}
