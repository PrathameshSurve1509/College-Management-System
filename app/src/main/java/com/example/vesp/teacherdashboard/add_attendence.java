package com.example.vesp.teacherdashboard;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.vesp.R;
import com.example.vesp.StudentList;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class add_attendence extends AppCompatActivity {

    private Spinner spinnerBranch, spinnerSemester, spinnerSubjects;
    private Button submitButton;
    private DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_attendence);

        spinnerBranch = findViewById(R.id.branchSpinner);
        spinnerSemester = findViewById(R.id.semesterSpinner);
        spinnerSubjects = findViewById(R.id.subjectSpinner);
        submitButton = findViewById(R.id.submitButton);
        getSupportActionBar().hide();

        databaseReference = FirebaseDatabase.getInstance().getReference();

        // Populate branch spinner
        String[] branches = {"Civil", "Computer"};
        ArrayAdapter<String> branchAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, branches);
        branchAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerBranch.setAdapter(branchAdapter);

        // Set up listener for branch selection
        spinnerBranch.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedBranch = branches[position];
                populateSemesters(selectedBranch);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        // Set up listener for semester selection
        spinnerSemester.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedBranch = spinnerBranch.getSelectedItem().toString();
                String selectedSemester = spinnerSemester.getSelectedItem().toString();
                fetchSubjects(selectedBranch, selectedSemester);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        // Set up listener for submit button
        submitButton.setOnClickListener(v -> {
            String selectedBranch = spinnerBranch.getSelectedItem().toString();
            String selectedSemester = spinnerSemester.getSelectedItem().toString();
            String selectedSubject = spinnerSubjects.getSelectedItem().toString();
            launchMarkAttendanceActivity(selectedBranch, selectedSemester, selectedSubject);
        });
    }

    private void populateSemesters(String branch) {
        String[] semesters = {
                "Semester 1", "Semester 2", "Semester 3",
                "Semester 4", "Semester 5", "Semester 6",
                "Semester 7", "Semester 8"
        };

        ArrayAdapter<String> semesterAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, semesters);
        semesterAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSemester.setAdapter(semesterAdapter);
    }

    private void fetchSubjects(String branch, String semester) {
        databaseReference.child("Subjects").child(branch).child(semester)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        List<String> subjectsList = new ArrayList<>();
                        for (DataSnapshot subjectSnapshot : snapshot.getChildren()) {
                            String subjectName = subjectSnapshot.getValue(String.class);
                            subjectsList.add(subjectName);
                        }
                        ArrayAdapter<String> subjectAdapter = new ArrayAdapter<>(add_attendence.this, android.R.layout.simple_spinner_item, subjectsList);
                        spinnerSubjects.setAdapter(subjectAdapter);
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Toast.makeText(add_attendence.this, "Failed to load subjects.", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void launchMarkAttendanceActivity(String branch, String semester, String subject) {
        Intent intent = new Intent(add_attendence.this,StudentList.class);
        intent.putExtra("branch", branch);
        intent.putExtra("semester", semester);
        intent.putExtra("subject", subject);
        startActivity(intent);
    }
}