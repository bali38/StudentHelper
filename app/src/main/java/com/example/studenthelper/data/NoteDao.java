package com.example.studenthelper.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface NoteDao {

    @Insert
    void insert(Note note);

    @Update
    void update(Note note);

    @Delete
    void delete(Note note);

    @Query("SELECT * FROM notes ORDER BY dateCreated DESC")
    LiveData<List<Note>> getAll();

    @Query("SELECT * FROM notes WHERE title LIKE '%' || :query || '%' OR content LIKE '%' || :query || '%' ORDER BY dateCreated DESC")
    LiveData<List<Note>> searchNotes(String query);

    @Query("SELECT * FROM notes WHERE subjectId = :subjectId ORDER BY dateCreated DESC")
    LiveData<List<Note>> getNotesBySubject(long subjectId);

    @Query("SELECT * FROM notes WHERE dateCreated >= :sevenDaysAgo ORDER BY dateCreated DESC")
    LiveData<List<Note>> getRecentNotes(long sevenDaysAgo);
}
