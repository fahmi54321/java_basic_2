package com.example.java;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProvider;

import com.example.java.databinding.ActivityAddNewContactBinding;
import com.example.java.model.Contacts;

public class AddNewContact extends AppCompatActivity {

    private ActivityAddNewContactBinding binding;
    private AddNewContactClickHandlers handler;
    private Contacts contact;

    private MyViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        contact = new Contacts();

        binding = DataBindingUtil.setContentView(this,R.layout.activity_add_new_contact);
        binding.setContact(contact);

        viewModel = new ViewModelProvider(this).get(MyViewModel.class);

        handler = new AddNewContactClickHandlers(contact,this, viewModel);
        binding.setClickHandler(handler);
    }
}