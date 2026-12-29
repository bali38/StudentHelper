package com.example.studenthelper;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.studenthelper.data.AppDatabase;
import com.example.studenthelper.data.Subject;
import com.example.studenthelper.data.SubjectDao;

import java.util.List;

public class SubjectViewModel extends AndroidViewModel {

    private final SubjectDao subjectDao;
    private final LiveData<List<Subject>> allSubjects;

    public SubjectViewModel(@NonNull Application application) {
        super(application);
        AppDatabase db = AppDatabase.getDatabase(application);
        subjectDao = db.subjectDao();
        allSubjects = subjectDao.getAll();
    }

    public LiveData<List<Subject>> getAllSubjects() {
        return allSubjects;
    }

    public void insert(Subject subject) {
        AppDatabase.databaseWriteExecutor.execute(() -> subjectDao.insert(subject));
    }

    public void update(Subject subject) {
        AppDatabase.databaseWriteExecutor.execute(() -> subjectDao.update(subject));
    }

    public void delete(Subject subject) {
        AppDatabase.databaseWriteExecutor.execute(() -> subjectDao.delete(subject));
    }
}
