package com.example.java;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.java.Interface.GroceryListener;
import com.example.java.Interface.SportListener;
import com.example.java.adapter.SportAdapter;
import com.example.java.model.Sport;

import java.util.ArrayList;
import java.util.List;

public class SportActivity extends AppCompatActivity implements SportListener {

    RecyclerView recyclerView;

    List<Sport> sportArrayList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sport);

        recyclerView = findViewById(R.id.recyclerViewSport);
        sportArrayList = new ArrayList<>();

        Sport grocery1 = new Sport("Title 1");
        Sport grocery2 = new Sport("Title 2");

        sportArrayList.add(grocery1);
        sportArrayList.add(grocery2);

        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(linearLayoutManager);

        SportAdapter adapter = new SportAdapter(sportArrayList);
        recyclerView.setAdapter(adapter);

        adapter.setOnCLickListener(this);
    }

    @Override
    public void onCLick(View view, int pos) {
        String title = sportArrayList.get(pos).getTitle();
        Toast.makeText(this, "Title: "+title, Toast.LENGTH_SHORT).show();
    }
}