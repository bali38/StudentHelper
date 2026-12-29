package com.example.studenthelper;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.studenthelper.data.Subject;
import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class HomeFragment extends Fragment {

    private HomeViewModel homeViewModel;
    private SubjectAdapter subjectAdapter;
    private TextView totalSubjectsTextView;
    private TextView totalNotesTextView;
    private TextView weakestSubjectNameTextView;
    private ProgressBar weakestSubjectProgressBar;
    private MaterialCardView weakestSubjectCard;
    private TextView emptyTextView;
    private RecyclerView recyclerView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        totalSubjectsTextView = view.findViewById(R.id.text_total_subjects);
        totalNotesTextView = view.findViewById(R.id.text_total_notes);
        weakestSubjectNameTextView = view.findViewById(R.id.text_weakest_subject_name);
        weakestSubjectProgressBar = view.findViewById(R.id.progress_weakest_subject);
        weakestSubjectCard = view.findViewById(R.id.card_weakest_subject);
        emptyTextView = view.findViewById(R.id.text_home_empty);
        recyclerView = view.findViewById(R.id.recycler_home_subjects);

        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setHasFixedSize(true);
        subjectAdapter = new SubjectAdapter(null); // non-clickable on home
        recyclerView.setAdapter(subjectAdapter);

        homeViewModel = new ViewModelProvider(this).get(HomeViewModel.class);

        homeViewModel.getSubjectsLiveData().observe(getViewLifecycleOwner(), subjects -> {
            int subCount = subjects != null ? subjects.size() : 0;
            totalSubjectsTextView.setText(String.valueOf(subCount));
            subjectAdapter.setSubjects(subjects);

            if (subjects != null && !subjects.isEmpty()) {
                Subject weakest = subjects.get(0);
                for (Subject s : subjects) {
                    if (s.getExpertise() < weakest.getExpertise()) {
                        weakest = s;
                    }
                }
                weakestSubjectCard.setVisibility(View.VISIBLE);
                weakestSubjectNameTextView.setText(weakest.getName() + " (" + weakest.getExpertise() + "%)");
                weakestSubjectProgressBar.setProgress(weakest.getExpertise());
            } else {
                weakestSubjectCard.setVisibility(View.GONE);
            }

            updateEmptyState(subCount, 0);
        });

        homeViewModel.getNotesLiveData().observe(getViewLifecycleOwner(), notes -> {
            int noteCount = notes != null ? notes.size() : 0;
            totalNotesTextView.setText(String.valueOf(noteCount));
            updateEmptyState(-1, noteCount);
        });

        return view;
    }

    private void updateEmptyState(int subjectsCount, int notesCount) {
        // We can track last known counts or check adapters
        int subCount = homeViewModel.getSubjectsLiveData().getValue() != null ? homeViewModel.getSubjectsLiveData().getValue().size() : 0;
        int noteCount = homeViewModel.getNotesLiveData().getValue() != null ? homeViewModel.getNotesLiveData().getValue().size() : 0;

        if (subCount == 0 && noteCount == 0) {
            emptyTextView.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
            weakestSubjectCard.setVisibility(View.GONE);
        } else {
            emptyTextView.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
        }
    }
}
