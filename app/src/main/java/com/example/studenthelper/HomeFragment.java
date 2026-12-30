package com.example.studenthelper;

import android.content.Intent;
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

import com.example.studenthelper.data.Subject;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class HomeFragment extends Fragment {

    private HomeViewModel homeViewModel;
    private TextView totalSubjectsTextView;
    private TextView totalNotesTextView;
    private TextView weakestSubjectNameTextView;
    private ProgressBar weakestSubjectProgressBar;
    private MaterialCardView weakestSubjectCard;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        TextView userNameTextView = view.findViewById(R.id.text_user_name);
        TextView userEmailTextView = view.findViewById(R.id.text_user_email);
        MaterialButton logoutButton = view.findViewById(R.id.button_logout);

        totalSubjectsTextView = view.findViewById(R.id.text_total_subjects);
        totalNotesTextView = view.findViewById(R.id.text_total_notes);
        weakestSubjectNameTextView = view.findViewById(R.id.text_weakest_subject_name);
        weakestSubjectProgressBar = view.findViewById(R.id.progress_weakest_subject);
        weakestSubjectCard = view.findViewById(R.id.card_weakest_subject);

        MaterialCardView cardNotes = view.findViewById(R.id.card_module_notes);
        MaterialCardView cardSubjects = view.findViewById(R.id.card_module_subjects);
        MaterialCardView cardStudyHelper = view.findViewById(R.id.card_module_study_helper);
        MaterialCardView cardProfile = view.findViewById(R.id.card_module_profile);

        AuthManager authManager = new AuthManager(requireContext());
        userNameTextView.setText(authManager.getUserName());
        userEmailTextView.setText(authManager.getUserEmail());

        logoutButton.setOnClickListener(v -> performLogout());

        cardNotes.setOnClickListener(v -> {
            if (requireActivity() instanceof MainActivity) {
                ((MainActivity) requireActivity()).navigateToTab(R.id.nav_notes);
            }
        });

        cardSubjects.setOnClickListener(v -> {
            if (requireActivity() instanceof MainActivity) {
                ((MainActivity) requireActivity()).navigateToTab(R.id.nav_subjects);
            }
        });

        cardStudyHelper.setOnClickListener(v -> {
            if (requireActivity() instanceof MainActivity) {
                ((MainActivity) requireActivity()).navigateToTab(R.id.nav_study_helper);
            }
        });

        cardProfile.setOnClickListener(v -> {
            new MaterialAlertDialogBuilder(requireContext())
                    .setTitle("User Profile")
                    .setMessage("Name: " + authManager.getUserName() + "\nEmail: " + authManager.getUserEmail())
                    .setPositiveButton("OK", null)
                    .setNegativeButton("Logout", (dialog, which) -> performLogout())
                    .show();
        });

        homeViewModel = new ViewModelProvider(this).get(HomeViewModel.class);

        homeViewModel.getSubjectsLiveData().observe(getViewLifecycleOwner(), subjects -> {
            int subCount = subjects != null ? subjects.size() : 0;
            totalSubjectsTextView.setText(String.valueOf(subCount));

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
        });

        homeViewModel.getNotesLiveData().observe(getViewLifecycleOwner(), notes -> {
            int noteCount = notes != null ? notes.size() : 0;
            totalNotesTextView.setText(String.valueOf(noteCount));
        });

        return view;
    }

    private void performLogout() {
        Intent intent = new Intent(requireContext(), LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        requireActivity().finish();
    }
}
