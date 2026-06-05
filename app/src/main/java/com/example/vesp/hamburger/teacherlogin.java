package com.example.vesp.hamburger;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.vesp.MainActivity;
import com.example.vesp.R;
import com.example.vesp.teacherdashboard.t1;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class teacherlogin extends AppCompatActivity {

    TextInputLayout username_var, pass_var;
    Button LoginBtn;
    public static String PREFS_NAME = "myPrefFiles";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teacherlogin);
        getSupportActionBar().hide();

        username_var = findViewById(R.id.teacheruname);   // username = "santosh kadam"
        pass_var = findViewById(R.id.teacherpassword);    // password = "Santosh123"
        LoginBtn = findViewById(R.id.trloginBtn);

        LoginBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String usernameInput = username_var.getEditText().getText().toString().trim().toLowerCase();
                String passwordInput = pass_var.getEditText().getText().toString().trim();

                if (usernameInput.isEmpty()) {
                    username_var.setError("Please enter username");
                    return;
                } else {
                    username_var.setError(null);
                }

                if (passwordInput.isEmpty()) {
                    pass_var.setError("Please enter password");
                    return;
                } else {
                    pass_var.setError(null);
                }

                // Reference: teacher -> course -> teacher name
                DatabaseReference rootRef = FirebaseDatabase.getInstance().getReference("teacher");

                rootRef.addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        boolean loginSuccess = false;

                        for (DataSnapshot courseSnapshot : snapshot.getChildren()) {
                            for (DataSnapshot teacherSnapshot : courseSnapshot.getChildren()) {
                                String firebaseUsername = teacherSnapshot.child("username").getValue(String.class);
                                String firebasePassword = teacherSnapshot.child("password").getValue(String.class);

                                if (firebaseUsername != null && firebaseUsername.toLowerCase().equals(usernameInput)) {
                                    if (firebasePassword != null && firebasePassword.equals(passwordInput)) {
                                        loginSuccess = true;
                                        Toast.makeText(teacherlogin.this, "Login Successful!", Toast.LENGTH_SHORT).show();

                                        SharedPreferences sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
                                        SharedPreferences.Editor editor = sharedPreferences.edit();
                                        editor.putBoolean("hasLoggedIn", true);
                                        editor.apply();

                                        Intent intent = new Intent(teacherlogin.this, t1.class);
                                        startActivity(intent);
                                        finish();
                                        break;
                                    } else {
                                        pass_var.setError("Incorrect password");
                                        return;
                                    }
                                }
                            }
                            if (loginSuccess) break;
                        }

                        if (!loginSuccess) {
                            username_var.setError("Username not found");
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Toast.makeText(teacherlogin.this, "Database error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }

    @Override
    public void onBackPressed() {
        Intent i = new Intent(teacherlogin.this, MainActivity.class);
        startActivity(i);
        super.onBackPressed();
    }
}
