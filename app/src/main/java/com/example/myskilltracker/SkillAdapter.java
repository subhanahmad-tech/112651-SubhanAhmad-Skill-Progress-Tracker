package com.example.myskilltracker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ProgressBar;
import android.widget.TextView;
import java.util.ArrayList;

public class SkillAdapter extends ArrayAdapter<Skill> {
    public SkillAdapter(Context context, ArrayList<Skill> skills) {
        super(context, 0, skills);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Skill skill = getItem(position);
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.skill_item, parent, false);
        }

        TextView nameText = convertView.findViewById(R.id.skillNameText);
        TextView categoryText = convertView.findViewById(R.id.skillCategoryText);
        ProgressBar progressBar = convertView.findViewById(R.id.skillProgressBar);
        TextView progressText = convertView.findViewById(R.id.skillProgressText);

        nameText.setText(skill.getName());
        categoryText.setText(skill.getCategory());
        progressBar.setProgress(skill.getProgress());
        progressText.setText(skill.getProgress() + "%");

        return convertView;
    }
}
