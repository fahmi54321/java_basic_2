package com.example.java;

import android.content.Context;
import android.content.Intent;
import android.view.View;

public class MainActivityClickHandlers {
    private Context context;

    public MainActivityClickHandlers(Context context) {
        this.context = context;
    }

    public void onFABClicked(View view){
        Intent intent = new Intent(context, AddNewContact.class);
        context.startActivity(intent);
    }
}
