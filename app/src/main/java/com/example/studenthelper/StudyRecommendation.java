package com.example.studenthelper;

public class StudyRecommendation {
    private final String mode;
    private final String reason;
    private final String prompt;

    public StudyRecommendation(String mode, String reason, String prompt) {
        this.mode = mode;
        this.reason = reason;
        this.prompt = prompt;
    }

    public String getMode() {
        return mode;
    }

    public String getReason() {
        return reason;
    }

    public String getPrompt() {
        return prompt;
    }
}
