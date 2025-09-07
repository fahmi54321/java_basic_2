package com.example.java;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.DataBindingUtil;

import com.example.java.databinding.ActivityMainBinding;
import com.example.java.databinding.ActivityQuadraticEquationsBinding;

public class QuadraticEquationsActivity extends AppCompatActivity {

    ActivityQuadraticEquationsBinding activityQuadraticEquationsBinding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quadratic_equations);

        activityQuadraticEquationsBinding = DataBindingUtil.setContentView(
                this,
                R.layout.activity_quadratic_equations
        );

        MyEquation equation = new MyEquation(activityQuadraticEquationsBinding);

        activityQuadraticEquationsBinding.setMyequation(equation);
    }
}