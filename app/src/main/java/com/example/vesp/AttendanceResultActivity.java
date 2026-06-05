package com.example.vesp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class AttendanceResultActivity extends AppCompatActivity {

    private ListView attendanceListView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attendance_result);

        attendanceListView = findViewById(R.id.attendanceListView);
        getSupportActionBar().hide();

        // Get the attendance data from the intent
        ArrayList<String> attendanceList = getIntent().getStringArrayListExtra("attendanceList");

        // Set up the ListView with attendance data
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, attendanceList);
        attendanceListView.setAdapter(adapter);
    }
}
