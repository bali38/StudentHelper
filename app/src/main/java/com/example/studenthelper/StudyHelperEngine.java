package com.example.studenthelper;

public class StudyHelperEngine {

    public static StudyRecommendation recommend(String topic, int expertise, String subjectName) {
        String lowerTopic = topic != null ? topic.toLowerCase() : "";

        String mode;
        String modeReason;

        // Keyword matching
        if (lowerTopic.contains("solve") || lowerTopic.contains("numerical") || lowerTopic.contains("code") || lowerTopic.contains("calculation") || lowerTopic.contains("problem")) {
            mode = "Step-by-step solver";
            modeReason = "The topic mentions problem solving, code, or numerical calculation.";
        } else if (lowerTopic.contains("theory") || lowerTopic.contains("concept") || lowerTopic.contains("define") || lowerTopic.contains("what is") || lowerTopic.contains("introduction")) {
            mode = "Explain simply";
            modeReason = "The topic focuses on foundational theory, definitions, or conceptual understanding.";
        } else if (lowerTopic.contains("exam") || lowerTopic.contains("revise") || lowerTopic.contains("test") || lowerTopic.contains("quiz") || lowerTopic.contains("practice")) {
            mode = "Quiz me";
            modeReason = "The topic indicates exam prep, testing, or active revision.";
        } else if (lowerTopic.contains("chapter") || lowerTopic.contains("long") || lowerTopic.contains("summary") || lowerTopic.contains("article") || lowerTopic.contains("text")) {
            mode = "Summarize";
            modeReason = "The topic refers to a lengthy chapter, reading material, or text summary.";
        } else if (lowerTopic.contains("memorize") || lowerTopic.contains("terms") || lowerTopic.contains("vocabulary") || lowerTopic.contains("formulas") || lowerTopic.contains("facts")) {
            mode = "Flashcards";
            modeReason = "The topic emphasizes memorizing terms, formulas, or key facts.";
        } else {
            mode = "Explain simply";
            modeReason = "Defaulting to conceptual explanation for a general study topic.";
        }

        // Expertise level adjustment
        String expertiseLevel;
        if (expertise < 40) {
            expertiseLevel = "beginner level (keep explanations foundational and clear)";
        } else if (expertise <= 70) {
            expertiseLevel = "intermediate level (include practical examples and context)";
        } else {
            expertiseLevel = "advanced level (dive deep into edge cases, nuances, and advanced applications)";
        }

        String subjectContext = (subjectName != null && !subjectName.isEmpty() && !subjectName.equals("None"))
                ? " for the subject " + subjectName : "";

        String prompt = "Act as an expert study tutor. I am studying \"" + topic + "\"" + subjectContext + ". " +
                "My current expertise level is " + expertise + "% (" + expertiseLevel + "). " +
                "Please use the \"" + mode + "\" approach to help me master this topic effectively.";

        String reason = modeReason + " Furthermore, since your expertise is at " + expertise + "% (" + expertiseLevel.split(" ")[0] + "), the guidance will be tailored accordingly.";

        return new StudyRecommendation(mode, reason, prompt);
    }
}
