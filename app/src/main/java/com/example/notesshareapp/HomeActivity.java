package com.example.notesshareapp;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import android.widget.Button;

import com.google.firebase.auth.FirebaseAuth;

public class HomeActivity extends AppCompatActivity {

    Button uploadBtn, viewBtn, myNotesBtn, logoutBtn;
    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        uploadBtn = findViewById(R.id.uploadBtn);
        viewBtn = findViewById(R.id.viewBtn);
        myNotesBtn = findViewById(R.id.myNotesBtn);
        logoutBtn = findViewById(R.id.logoutBtn);

        auth = FirebaseAuth.getInstance();

        logoutBtn.setOnClickListener(v -> {

            new android.app.AlertDialog.Builder(this)
                    .setTitle("Logout")
                    .setMessage("Do you want to logout?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        auth.signOut();
                        startActivity(new Intent(this, LoginActivity.class));
                        finish();
                    })
                    .setNegativeButton("No", null)
                    .show();
        });

        uploadBtn.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, UploadActivity.class));
        });

        viewBtn.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, ViewNotesActivity.class);
            intent.putExtra("mode", "all");
            startActivity(intent);
        });

        myNotesBtn.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, ViewNotesActivity.class);
            intent.putExtra("mode", "my");
            startActivity(intent);
        });
    }

    // 🚪 Exit App Alert
    @Override
    public void onBackPressed() {

        new android.app.AlertDialog.Builder(this)
                .setTitle("Exit App")
                .setMessage("Are you sure you want to exit?")
                .setPositiveButton("Exit", (dialog, which) -> {
                    finishAffinity(); // close app
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}