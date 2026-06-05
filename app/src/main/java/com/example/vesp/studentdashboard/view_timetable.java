package com.example.vesp.studentdashboard;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vesp.R;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class view_timetable extends AppCompatActivity {

    Spinner spinnerSemester, spinnerDivision, spinnerDay;
    RecyclerView recyclerViewTimetable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_timetable);

        spinnerSemester = findViewById(R.id.spinnerSemester);
        spinnerDivision = findViewById(R.id.spinnerDivision);
        spinnerDay = findViewById(R.id.spinnerDay);
        recyclerViewTimetable = findViewById(R.id.recyclerViewTimetable);

        recyclerViewTimetable.setLayoutManager(new LinearLayoutManager(this));

        // Semester Spinner
        ArrayAdapter<String> semesterAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,
                new String[]{"Semester 1", "Semester 2", "Semester 3", "Semester 4",
                        "Semester 5", "Semester 6", "Semester 7", "Semester 8"});
        semesterAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSemester.setAdapter(semesterAdapter);

        // Division Spinner
        ArrayAdapter<String> divisionAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,
                new String[]{"Division A", "Division B"});
        divisionAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDivision.setAdapter(divisionAdapter);

        // Day Spinner
        ArrayAdapter<String> dayAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,
                new String[]{"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"});
        dayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDay.setAdapter(dayAdapter);

        // Listener
        AdapterView.OnItemSelectedListener listener = new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                loadTimetable();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        };

        spinnerSemester.setOnItemSelectedListener(listener);
        spinnerDivision.setOnItemSelectedListener(listener);
        spinnerDay.setOnItemSelectedListener(listener);
    }

    private void loadTimetable() {
        String selectedSemester = spinnerSemester.getSelectedItem().toString();
        String selectedDivision = spinnerDivision.getSelectedItem().toString();
        String selectedDay = spinnerDay.getSelectedItem().toString();

        DatabaseReference timetableRef = FirebaseDatabase.getInstance().getReference()
                .child("Computer")
                .child(selectedSemester)
                .child(selectedDivision)
                .child(selectedDay);

        timetableRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                if (!dataSnapshot.exists()) {
                    Toast.makeText(view_timetable.this, "No timetable available", Toast.LENGTH_SHORT).show();
                    recyclerViewTimetable.setAdapter(null);
                    return;
                }

                Map<String, String> timeMap = new HashMap<>();

                for (DataSnapshot slotSnapshot : dataSnapshot.getChildren()) {
                    String time = slotSnapshot.getKey(); // e.g., "10:00 AM to 10:45 AM"
                    String subject = slotSnapshot.getValue(String.class);
                    timeMap.put(time, subject);
                }

                // Sort entries by time
                List<Map.Entry<String, String>> sortedEntries = new ArrayList<>(timeMap.entrySet());
                SimpleDateFormat sdf = new SimpleDateFormat("hh:mm a", Locale.US);

                Collections.sort(sortedEntries, new Comparator<Map.Entry<String, String>>() {
                    @Override
                    public int compare(Map.Entry<String, String> e1, Map.Entry<String, String> e2) {
                        try {
                            Date d1 = sdf.parse(e1.getKey().split(" to ")[0]);
                            Date d2 = sdf.parse(e2.getKey().split(" to ")[0]);
                            return d1.compareTo(d2);
                        } catch (Exception e) {
                            return e1.getKey().compareTo(e2.getKey()); // fallback
                        }
                    }
                });

                List<String> timetableList = new ArrayList<>();
                timetableList.add("📅 " + selectedDay);

                for (Map.Entry<String, String> entry : sortedEntries) {
                    timetableList.add("🕒 " + entry.getKey() + " → " + entry.getValue());
                }

                recyclerViewTimetable.setAdapter(new TimetableListAdapter(timetableList));
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                Toast.makeText(view_timetable.this, "Failed to load timetable", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // RecyclerView Adapter
    class TimetableListAdapter extends RecyclerView.Adapter<TimetableListAdapter.ViewHolder> {
        List<String> data;

        public TimetableListAdapter(List<String> data) {
            this.data = data;
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            TextView textView;

            public ViewHolder(TextView itemView) {
                super(itemView);
                textView = itemView;
            }
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            TextView tv = new TextView(view_timetable.this);
            tv.setLayoutParams(new RecyclerView.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT));
            tv.setPadding(30, 20, 30, 20);
            return new ViewHolder(tv);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            holder.textView.setText(data.get(position));
        }

        @Override
        public int getItemCount() {
            return data.size();
        }
    }
}
