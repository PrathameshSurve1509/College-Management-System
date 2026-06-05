package com.example.vesp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class PreviousPaperActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_previous_paper);


        Button btnCivil = findViewById(R.id.btn_civil);
        Button btnComputer = findViewById(R.id.btn_computer);
        getSupportActionBar().hide();

        btnCivil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Open Civil Engineering Drive link
                String civilDriveLink = "https://drive.google.com/drive/folders/1JZgUF9T8maTYyQvOePOgEZYSJkT3cYLv?usp=drive_link ";
                openDriveLink(civilDriveLink);
            }
        });


        btnComputer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Open Computer Engineering Drive link
                String computerDriveLink = "https://drive.google.com/drive/folders/1JZqGeObyXBEfz5X19LOT4au2r8kc5YXQ?usp=drive_link";
                openDriveLink(computerDriveLink);
            }
        });
    }


    private void openDriveLink(String url) {
        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setData(Uri.parse(url));
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        }
    }
}
