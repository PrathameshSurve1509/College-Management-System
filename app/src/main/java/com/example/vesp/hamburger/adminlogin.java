package com.example.vesp.hamburger;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.vesp.MainActivity;
import com.example.vesp.R;
import com.example.vesp.admindashboard.d1;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

public class adminlogin extends AppCompatActivity {

    TextInputLayout username_var, pass_var;
    Button LoginBtn;

    FirebaseDatabase firebaseDatabase;
    DatabaseReference databaseReference;

    public static String PREFS_NAME = "myPrefFiles";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adminlogin);

        username_var = findViewById(R.id.UsernameField);
        pass_var = findViewById(R.id.PasswordField);
        LoginBtn = findViewById(R.id.loginBtn);

        // Hide ActionBar safely
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // Initialize Firebase
        firebaseDatabase = FirebaseDatabase.getInstance();
        databaseReference = firebaseDatabase.getReference("admin");

        // Make sure default admin exists
        addDefaultCredentials();

        // Login button
        LoginBtn.setOnClickListener(view -> {

            String username = username_var.getEditText().getText().toString().trim();
            String password = pass_var.getEditText().getText().toString().trim();

            // Validate username
            if (username.isEmpty()) {
                username_var.setError("Please enter username");
                return;
            } else {
                username_var.setError(null);
            }

            // Validate password
            if (password.isEmpty()) {
                pass_var.setError("Please enter password");
                return;
            } else {
                pass_var.setError(null);
            }

            // Check Firebase
            checkAdminLogin(username, password);
        });
    }

    private void checkAdminLogin(String username, String password) {

        Query query = databaseReference
                .orderByChild("username")
                .equalTo(username);

        query.addListenerForSingleValueEvent(new ValueEventListener() {

            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                if (!snapshot.exists()) {

                    username_var.setError("Username does not exist");

                    Toast.makeText(
                            adminlogin.this,
                            "Username not found in Firebase",
                            Toast.LENGTH_LONG
                    ).show();

                    return;
                }

                boolean loginSuccessful = false;

                // Loop through matching admin records
                for (DataSnapshot adminSnapshot : snapshot.getChildren()) {

                    String firebaseUsername =
                            adminSnapshot.child("username").getValue(String.class);

                    String firebasePassword =
                            adminSnapshot.child("password").getValue(String.class);

                    if (firebaseUsername != null
                            && firebasePassword != null
                            && firebaseUsername.equals(username)
                            && firebasePassword.equals(password)) {

                        loginSuccessful = true;
                        break;
                    }
                }

                if (loginSuccessful) {

                    username_var.setError(null);
                    pass_var.setError(null);

                    Toast.makeText(
                            adminlogin.this,
                            "Login Successfully!",
                            Toast.LENGTH_SHORT
                    ).show();

                    // Save login status
                    SharedPreferences sharedPreferences =
                            getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

                    SharedPreferences.Editor editor =
                            sharedPreferences.edit();

                    editor.putBoolean("hasLoggedInadmin", true);
                    editor.apply();

                    // Open Admin Dashboard
                    Intent intent =
                            new Intent(adminlogin.this, d1.class);

                    startActivity(intent);
                    finish();

                } else {

                    pass_var.setError("Password could not match!");

                    Toast.makeText(
                            adminlogin.this,
                            "Incorrect password",
                            Toast.LENGTH_LONG
                    ).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

                Toast.makeText(
                        adminlogin.this,
                        "Firebase Error: " + error.getMessage(),
                        Toast.LENGTH_LONG
                ).show();
            }
        });
    }

    private void addDefaultCredentials() {

        final String defaultUsername = "admin";
        final String defaultPassword = "password123";

        Query query = databaseReference
                .orderByChild("username")
                .equalTo(defaultUsername);

        query.addListenerForSingleValueEvent(new ValueEventListener() {

            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                if (!snapshot.exists()) {

                    DatabaseReference newUser =
                            databaseReference.child(defaultUsername);

                    newUser.child("username")
                            .setValue(defaultUsername);

                    newUser.child("password")
                            .setValue(defaultPassword);

                    Toast.makeText(
                            adminlogin.this,
                            "Default admin account created",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

                Toast.makeText(
                        adminlogin.this,
                        "Firebase Error: " + error.getMessage(),
                        Toast.LENGTH_LONG
                ).show();
            }
        });
    }

    @Override
    public void onBackPressed() {

        Intent intent =
                new Intent(adminlogin.this, MainActivity.class);

        startActivity(intent);

        super.onBackPressed();
    }
}