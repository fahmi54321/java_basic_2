package com.example.java;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.java.adapter.PlanetAdapter;
import com.example.java.model.Planet;

import java.util.ArrayList;

public class PlanetActivity extends AppCompatActivity {

    ListView listView;

    ArrayList<Planet> planetArrayList;

    PlanetAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_planet);

        listView = findViewById(R.id.listViewPlanet);

        planetArrayList = new ArrayList<>();

        Planet planet1 = new Planet("Planet Name 1","Planet Desc 1");
        planetArrayList.add(planet1);

        Planet planet2 = new Planet("Planet Name 2","Planet Desc 2");
        planetArrayList.add(planet2);

//        Toast.makeText(PlanetActivity.this, "planetArrayList: "+planetArrayList.size(), Toast.LENGTH_SHORT).show();

        adapter = new PlanetAdapter(planetArrayList,this);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String planetName = adapter.getItem(position).getPlanetName() != null ? (adapter.getItem(position).getPlanetName()) : "";
                Toast.makeText(PlanetActivity.this, "Planet name: "+planetName, Toast.LENGTH_SHORT).show();
            }
        });
    }
}