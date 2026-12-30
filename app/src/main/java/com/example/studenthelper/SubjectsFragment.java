package com.example.studenthelper;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.studenthelper.data.Subject;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;

public class SubjectsFragment extends Fragment {

    private SubjectViewModel subjectViewModel;
    private SubjectAdapter adapter;
    private TextView emptyTextView;
    private RecyclerView recyclerView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_subjects, container, false);

        recyclerView = view.findViewById(R.id.recycler_subjects);
        emptyTextView = view.findViewById(R.id.text_subjects_empty);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setHasFixedSize(true);

        adapter = new SubjectAdapter(this::showEditDeleteDialog, new SubjectAdapter.OnSubjectMenuClickListener() {
            @Override
            public void onEdit(Subject subject) {
                showEditDeleteDialog(subject);
            }

            @Override
            public void onDelete(Subject subject) {
                new MaterialAlertDialogBuilder(requireContext())
                        .setTitle("Delete Subject")
                        .setMessage("Are you sure you want to delete " + subject.getName() + "?")
                        .setPositiveButton("Delete", (d, w) -> {
                            subjectViewModel.delete(subject);
                            Toast.makeText(requireContext(), "Subject deleted", Toast.LENGTH_SHORT).show();
                        })
                        .setNegativeButton("Cancel", null)
                        .show();
            }
        });
        recyclerView.setAdapter(adapter);

        subjectViewModel = new ViewModelProvider(this).get(SubjectViewModel.class);
        subjectViewModel.getAllSubjects().observe(getViewLifecycleOwner(), subjects -> {
            adapter.setSubjects(subjects);
            if (subjects == null || subjects.isEmpty()) {
                emptyTextView.setVisibility(View.VISIBLE);
                recyclerView.setVisibility(View.GONE);
            } else {
                emptyTextView.setVisibility(View.GONE);
                recyclerView.setVisibility(View.VISIBLE);
            }
        });

        FloatingActionButton fab = view.findViewById(R.id.fab_add_subject);
        fab.setOnClickListener(v -> showAddSubjectDialog());

        return view;
    }

    private void showAddSubjectDialog() {
        View dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_subject, null);
        TextInputEditText nameEditText = dialogView.findViewById(R.id.edit_subject_name);
        SeekBar seekBar = dialogView.findViewById(R.id.seek_bar_expertise);
        TextView seekBarValueText = dialogView.findViewById(R.id.text_seekbar_value);

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                seekBarValueText.setText(progress + "%");
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        new MaterialAlertDialogBuilder(requireContext())
                .setTitle("Add Subject")
                .setView(dialogView)
                .setPositiveButton("Add", (dialog, which) -> {
                    String name = nameEditText.getText() != null ? nameEditText.getText().toString().trim() : "";
                    int expertise = seekBar.getProgress();

                    if (!name.isEmpty()) {
                        Subject subject = new Subject(name, expertise);
                        subjectViewModel.insert(subject);
                        Toast.makeText(requireContext(), "Subject added", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(requireContext(), "Name cannot be empty", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showEditDeleteDialog(Subject subject) {
        View dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_subject, null);
        TextInputEditText nameEditText = dialogView.findViewById(R.id.edit_subject_name);
        SeekBar seekBar = dialogView.findViewById(R.id.seek_bar_expertise);
        TextView seekBarValueText = dialogView.findViewById(R.id.text_seekbar_value);

        nameEditText.setText(subject.getName());
        seekBar.setProgress(subject.getExpertise());
        seekBarValueText.setText(subject.getExpertise() + "%");

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                seekBarValueText.setText(progress + "%");
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        new MaterialAlertDialogBuilder(requireContext())
                .setTitle("Edit Subject")
                .setView(dialogView)
                .setPositiveButton("Save", (dialog, which) -> {
                    String name = nameEditText.getText() != null ? nameEditText.getText().toString().trim() : "";
                    int expertise = seekBar.getProgress();

                    if (!name.isEmpty()) {
                        subject.setName(name);
                        subject.setExpertise(expertise);
                        subjectViewModel.update(subject);
                        Toast.makeText(requireContext(), "Subject updated", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(requireContext(), "Name cannot be empty", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNeutralButton("Delete", (dialog, which) -> {
                    new MaterialAlertDialogBuilder(requireContext())
                            .setTitle("Delete Subject")
                            .setMessage("Are you sure you want to delete " + subject.getName() + "?")
                            .setPositiveButton("Delete", (d, w) -> {
                                subjectViewModel.delete(subject);
                                Toast.makeText(requireContext(), "Subject deleted", Toast.LENGTH_SHORT).show();
                            })
                            .setNegativeButton("Cancel", null)
                            .show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
