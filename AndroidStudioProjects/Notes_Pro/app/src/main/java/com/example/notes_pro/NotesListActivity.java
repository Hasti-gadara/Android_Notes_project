package com.example.notes_pro;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.notes_pro.database.Note;
import com.example.notes_pro.database.NoteDatabase;

import java.util.ArrayList;
import java.util.List;

public class NotesListActivity extends AppCompatActivity {

    ListView listNotes;
    List<Note> notes;
    ArrayList<String> titles;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notes_list);

        listNotes = findViewById(R.id.listNotes);

        loadNotes();

        listNotes.setOnItemLongClickListener((parent, view, position, id) -> {
            NoteDatabase.getInstance(this)
                    .noteDao()
                    .delete(notes.get(position));
            loadNotes();
            return true;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadNotes();
    }

    private void loadNotes() {

        // READ ALL NOTES FROM ROOM
        notes = NoteDatabase
                .getInstance(this)
                .noteDao()
                .getAllNotes();

        titles = new ArrayList<>();

        for (Note note : notes) {
            titles.add(note.title);
        }

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                titles
        ) {
            @Override
            public android.view.View getView(int position,
                                             android.view.View convertView,
                                             android.view.ViewGroup parent) {

                android.view.View view =
                        super.getView(position, convertView, parent);

                android.widget.TextView text =
                        view.findViewById(android.R.id.text1);

                text.setTextColor(Color.BLACK);
                text.setTextSize(16);

                return view;
            }
        };

        listNotes.setAdapter(adapter);
    }
}
