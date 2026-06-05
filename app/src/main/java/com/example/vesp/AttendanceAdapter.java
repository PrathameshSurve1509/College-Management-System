package com.example.vesp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.RadioButton;
import android.widget.TextView;

import java.util.List;
import java.util.Map;

public class AttendanceAdapter extends BaseAdapter {

    private Context context;
    private List<String> studentsList;
    private Map<String, Boolean> attendanceMap;

    public AttendanceAdapter(Context context, List<String> studentsList, Map<String, Boolean> attendanceMap) {
        this.context = context;
        this.studentsList = studentsList;
        this.attendanceMap = attendanceMap;
    }

    @Override
    public int getCount() {
        return studentsList.size();
    }

    @Override
    public Object getItem(int position) {
        return studentsList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.attendance_list_item, parent, false);
        }

        TextView studentNameTextView = convertView.findViewById(R.id.studentNameTextView);
        RadioButton presentRadioButton = convertView.findViewById(R.id.presentRadioButton);
        RadioButton absentRadioButton = convertView.findViewById(R.id.absentRadioButton);

        String studentName = studentsList.get(position);
        studentNameTextView.setText(studentName);

        // Set default radio button state
        presentRadioButton.setChecked(false); // Ensure no button is checked by default
        absentRadioButton.setChecked(false); // Ensure no button is checked by default

        // Set the radio button state based on attendanceMap
        if (attendanceMap.containsKey(studentName)) {
            boolean isPresent = attendanceMap.get(studentName);
            presentRadioButton.setChecked(isPresent);
            absentRadioButton.setChecked(!isPresent);
        }

        // Handle radio button clicks
        presentRadioButton.setOnClickListener(v -> {
            attendanceMap.put(studentName, true);
            absentRadioButton.setChecked(false); // Uncheck Absent
        });

        absentRadioButton.setOnClickListener(v -> {
            attendanceMap.put(studentName, false);
            presentRadioButton.setChecked(false); // Uncheck Present
        });

        return convertView;
    }
}
