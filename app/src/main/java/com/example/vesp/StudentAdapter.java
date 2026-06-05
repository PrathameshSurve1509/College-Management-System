package com.example.vesp;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.StudentViewHolder> {

    private List<String> students;
    private Map<String, Boolean> attendanceMap = new HashMap<>();

    public StudentAdapter(List<String> students) {
        this.students = students;
        for (String student : students) {
            attendanceMap.put(student, false); // Default to absent
        }
    }

    @NonNull
    @Override
    public StudentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_student, parent, false);
        return new StudentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StudentViewHolder holder, int position) {
        String student = students.get(position);
        holder.studentNameTextView.setText(student);
        holder.attendanceCheckBox.setChecked(attendanceMap.get(student));

        holder.attendanceCheckBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            attendanceMap.put(student, isChecked); // Update attendance
        });
    }

    @Override
    public int getItemCount() {
        return students.size();
    }

    public Map<String, Boolean> getAttendanceMap() {
        return attendanceMap;
    }

    static class StudentViewHolder extends RecyclerView.ViewHolder {
        TextView studentNameTextView;
        CheckBox attendanceCheckBox;

        public StudentViewHolder(@NonNull View itemView) {
            super(itemView);
            studentNameTextView = itemView.findViewById(R.id.studentNameTextView);
            attendanceCheckBox = itemView.findViewById(R.id.attendanceCheckBox);

        }
    }
}
