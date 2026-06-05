package com.example.vesp.studentdashboard;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.vesp.R;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class View_attendence extends AppCompatActivity {

    private Spinner branchSpinner, semesterSpinner, subjectSpinner;
    private TextView attendanceTextView;
    private Button viewAttendanceButton;
    private DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_attendence);

        branchSpinner = findViewById(R.id.branchSpinner);
        semesterSpinner = findViewById(R.id.semesterSpinner);
        subjectSpinner = findViewById(R.id.subjectSpinner);
        attendanceTextView = findViewById(R.id.attendanceView);
        viewAttendanceButton = findViewById(R.id.viewAttendanceButton);
        getSupportActionBar().hide();

        databaseReference = FirebaseDatabase.getInstance().getReference();

        // Populate branch spinner
        populateBranchSpinner();

        branchSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedBranch = parent.getItemAtPosition(position).toString();
                populateSemesterSpinner(selectedBranch);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        semesterSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedBranch = branchSpinner.getSelectedItem().toString();
                populateSubjectSpinner(selectedBranch, parent.getItemAtPosition(position).toString());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        viewAttendanceButton.setOnClickListener(v -> fetchAttendance());
    }

    private void populateBranchSpinner() {
        // Sample branches, replace with your actual branch data
        String[] branches = {"Computer", "Civil"};
        ArrayAdapter<String> branchAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, branches);
        branchAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        branchSpinner.setAdapter(branchAdapter);
    }

    private void populateSemesterSpinner(String branch) {
        // Sample semesters, replace with your actual semester data
        String[] semesters = {"Semester 1", "Semester 2", "Semester 3", "Semester 4", "Semester 5", "Semester 6", "Semester 7", "Semester 8"};
        ArrayAdapter<String> semesterAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, semesters);
        semesterAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        semesterSpinner.setAdapter(semesterAdapter);
    }

    private void populateSubjectSpinner(String branch, String semester) {
        databaseReference.child("Attendance").child(branch).child(semester)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        List<String> subjects = new ArrayList<>();
                        for (DataSnapshot subjectSnapshot : snapshot.getChildren()) {
                            // Each child under semester will be a subject
                            subjects.add(subjectSnapshot.getKey());
                        }

                        // Populate the subject spinner
                        ArrayAdapter<String> subjectAdapter = new ArrayAdapter<>(View_attendence.this, android.R.layout.simple_spinner_item, subjects);
                        subjectAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                        subjectSpinner.setAdapter(subjectAdapter);
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Toast.makeText(View_attendence.this, "Failed to load subjects.", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void fetchAttendance() {
        String branch = branchSpinner.getSelectedItem().toString();
        String semester = semesterSpinner.getSelectedItem().toString();
        String subject = subjectSpinner.getSelectedItem().toString(); // Selected subject

        // Fetch attendance based on branch, semester, and subject
        databaseReference.child("Attendance").child(branch).child(semester).child(subject)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        StringBuilder attendanceBuilder = new StringBuilder();
                        for (DataSnapshot dateSnapshot : snapshot.getChildren()) {
                            String date = dateSnapshot.getKey();
                            attendanceBuilder.append("Date: ").append(date).append("\n");
                            for (DataSnapshot studentSnapshot : dateSnapshot.getChildren()) {
                                String studentName = studentSnapshot.getKey();
                                String status = studentSnapshot.getValue(String.class);
                                attendanceBuilder.append(studentName).append(" - ").append(status).append("\n");
                            }
                            attendanceBuilder.append("\n");
                        }
                        attendanceTextView.setText(attendanceBuilder.toString());
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Toast.makeText(View_attendence.this, "Failed to load attendance.", Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
