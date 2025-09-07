package com.example.java;

import android.content.Context;
import android.view.View;
import android.widget.Toast;

public class MyCLickHandler {
    Context context;

    public MyCLickHandler(Context context) {
        this.context = context;
    }

    public void onButtonClicked(View view){
        Toast.makeText(context, "Click", Toast.LENGTH_SHORT).show();
    }
}
