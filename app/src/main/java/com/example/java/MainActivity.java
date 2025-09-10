package com.example.java;


import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkInfo;
import androidx.work.WorkManager;
import androidx.work.WorkRequest;

import com.example.java.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Data
        Data data = new Data.Builder()
                .putInt("max_limit", 500).build();

        // Constraints
        Constraints constraints = new Constraints
                .Builder()
                .setRequiresCharging(true)
                .build();

        // Making use of worker:
        WorkRequest workRequest = new OneTimeWorkRequest
                .Builder(MyWorker.class)
//                .setConstraints(constraints)
                .setInputData(data)
                .build();

        // Enqueue the request with WorkManager
        binding.btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                WorkManager.getInstance(
                        getApplicationContext()
                ).enqueue(workRequest);
            }
        });

        // Monitoring the status of work manager
        WorkManager.getInstance(getApplicationContext())
                .getWorkInfoByIdLiveData(workRequest.getId())
                .observe(this, new Observer<WorkInfo>() {
                    @Override
                    public void onChanged(WorkInfo workInfo) {
                        if(workInfo != null){
                            Toast.makeText(MainActivity.this, "Status: "+workInfo.getState().name(), Toast.LENGTH_SHORT).show();

                            if(workInfo.getState().isFinished()){
                                Data data1 = workInfo.getOutputData();
                                Toast.makeText(MainActivity.this, data1.getString("msg"), Toast.LENGTH_SHORT).show();
                            }
                        }
                    }
                });

    }
}