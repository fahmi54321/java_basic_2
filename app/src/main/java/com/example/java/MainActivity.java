package com.example.java;


import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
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

    private static final int NOTIF_PERMISSION_REQ = 1001;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Default: tombol disable
        binding.btn.setEnabled(false);

        // Cek izin notifikasi
        checkNotificationPermission();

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

    private void checkNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this,
                    android.Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {
                // Minta izin
                ActivityCompat.requestPermissions(this,
                        new String[]{android.Manifest.permission.POST_NOTIFICATIONS},
                        NOTIF_PERMISSION_REQ);
            } else {
                // Sudah granted
                binding.btn.setEnabled(true);
            }
        } else {
            // Android < 13 otomatis dianggap granted
            binding.btn.setEnabled(true);
        }
    }

    // Callback hasil request permission
    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == NOTIF_PERMISSION_REQ) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                binding.btn.setEnabled(true);
                Toast.makeText(this, "Izin notifikasi diberikan", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Izin notifikasi wajib diberikan!", Toast.LENGTH_SHORT).show();
                // Force minta ulang
                checkNotificationPermission();
            }
        }
    }
}