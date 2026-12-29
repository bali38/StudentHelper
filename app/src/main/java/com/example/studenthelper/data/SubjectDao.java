package com.example.studenthelper.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface SubjectDao {

    @Insert
    void insert(Subject subject);

    @Update
    void update(Subject subject);

    @Delete
    void delete(Subject subject);

    @Query("SELECT * FROM subjects")
    LiveData<List<Subject>> getAll();

    @Query("SELECT * FROM subjects WHERE id = :id")
    Subject getSubjectById(long id);
}
