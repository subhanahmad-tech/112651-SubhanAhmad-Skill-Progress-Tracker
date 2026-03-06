package com.example.myskilltracker;

import java.util.ArrayList;
import java.util.List;

public class Skill {
    private String name;
    private String category;
    private int progress; 
    private List<String> roadmapSteps;
    private int currentStepIndex = 0;
    // Defined progress weights for 6 months to make them different
    private final int[] stepIncrements = {10, 15, 20, 15, 20, 20}; 

    public Skill(String name, String category, int progress, List<String> roadmapSteps) {
        this.name = name;
        this.category = category;
        this.progress = progress;
        this.roadmapSteps = roadmapSteps != null ? roadmapSteps : new ArrayList<>();
    }

    public String getName() { return name; }
    public String getCategory() { return category; }
    public int getProgress() { return progress; }
    public List<String> getRoadmapSteps() { return roadmapSteps; }
    public int getCurrentStepIndex() { return currentStepIndex; }
    
    public void setProgress(int progress) {
        this.progress = Math.min(100, Math.max(0, progress));
    }

    public boolean isCompleted() {
        return currentStepIndex >= roadmapSteps.size() || progress >= 100;
    }

    public void completeNextStep() {
        if (currentStepIndex < roadmapSteps.size()) {
            // Use weighted increments if available, else default to equal split
            if (currentStepIndex < stepIncrements.length) {
                this.progress += stepIncrements[currentStepIndex];
            } else {
                this.progress += 100 / roadmapSteps.size();
            }
            currentStepIndex++;
            if (this.progress > 100) this.progress = 100;
        }
    }

    public String getCurrentStepName() {
        if (currentStepIndex < roadmapSteps.size()) {
            return roadmapSteps.get(currentStepIndex);
        }
        return "Mastered!";
    }

    public String getMonthStatus() {
        if (isCompleted()) return "Skill Mastered!";
        return "Completed Month " + currentStepIndex + " | Next: Month " + (currentStepIndex + 1);
    }
}
