package com.example.notesshareapp;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;

public class UploadActivity extends AppCompatActivity {

    TextInputEditText title, subject, pdfLink;
    Spinner categorySpinner; // ✅ Spinner
    Button uploadBtn;

    FirebaseFirestore db;
    FirebaseAuth auth;

    String[] options = {"All", "AI", "DSBDA", "SMA", "WT", "Internship"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_upload);

        title = findViewById(R.id.title);
        subject = findViewById(R.id.sub);
        pdfLink = findViewById(R.id.pdfLink);
        categorySpinner = findViewById(R.id.categorySpinner);
        uploadBtn = findViewById(R.id.uploadBtn);

        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();

        // ✅ SET SPINNER DATA
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                options
        );
        categorySpinner.setAdapter(adapter);

        uploadBtn.setOnClickListener(v -> saveNote());
    }

    private void saveNote() {

        String noteTitle = title.getText() != null ? title.getText().toString().trim() : "";
        String noteSubject = subject.getText() != null ? subject.getText().toString().trim() : "";
        String link = pdfLink.getText() != null ? pdfLink.getText().toString().trim() : "";
        String noteCategory = categorySpinner.getSelectedItem().toString(); // ✅ Spinner value

        if (noteTitle.isEmpty()) {
            title.setError("Enter title");
            return;
        }

        if (noteSubject.isEmpty()) {
            subject.setError("Enter subject");
            return;
        }

        if (noteCategory.equals("Select Category")) {
            Toast.makeText(this, "Please select category", Toast.LENGTH_SHORT).show();
            return;
        }

        if (link.isEmpty()) {
            pdfLink.setError("Paste PDF link");
            return;
        }

        if (auth.getCurrentUser() == null) {
            Toast.makeText(this, "User not logged in", Toast.LENGTH_SHORT).show();
            return;
        }

        uploadBtn.setEnabled(false);

        HashMap<String, Object> map = new HashMap<>();
        map.put("title", noteTitle);
        map.put("subject", noteSubject);
        map.put("url", link);
        map.put("user", auth.getCurrentUser().getUid());
        map.put("category", noteCategory); // ✅ SAVE CATEGORY

        db.collection("notes")
                .add(map)
                .addOnSuccessListener(documentReference -> {
                    Toast.makeText(this, "Note Uploaded ✅", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .addOnFailureListener(e -> {
                    uploadBtn.setEnabled(true);
                    Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}