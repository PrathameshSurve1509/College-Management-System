package com.example.vesp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.NavigationUI;

import com.example.vesp.admindashboard.d1;
import com.example.vesp.hamburger.adminlogin;
import com.example.vesp.hamburger.studentlogin;
import com.example.vesp.hamburger.teacherlogin;
import com.example.vesp.studentdashboard.s1;
import com.example.vesp.teacherdashboard.t1;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    public DrawerLayout drawerLayout;
    public ActionBarDrawerToggle actionBarDrawerToggle;
    NavigationView navigationView;
    NavController navcontroller;
    BottomNavigationView btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Default to light mode
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        drawerLayout = findViewById(R.id.drawer);
        btn = findViewById(R.id.btmnavi);
        actionBarDrawerToggle = new ActionBarDrawerToggle(this, drawerLayout, R.string.nav_open, R.string.nav_close);
        drawerLayout.addDrawerListener(actionBarDrawerToggle);
        actionBarDrawerToggle.syncState();

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        navcontroller = Navigation.findNavController(MainActivity.this, R.id.fragment);
        NavigationUI.setupWithNavController(btn, navcontroller);

        navigationView = findViewById(R.id.navigation1);
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {

                Intent intent = null; // Declare intent once

                switch (item.getItemId()) {
                    case R.id.adminlid:
                        SharedPreferences sharedPreferences = getSharedPreferences(adminlogin.PREFS_NAME, MODE_PRIVATE);
                        boolean hasLoggedIn = sharedPreferences.getBoolean("hasLoggedIn", false);

                        if (hasLoggedIn) {
                            intent = new Intent(MainActivity.this, d1.class);
                        } else {
                            intent = new Intent(MainActivity.this, adminlogin.class);
                        }
                        break;

                    case R.id.teacherlid:
                        SharedPreferences sharedPreferences2 = getSharedPreferences(teacherlogin.PREFS_NAME, MODE_PRIVATE);
                        boolean hasLoggedIn2 = sharedPreferences2.getBoolean("hasLoggedIn", false);

                        if (hasLoggedIn2) {
                            intent = new Intent(MainActivity.this, t1.class);
                        } else {
                            intent = new Intent(MainActivity.this, teacherlogin.class);
                        }
                        break;

                    case R.id.studentlid:
                        SharedPreferences sharedPreferences3 = getSharedPreferences(studentlogin.PREFS_NAME, MODE_PRIVATE);
                        boolean hasLoggedIn3 = sharedPreferences3.getBoolean("hasLoggedIn", false);

                        if (hasLoggedIn3) {
                            intent = new Intent(MainActivity.this, s1.class);
                        } else {
                            intent = new Intent(MainActivity.this, studentlogin.class);
                        }
                        break;


                    case R.id.websiteid:
                        // Open website link
                        Toast.makeText(MainActivity.this, "Website", Toast.LENGTH_SHORT).show();
                        intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.watumull.edu/2024/WIShowPageContent2ColSBMenu1.php?id=Swatch%20Bharat"));
                        break;

//                    case R.id.themeid:
//                        // Get the current night mode from the system configuration
//                        int nightModeFlags = getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
//
//                        if (nightModeFlags == Configuration.UI_MODE_NIGHT_YES) {
//                            // Currently in Dark Mode, switch to Light Mode
//                            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
//                            Toast.makeText(MainActivity.this, "Light Mode Enabled", Toast.LENGTH_SHORT).show();
//                        } else {
//                            // Currently in Light Mode, switch to Dark Mode
//                            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
//                            Toast.makeText(MainActivity.this, "Dark Mode Enabled", Toast.LENGTH_SHORT).show();
//                        }
//
//                        // Recreate the activity to apply the new theme
//                        recreate();
//                        break;



                    case R.id.developersid:
                        // Open Developer Activity
                        Intent i = new Intent(MainActivity.this, DeveloperActivity.class);
                        startActivity(i);
                        break;


                    case R.id.paperid:
                        Intent in = new Intent(MainActivity.this,PreviousPaperActivity.class);
                        startActivity(in);
                        break;

                    case R.id.shareid:
                        String url = "https://drive.google.com/file/d/1B51bLwhNc9nhWcREW5A_9i2kR80JfwlS/view?usp=drive_link";

                        Intent shareIntent = new Intent(Intent.ACTION_SEND);
                        shareIntent.setType("text/plain");  // Specify the data type
                        shareIntent.putExtra(Intent.EXTRA_TEXT, url);  // Add the URL to the intent
                        startActivity(Intent.createChooser(shareIntent, "Share link using"));


                }

                if (intent != null) {
                    startActivity(intent);
                    finish(); // Close the activity if moving to a new screen
                }

                drawerLayout.closeDrawer(GravityCompat.START);
                return true;
            }
        });
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (actionBarDrawerToggle.onOptionsItemSelected(item)) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
