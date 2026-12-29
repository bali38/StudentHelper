package com.example.studenthelper;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.studenthelper.data.AppDatabase;
import com.example.studenthelper.data.Note;
import com.example.studenthelper.data.NoteDao;
import com.example.studenthelper.data.Subject;
import com.example.studenthelper.data.SubjectDao;

import java.util.List;

public class HomeViewModel extends AndroidViewModel {

    private final LiveData<List<Subject>> subjectsLiveData;
    private final LiveData<List<Note>> notesLiveData;

    public HomeViewModel(@NonNull Application application) {
        super(application);
        AppDatabase db = AppDatabase.getDatabase(application);
        SubjectDao subjectDao = db.subjectDao();
        NoteDao noteDao = db.noteDao();
        subjectsLiveData = subjectDao.getAll();
        notesLiveData = noteDao.getAll();
    }

    public LiveData<List<Subject>> getSubjectsLiveData() {
        return subjectsLiveData;
    }

    public LiveData<List<Note>> getNotesLiveData() {
        return notesLiveData;
    }
}
