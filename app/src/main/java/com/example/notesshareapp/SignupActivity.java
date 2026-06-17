package com.example.notesshareapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;

public class SignupActivity extends AppCompatActivity {

    TextInputEditText email, password, confirmPassword;
    Button signupBtn;
    TextView goToLogin;

    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        FirebaseApp.initializeApp(this);

        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        confirmPassword = findViewById(R.id.confirmPassword);
        signupBtn = findViewById(R.id.signupBtn);
        goToLogin = findViewById(R.id.goToLogin);

        auth = FirebaseAuth.getInstance();

        signupBtn.setOnClickListener(v -> registerUser());

        goToLogin.setOnClickListener(v -> {
            Intent intent = new Intent(SignupActivity.this, LoginActivity.class);
            startActivity(intent);
        });
    }

    private void registerUser() {

        String userEmail = email.getText().toString().trim();
        String userPass = password.getText().toString().trim();
        String confirmPass = confirmPassword.getText().toString().trim();

        if (userEmail.isEmpty()) {
            email.setError("Enter email");
            return;
        }

        if (userPass.isEmpty()) {
            password.setError("Enter password");
            return;
        }

        if (userPass.length() < 6) {
            password.setError("Password must be 6+ characters");
            return;
        }

        if (!userPass.equals(confirmPass)) {
            confirmPassword.setError("Passwords do not match");
            return;
        }

        auth.createUserWithEmailAndPassword(userEmail, userPass)
                .addOnSuccessListener(authResult -> {
                    Toast.makeText(this, "Account Created", Toast.LENGTH_SHORT).show();

                    // ✅ Better navigation
                    startActivity(new Intent(SignupActivity.this, LoginActivity.class));
                    finish();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}