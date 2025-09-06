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
import com.example.java.adapter.GroceryAdapter;
import com.example.java.model.Grocery;

import java.util.ArrayList;
import java.util.List;

public class GroceryActivity extends AppCompatActivity implements GroceryListener {

    RecyclerView recyclerView;

    List<Grocery> groceryArrayList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_grocery);

        recyclerView = findViewById(R.id.recyclerView);
        groceryArrayList = new ArrayList<>();

        Grocery grocery1 = new Grocery("Title 1", "Desc 1");
        Grocery grocery2 = new Grocery("Title 2", "Desc 2");

        groceryArrayList.add(grocery1);
        groceryArrayList.add(grocery2);

        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(linearLayoutManager);

        GroceryAdapter adapter = new GroceryAdapter(groceryArrayList);
        recyclerView.setAdapter(adapter);

        adapter.setOnCLickListener(this);
    }

    @Override
    public void onCLick(View view, int pos) {
        String title = groceryArrayList.get(pos).getTitle();
        Toast.makeText(this, "Title: "+title, Toast.LENGTH_SHORT).show();
    }
}