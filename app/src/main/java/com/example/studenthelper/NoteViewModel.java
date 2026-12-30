package com.example.studenthelper;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;

import com.example.studenthelper.data.AppDatabase;
import com.example.studenthelper.data.Note;
import com.example.studenthelper.data.NoteDao;
import com.example.studenthelper.data.Subject;
import com.example.studenthelper.data.SubjectDao;

import java.util.List;

public class NoteViewModel extends AndroidViewModel {

    private final NoteDao noteDao;
    private final SubjectDao subjectDao;
    private final LiveData<List<Subject>> allSubjects;
    private final MutableLiveData<String> searchQuery = new MutableLiveData<>("");
    private final LiveData<List<Note>> filteredNotes;
    private final LiveData<List<Note>> recentNotes;

    public NoteViewModel(@NonNull Application application) {
        super(application);
        AppDatabase db = AppDatabase.getDatabase(application);
        noteDao = db.noteDao();
        subjectDao = db.subjectDao();
        allSubjects = subjectDao.getAll();

        filteredNotes = Transformations.switchMap(searchQuery, query -> {
            if (query == null || query.trim().isEmpty()) {
                return noteDao.getAll();
            } else {
                return noteDao.searchNotes(query.trim());
            }
        });

        long sevenDaysAgo = System.currentTimeMillis() - (7L * 24 * 60 * 60 * 1000);
        recentNotes = noteDao.getRecentNotes(sevenDaysAgo);
    }

    public LiveData<List<Note>> getFilteredNotes() {
        return filteredNotes;
    }

    public LiveData<List<Note>> getRecentNotes() {
        return recentNotes;
    }

    public LiveData<List<Subject>> getAllSubjects() {
        return allSubjects;
    }

    public void setSearchQuery(String query) {
        searchQuery.setValue(query);
    }

    public void insert(Note note) {
        AppDatabase.databaseWriteExecutor.execute(() -> noteDao.insert(note));
    }

    public void update(Note note) {
        AppDatabase.databaseWriteExecutor.execute(() -> noteDao.update(note));
    }

    public void delete(Note note) {
        AppDatabase.databaseWriteExecutor.execute(() -> noteDao.delete(note));
    }
}
