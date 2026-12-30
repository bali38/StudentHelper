package com.example.studenthelper;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class ForgotPasswordActivity extends AppCompatActivity {

    private TextInputEditText emailEditText;
    private AuthManager authManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        authManager = new AuthManager(this);

        emailEditText = findViewById(R.id.edit_forgot_email);
        MaterialButton submitButton = findViewById(R.id.button_forgot_submit);

        submitButton.setOnClickListener(v -> attemptVerifyEmail());
    }

    private void attemptVerifyEmail() {
        String email = emailEditText.getText() != null ? emailEditText.getText().toString().trim() : "";

        if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailEditText.setError("Enter a valid email address");
            return;
        } else {
            emailEditText.setError(null);
        }

        if (authManager.userExists(email)) {
            Toast.makeText(this, "Email verified. Proceeding to reset password.", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(ForgotPasswordActivity.this, ResetPasswordActivity.class);
            intent.putExtra("email", email);
            startActivity(intent);
            finish();
        } else {
            emailEditText.setError("Email not found in our records");
        }
    }
}
