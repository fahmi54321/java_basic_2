package com.example.java;

import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.java.adapter.MyCustomAdapter;

public class MainActivity extends AppCompatActivity {

    ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);

        String[] countries = {"USA", "Germany","Saudi Arabia","France"};

//        // Array Adapter
//        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
//                android.R.layout.simple_list_item_1,
//                countries
//        );

        // Base Adapter
        MyCustomAdapter adapter = new MyCustomAdapter(this,countries);

        listView.setAdapter(adapter);


    }
}