package com.cafeconnect.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.cafeconnect.R;

public class LoginActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private TextView tvError;
    private boolean isAdminRole = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etEmail   = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        tvError   = findViewById(R.id.tvError);

        // Tab: go to register
        Button btnTabRegister = findViewById(R.id.btnTabRegister);
        btnTabRegister.setOnClickListener(v -> {
            startActivity(new Intent(this, RegisterActivity.class));
            finish();
        });

        // Role selection
        LinearLayout roleCustomer = findViewById(R.id.roleCustomer);
        LinearLayout roleAdmin    = findViewById(R.id.roleAdmin);
        roleCustomer.setOnClickListener(v -> { isAdminRole = false; });
        roleAdmin.setOnClickListener(v -> {
            isAdminRole = true;
            // Admins skip straight to admin panel
            startActivity(new Intent(this, AdminActivity.class));
            finish();
        });

        // Sign in button
        Button btnSignIn = findViewById(R.id.btnSignIn);
        btnSignIn.setOnClickListener(v -> attemptLogin());

        // Forgot password
        TextView tvForgot = findViewById(R.id.tvForgotPassword);
        tvForgot.setOnClickListener(v ->
            tvError.setText("Password reset link sent (demo mode)")
        );
    }

    private void attemptLogin() {
        String email = etEmail.getText().toString().trim();
        String pass  = etPassword.getText().toString().trim();

        tvError.setVisibility(android.view.View.GONE);

        if (TextUtils.isEmpty(email)) {
            showError("Please enter your email address");
            return;
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            showError("Please enter a valid email address");
            return;
        }
        if (TextUtils.isEmpty(pass)) {
            showError("Please enter your password");
            return;
        }
        if (pass.length() < 6) {
            showError("Password must be at least 6 characters");
            return;
        }

        // Mock auth: any valid format is accepted
        Intent intent = new Intent(this, HomeActivity.class);
        intent.putExtra("USER_EMAIL", email);
        startActivity(intent);
        finish();
    }

    private void showError(String msg) {
        tvError.setText(msg);
        tvError.setVisibility(android.view.View.VISIBLE);
    }
}
