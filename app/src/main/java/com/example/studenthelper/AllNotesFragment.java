package com.example.studenthelper;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.studenthelper.data.Note;
import com.example.studenthelper.data.Subject;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

public class AllNotesFragment extends Fragment {

    private NoteViewModel noteViewModel;
    private NoteAdapter adapter;
    private List<Subject> subjectList = new ArrayList<>();
    private TextView emptyTextView;
    private RecyclerView recyclerView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_all_notes, container, false);

        TextInputEditText searchEditText = view.findViewById(R.id.edit_search_notes);
        recyclerView = view.findViewById(R.id.recycler_notes);
        emptyTextView = view.findViewById(R.id.text_notes_empty);
        FloatingActionButton fab = view.findViewById(R.id.fab_add_note);

        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setHasFixedSize(true);

        adapter = new NoteAdapter(this::showEditDeleteDialog);
        recyclerView.setAdapter(adapter);

        noteViewModel = new ViewModelProvider(this).get(NoteViewModel.class);

        noteViewModel.getFilteredNotes().observe(getViewLifecycleOwner(), notes -> {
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
            subjectList = subjects != null ? subjects : new ArrayList<>();
            adapter.setSubjects(subjectList);
        });

        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                noteViewModel.setSearchQuery(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        fab.setOnClickListener(v -> showAddNoteDialog());

        return view;
    }

    private void showAddNoteDialog() {
        View dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_note, null);
        TextInputEditText titleEditText = dialogView.findViewById(R.id.edit_note_title);
        TextInputEditText contentEditText = dialogView.findViewById(R.id.edit_note_content);
        Spinner subjectSpinner = dialogView.findViewById(R.id.spinner_note_subject);

        setupSubjectSpinner(subjectSpinner, null);

        new MaterialAlertDialogBuilder(requireContext())
                .setTitle("Add Note")
                .setView(dialogView)
                .setPositiveButton("Add", (dialog, which) -> {
                    String title = titleEditText.getText() != null ? titleEditText.getText().toString().trim() : "";
                    String content = contentEditText.getText() != null ? contentEditText.getText().toString().trim() : "";

                    if (title.isEmpty()) {
                        Toast.makeText(requireContext(), "Title cannot be empty", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    Long selectedSubjectId = null;
                    int spinnerPosition = subjectSpinner.getSelectedItemPosition();
                    if (spinnerPosition > 0 && spinnerPosition - 1 < subjectList.size()) {
                        selectedSubjectId = subjectList.get(spinnerPosition - 1).getId();
                    }

                    Note note = new Note(title, content, selectedSubjectId, System.currentTimeMillis());
                    noteViewModel.insert(note);
                    Toast.makeText(requireContext(), "Note added", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showEditDeleteDialog(Note note) {
        View dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_note, null);
        TextInputEditText titleEditText = dialogView.findViewById(R.id.edit_note_title);
        TextInputEditText contentEditText = dialogView.findViewById(R.id.edit_note_content);
        Spinner subjectSpinner = dialogView.findViewById(R.id.spinner_note_subject);

        titleEditText.setText(note.getTitle());
        contentEditText.setText(note.getContent());

        setupSubjectSpinner(subjectSpinner, note.getSubjectId());

        new MaterialAlertDialogBuilder(requireContext())
                .setTitle("Edit Note")
                .setView(dialogView)
                .setPositiveButton("Save", (dialog, which) -> {
                    String title = titleEditText.getText() != null ? titleEditText.getText().toString().trim() : "";
                    String content = contentEditText.getText() != null ? contentEditText.getText().toString().trim() : "";

                    if (title.isEmpty()) {
                        Toast.makeText(requireContext(), "Title cannot be empty", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    Long selectedSubjectId = null;
                    int spinnerPosition = subjectSpinner.getSelectedItemPosition();
                    if (spinnerPosition > 0 && spinnerPosition - 1 < subjectList.size()) {
                        selectedSubjectId = subjectList.get(spinnerPosition - 1).getId();
                    }

                    note.setTitle(title);
                    note.setContent(content);
                    note.setSubjectId(selectedSubjectId);
                    noteViewModel.update(note);
                    Toast.makeText(requireContext(), "Note updated", Toast.LENGTH_SHORT).show();
                })
                .setNeutralButton("Delete", (dialog, which) -> {
                    new MaterialAlertDialogBuilder(requireContext())
                            .setTitle("Delete Note")
                            .setMessage("Are you sure you want to delete this note?")
                            .setPositiveButton("Delete", (d, w) -> {
                                noteViewModel.delete(note);
                                Toast.makeText(requireContext(), "Note deleted", Toast.LENGTH_SHORT).show();
                            })
                            .setNegativeButton("Cancel", null)
                            .show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void setupSubjectSpinner(Spinner spinner, Long selectedSubjectId) {
        List<String> spinnerItems = new ArrayList<>();
        spinnerItems.add("None");
        int selectedIndex = 0;

        for (int i = 0; i < subjectList.size(); i++) {
            Subject subject = subjectList.get(i);
            spinnerItems.add(subject.getName());
            if (selectedSubjectId != null && subject.getId() == selectedSubjectId) {
                selectedIndex = i + 1;
            }
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_item, spinnerItems);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
        spinner.setSelection(selectedIndex);
    }
}
