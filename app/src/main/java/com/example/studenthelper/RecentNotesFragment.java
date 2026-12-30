package com.example.studenthelper;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class RecentNotesFragment extends Fragment {

    private NoteViewModel noteViewModel;
    private NoteAdapter adapter;
    private TextView emptyTextView;
    private RecyclerView recyclerView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_recent_notes, container, false);

        recyclerView = view.findViewById(R.id.recycler_recent_notes);
        emptyTextView = view.findViewById(R.id.text_recent_empty);

        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setHasFixedSize(true);

        adapter = new NoteAdapter(note -> {
            // view/edit if needed
        });
        recyclerView.setAdapter(adapter);

        noteViewModel = new ViewModelProvider(this).get(NoteViewModel.class);

        noteViewModel.getRecentNotes().observe(getViewLifecycleOwner(), notes -> {
            adapter.setNotes(notes);
            if (notes == null || notes.isEmpty()) {
                emptyTextView.setVisibility(View.VISIBLE);
                recyclerView.setVisibility(View.GONE);
            } else {
                emptyTextView.setVisibility(View.GONE);
                recyclerView.setVisibility(View.VISIBLE);
            }
        });

        noteViewModel.getAllSubjects().observe(getViewLifecycleOwner(), subjects -> {
            adapter.setSubjects(subjects != null ? subjects : new ArrayList<>());
        });

        return view;
    }
}
