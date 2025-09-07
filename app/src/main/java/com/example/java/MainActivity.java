package com.example.java;


import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;

import com.example.java.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding activityMainBinding;
    private MyCLickHandler myCLickHandler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Person p1 = new Person("Fahmi","fahmi@gmail.com");
        activityMainBinding = DataBindingUtil.setContentView(this,R.layout.activity_main);
        activityMainBinding.setPerson(p1);

        myCLickHandler = new MyCLickHandler(this);
        activityMainBinding.setClickHandler(myCLickHandler);

        // Two-Way Binding
    }
}