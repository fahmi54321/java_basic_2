package com.example.java;

import android.view.View;

import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;

import com.example.java.databinding.ActivityQuadraticEquationsBinding;

public class MyEquation extends BaseObservable {

    private String a;
    private String b;
    private String c;

    private ActivityQuadraticEquationsBinding binding;

    public MyEquation(ActivityQuadraticEquationsBinding binding) {
        this.binding = binding;
    }

    public MyEquation() {
    }

    @Bindable
    public String getA() {
        return a;
    }

    public void setA(String a) {
        this.a = a;
    }

    @Bindable
    public String getB() {
        return b;
    }

    public void setB(String b) {
        this.b = b;
    }

    @Bindable
    public String getC() {
        return c;
    }

    public void setC(String c) {
        this.c = c;
    }

    public void solveEquation(View view){
        int a = Integer.parseInt(getA());
        int b = Integer.parseInt(getB());
        int c = Integer.parseInt(getC());

        double d = b*b - 4*a*c;

        double x1, x2;

        if(d > 0){
            x1 = (-b + Math.sqrt(d)) /  2*a;
            x2 = (-b - Math.sqrt(d)) /  2*a;
            binding.textView.setText("X1 = "+x1+ "X2 = "+x2);
        }else if(d < 0){
            binding.textView.setText("No real roots (complex roots)");
        }else{
            x1 = -b / (2*a);
            binding.textView.setText("x = "+x1);
        }
    }
}
