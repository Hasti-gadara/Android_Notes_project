package com.example.notes_pro.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface NoteDao {

    @Insert
    void insert(com.example.notes_pro.database.Note note);

    @Update
    void update(com.example.notes_pro.database.Note note);

    @Delete
    void delete(com.example.notes_pro.database.Note note);     // ✅ REQUIRED for delete(notes.get())

    @Query("SELECT * FROM notes ORDER BY id DESC")
    List<com.example.notes_pro.database.Note> getAllNotes();   // ✅ REQUIRED for getAllNotes()
}
