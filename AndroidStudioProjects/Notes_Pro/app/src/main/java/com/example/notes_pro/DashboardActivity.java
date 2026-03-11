package com.example.notes_pro;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    Button btnNotes, btnAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        btnNotes = findViewById(R.id.btnNotes);
        btnAdd = findViewById(R.id.btnAdd);

        btnNotes.setOnClickListener(v ->
                startActivity(new Intent(this, NotesListActivity.class)));

        btnAdd.setOnClickListener(v ->
                startActivity(new Intent(this, AddEditNoteActivity.class)));
    }
}
