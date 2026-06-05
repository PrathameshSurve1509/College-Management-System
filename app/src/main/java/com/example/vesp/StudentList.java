package com.example.vesp;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.ListView;
import android.widget.RadioButton;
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
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudentList extends AppCompatActivity {

    private ListView studentListView;
    private Button submitAttendanceButton, pickDateButton;
    private TextView subjectTextView, selectedDateTextView;
    private DatabaseReference databaseReference;
    private List<String> studentsList;
    private Map<String, Boolean> attendanceMap; // Attendance map to track presence
    private String selectedDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_list);

        studentListView = findViewById(R.id.studentListView);
        submitAttendanceButton = findViewById(R.id.submitAttendanceButton);
        pickDateButton = findViewById(R.id.pickDateButton);
        selectedDateTextView = findViewById(R.id.selectedDateTextView);
        subjectTextView = findViewById(R.id.subjectTextView);
        getSupportActionBar().hide();

        databaseReference = FirebaseDatabase.getInstance().getReference();
        attendanceMap = new HashMap<>();

        String branch = getIntent().getStringExtra("branch");
        String semester = getIntent().getStringExtra("semester");
        String subject = getIntent().getStringExtra("subject");

        subjectTextView.setText("Subject: " + subject);

        // Set up DatePicker dialog on pickDateButton click
        pickDateButton.setOnClickListener(v -> showDatePicker());

        // Fetch students list
        fetchStudents(branch, semester);

        // Handle submission of attendance
        submitAttendanceButton.setOnClickListener(v -> {
            if (selectedDate == null) {
                Toast.makeText(this, "Please select a date", Toast.LENGTH_SHORT).show();
                return;
            }
            submitAttendance(branch, semester, subject, selectedDate);
        });
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this, (view, year1, month1, dayOfMonth) -> {
            selectedDate = dayOfMonth + "-" + (month1 + 1) + "-" + year1;
            selectedDateTextView.setText("Date: " + selectedDate);
        }, year, month, day);
        datePickerDialog.show();
    }

    private void fetchStudents(String branch, String semester) {
        databaseReference.child("Students").child(branch).child(semester)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        studentsList = new ArrayList<>();
                        for (DataSnapshot studentSnapshot : snapshot.getChildren()) {
                            String studentName = studentSnapshot.child("name").getValue(String.class);
                            studentsList.add(studentName);
                            attendanceMap.put(studentName, false); // Initialize with false
                        }
                        AttendanceAdapter adapter = new AttendanceAdapter(StudentList.this, studentsList, attendanceMap);
                        studentListView.setAdapter(adapter);
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Toast.makeText(StudentList.this, "Failed to load students.", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void submitAttendance(String branch, String semester, String subject, String date) {
        DatabaseReference attendanceRef = databaseReference.child("Attendance").child(branch).child(semester).child(subject).child(date);

        for (String studentName : attendanceMap.keySet()) {
            Boolean isPresent = attendanceMap.get(studentName);
            attendanceRef.child(studentName).setValue(isPresent ? "Present" : "Absent");
        }

        Toast.makeText(this, "Attendance marked successfully!", Toast.LENGTH_SHORT).show();
        finish();
    }
}
