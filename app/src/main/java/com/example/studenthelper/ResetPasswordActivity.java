package com.example.studenthelper;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class ResetPasswordActivity extends AppCompatActivity {

    private TextInputEditText passwordEditText;
    private TextInputEditText confirmPasswordEditText;
    private AuthManager authManager;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        authManager = new AuthManager(this);
        userEmail = getIntent().getStringExtra("email");

        passwordEditText = findViewById(R.id.edit_reset_password);
        confirmPasswordEditText = findViewById(R.id.edit_reset_confirm_password);
        MaterialButton submitButton = findViewById(R.id.button_reset_submit);

        submitButton.setOnClickListener(v -> attemptResetPassword());
    }

    private void attemptResetPassword() {
        String password = passwordEditText.getText() != null ? passwordEditText.getText().toString().trim() : "";
        String confirmPassword = confirmPasswordEditText.getText() != null ? confirmPasswordEditText.getText().toString().trim() : "";

        boolean isValid = true;

        if (password.isEmpty() || password.length() < 6) {
            passwordEditText.setError("Password must be at least 6 characters");
            isValid = false;
        } else {
            passwordEditText.setError(null);
        }

        if (!password.equals(confirmPassword)) {
            confirmPasswordEditText.setError("Passwords do not match");
            isValid = false;
        } else {
            confirmPasswordEditText.setError(null);
        }

        if (isValid && userEmail != null) {
            authManager.updatePassword(userEmail, password);
            Toast.makeText(this, "Password updated successfully! Please login.", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(ResetPasswordActivity.this, LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        }
    }
}
