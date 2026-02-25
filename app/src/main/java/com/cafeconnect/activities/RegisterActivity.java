package com.cafeconnect.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.cafeconnect.R;

public class RegisterActivity extends AppCompatActivity {

    private EditText etName, etEmail, etPassword, etConfirmPassword;
    private TextView tvError;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etName            = findViewById(R.id.etName);
        etEmail           = findViewById(R.id.etEmail);
        etPassword        = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        tvError           = findViewById(R.id.tvError);

        // Tab: go to login
        Button btnTabLogin = findViewById(R.id.btnTabLogin);
        btnTabLogin.setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });

        Button btnCreate = findViewById(R.id.btnCreateAccount);
        btnCreate.setOnClickListener(v -> attemptRegister());
    }

    private void attemptRegister() {
        String name  = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String pass  = etPassword.getText().toString().trim();
        String conf  = etConfirmPassword.getText().toString().trim();

        tvError.setVisibility(android.view.View.GONE);

        if (TextUtils.isEmpty(name)) {
            showError("Please enter your full name"); return;
        }
        if (TextUtils.isEmpty(email) || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            showError("Please enter a valid email address"); return;
        }
        if (pass.length() < 6) {
            showError("Password must be at least 6 characters"); return;
        }
        if (!pass.equals(conf)) {
            showError("Passwords do not match"); return;
        }

        // Mock registration: proceed to home
        Intent intent = new Intent(this, HomeActivity.class);
        intent.putExtra("USER_EMAIL", email);
        intent.putExtra("USER_NAME", name);
        startActivity(intent);
        finish();
    }

    private void showError(String msg) {
        tvError.setText(msg);
        tvError.setVisibility(android.view.View.VISIBLE);
    }
}
