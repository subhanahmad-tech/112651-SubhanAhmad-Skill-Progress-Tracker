package com.example.myskilltracker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    ArrayList<Skill> skills = new ArrayList<>();
    SkillAdapter adapter;
    ProgressBar overallProgressBar;
    TextView overallProgressText;
    Random random = new Random();
    Map<String, List<String>> roadmapDetails = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        setupRoadmapDetails();

        overallProgressBar = findViewById(R.id.overallProgressBar);
        overallProgressText = findViewById(R.id.overallProgressText);
        EditText nameInput = findViewById(R.id.skillInput);
        EditText categoryInput = findViewById(R.id.categoryInput);
        Button add = findViewById(R.id.addButton);
        Button roadmapBtn = findViewById(R.id.roadmapBtn);
        ListView list = findViewById(R.id.skillListView);

        adapter = new SkillAdapter(this, skills);
        list.setAdapter(adapter);

        add.setOnClickListener(v -> {
            String name = nameInput.getText().toString().trim();
            String category = categoryInput.getText().toString().trim();

            if (!name.isEmpty() && !category.isEmpty()) {
                List<String> steps = roadmapDetails.getOrDefault(name.toLowerCase(), 
                    Arrays.asList("Introduction", "Basic Setup", "Intermediate", "Advanced", "Projects", "Final Exam"));
                
                Skill newSkill = new Skill(name, category, 0, steps);
                skills.add(newSkill);
                adapter.notifyDataSetChanged();
                updateOverallProgress();
                
                showStartLearningDialog(newSkill);
                
                nameInput.setText("");
                categoryInput.setText("");
            } else {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            }
        });

        // Trigger learning dialog on item click
        list.setOnItemClickListener((parent, view, position, id) -> {
            Skill selectedSkill = skills.get(position);
            if (!selectedSkill.isCompleted()) {
                showRoadmapOptionsDialog(selectedSkill);
            } else {
                Toast.makeText(this, "🌟 " + selectedSkill.getName() + " is fully mastered!", Toast.LENGTH_SHORT).show();
            }
        });
        
        list.setOnItemLongClickListener((parent, view, position, id) -> {
            skills.remove(position);
            adapter.notifyDataSetChanged();
            updateOverallProgress();
            Toast.makeText(this, "Skill removed", Toast.LENGTH_SHORT).show();
            return true;
        });

        roadmapBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RoadmapActivity.class);
            startActivity(intent);
        });
        
        updateOverallProgress();
    }

    private void setupRoadmapDetails() {
        roadmapDetails.put("java", Arrays.asList("Month 1: Variables", "Month 2: OOPs", "Month 3: Collections", "Month 4: Threads", "Month 5: Spring", "Month 6: Projects"));
        roadmapDetails.put("python", Arrays.asList("Month 1: Basics", "Month 2: Lists/Dicts", "Month 3: Functions", "Month 4: Pandas", "Month 5: Django", "Month 6: AI"));
        roadmapDetails.put("android", Arrays.asList("Month 1: Kotlin", "Month 2: Layouts", "Month 3: Intents", "Month 4: APIs", "Month 5: Database", "Month 6: Compose"));
    }

    private void showStartLearningDialog(Skill skill) {
        new AlertDialog.Builder(this)
            .setTitle(skill.getName() + " Roadmap")
            .setMessage("Ready to start learning?\nClick 'Got it' to see your learning steps.")
            .setPositiveButton("Got it!", (dialog, which) -> {
                showRoadmapOptionsDialog(skill);
            })
            .show();
    }

    private void showRoadmapOptionsDialog(Skill skill) {
        List<String> steps = skill.getRoadmapSteps();
        String[] options = steps.toArray(new String[0]);

        new AlertDialog.Builder(this)
            .setTitle("Select Month to Complete: " + skill.getName())
            .setItems(options, (dialog, which) -> {
                // All options are operational
                if (which == skill.getCurrentStepIndex()) {
                    // Correct sequence (tarteeb)
                    skill.completeNextStep();
                    adapter.notifyDataSetChanged();
                    updateOverallProgress();
                    
                    Toast.makeText(this, "✅ Success! Completed: " + options[which] + "\nNew Progress: " + skill.getProgress() + "%", Toast.LENGTH_SHORT).show();
                    
                    // Re-open dialog to allow continuing to next step
                    if (!skill.isCompleted()) {
                        showRoadmapOptionsDialog(skill);
                    }
                } else if (which < skill.getCurrentStepIndex()) {
                    // Already finished
                    Toast.makeText(this, "ℹ️ " + options[which] + " is already done!", Toast.LENGTH_SHORT).show();
                    showRoadmapOptionsDialog(skill);
                } else {
                    // Trying to skip ahead
                    Toast.makeText(this, "🔒 Locked! Please complete Month " + (skill.getCurrentStepIndex() + 1) + " first.", Toast.LENGTH_SHORT).show();
                    showRoadmapOptionsDialog(skill);
                }
            })
            .setNegativeButton("Dashboard", null)
            .show();
    }

    private void updateOverallProgress() {
        if (skills.isEmpty()) {
            overallProgressBar.setProgress(0);
            overallProgressText.setText("0%");
            return;
        }
        int totalProgress = 0;
        for (Skill s : skills) totalProgress += s.getProgress();
        int averageProgress = totalProgress / skills.size();
        overallProgressBar.setProgress(averageProgress);
        overallProgressText.setText(averageProgress + "%");
    }
}
