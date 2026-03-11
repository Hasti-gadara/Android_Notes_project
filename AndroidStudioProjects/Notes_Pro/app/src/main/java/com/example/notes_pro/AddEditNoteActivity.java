package com.example.notes_pro;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.notes_pro.database.Note;
import com.example.notes_pro.database.NoteDatabase;

public class AddEditNoteActivity extends AppCompatActivity {

    EditText etTitle, etContent;
    Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_note);

        etTitle = findViewById(R.id.etTitle);
        etContent = findViewById(R.id.etContent);
        btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> {

            String title = etTitle.getText().toString().trim();
            String content = etContent.getText().toString().trim();

            // ✅ VALIDATION (VERY IMPORTANT)
            if (title.isEmpty()) {
                Toast.makeText(this, "Title required", Toast.LENGTH_SHORT).show();
                return;
            }

            Note note = new Note(title, content);

            NoteDatabase
                    .getInstance(this)
                    .noteDao()
                    .insert(note);

            Toast.makeText(this, "Note added", Toast.LENGTH_SHORT).show();

            finish(); // ✅ RETURN TO LIST
        });
    }
}
