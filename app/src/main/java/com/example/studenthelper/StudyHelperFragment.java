package com.example.studenthelper;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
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

import com.example.studenthelper.data.Subject;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

public class StudyHelperFragment extends Fragment {

    private SubjectViewModel subjectViewModel;
    private List<Subject> subjectList = new ArrayList<>();

    private TextInputEditText topicEditText;
    private Spinner subjectSpinner;
    private MaterialCardView resultCard;
    private TextView modeTextView;
    private TextView reasonTextView;
    private TextView promptTextView;
    private MaterialButton copyButton;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_study_helper, container, false);

        topicEditText = view.findViewById(R.id.edit_study_topic);
        subjectSpinner = view.findViewById(R.id.spinner_study_subject);
        MaterialButton getRecommendationButton = view.findViewById(R.id.button_get_recommendation);
        resultCard = view.findViewById(R.id.card_recommendation_result);
        modeTextView = view.findViewById(R.id.text_result_mode);
        reasonTextView = view.findViewById(R.id.text_result_reason);
        promptTextView = view.findViewById(R.id.text_result_prompt);
        copyButton = view.findViewById(R.id.button_copy_prompt);

        subjectViewModel = new ViewModelProvider(this).get(SubjectViewModel.class);
        subjectViewModel.getAllSubjects().observe(getViewLifecycleOwner(), subjects -> {
            subjectList = subjects != null ? subjects : new ArrayList<>();
            setupSpinner();
        });

        getRecommendationButton.setOnClickListener(v -> generateRecommendation());

        return view;
    }

    private void setupSpinner() {
        List<String> spinnerItems = new ArrayList<>();
        spinnerItems.add("None (General Study)");

        for (Subject subject : subjectList) {
            spinnerItems.add(subject.getName() + " (Expertise: " + subject.getExpertise() + "%)");
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_item, spinnerItems);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        subjectSpinner.setAdapter(adapter);
    }

    private void generateRecommendation() {
        String topic = topicEditText.getText() != null ? topicEditText.getText().toString().trim() : "";
        if (topic.isEmpty()) {
            Toast.makeText(requireContext(), "Please enter a topic to study", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedPosition = subjectSpinner.getSelectedItemPosition();
        int expertise = 50; // default
        String subjectName = "None";

        if (selectedPosition > 0 && selectedPosition - 1 < subjectList.size()) {
            Subject selectedSubject = subjectList.get(selectedPosition - 1);
            subjectName = selectedSubject.getName();
            expertise = selectedSubject.getExpertise();
        }

        StudyRecommendation recommendation = StudyHelperEngine.recommend(topic, expertise, subjectName);

        modeTextView.setText(recommendation.getMode());
        reasonTextView.setText(recommendation.getReason());
        promptTextView.setText(recommendation.getPrompt());

        resultCard.setVisibility(View.VISIBLE);

        copyButton.setOnClickListener(v -> {
            ClipboardManager clipboard = (ClipboardManager) requireContext().getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("Study Prompt", recommendation.getPrompt());
            if (clipboard != null) {
                clipboard.setPrimaryClip(clip);
                Toast.makeText(requireContext(), "Prompt copied to clipboard!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
