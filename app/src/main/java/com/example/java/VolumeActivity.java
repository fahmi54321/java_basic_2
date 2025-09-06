package com.example.java;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.java.adapter.VolumeAdapter;
import com.example.java.model.Volume;

import java.util.ArrayList;

public class VolumeActivity extends AppCompatActivity {

    GridView gridView;

    ArrayList<Volume> volumeArrayList;

    VolumeAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_volume);

        gridView = findViewById(R.id.gridView);

        volumeArrayList = new ArrayList<>();

        Volume volume1 = new Volume("Text Name 1","Text Desc 1");
        volumeArrayList.add(volume1);

        Volume volume2 = new Volume("Text Name 2","Text Desc 2");
        volumeArrayList.add(volume2);

        adapter = new VolumeAdapter(volumeArrayList,this);
        gridView.setAdapter(adapter);
        gridView.setNumColumns(2);

        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String text1 = adapter.getItem(position).getText1() != null ? (adapter.getItem(position).getText1()) : "";
                Toast.makeText(VolumeActivity.this, "Text1 :"+text1, Toast.LENGTH_SHORT).show();
            }
        });
    }
}