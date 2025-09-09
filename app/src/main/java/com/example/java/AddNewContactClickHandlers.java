package com.example.java;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.Toast;

import com.example.java.model.Contacts;

public class AddNewContactClickHandlers {
    public AddNewContactClickHandlers(Contacts contacts, Context context, MyViewModel viewModel) {
        this.contacts = contacts;
        this.context = context;
        this.viewModel = viewModel;
    }

    private Contacts contacts;
    private Context context;

    private MyViewModel viewModel;

    public void onSubmitBtnClicked(View view){
        if((contacts.getName() == null || contacts.getName().isEmpty()) || (contacts.getEmail() == null || contacts.getEmail().isEmpty())){
            Toast.makeText(context, "Fields Cannot be empty", Toast.LENGTH_SHORT).show();
        }else{
            Intent i = new Intent(context, MainActivity.class);
            Contacts c = new Contacts(contacts.getName(), contacts.getEmail());
            viewModel.addNewContact(c);
            context.startActivity(i);
        }
    }
}
