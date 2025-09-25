package com.example.myapplication2;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputLayout;

public class LoginActivity extends AppCompatActivity {

    private TextInputLayout layoutFullName, layoutEmail, layoutPassword, layoutConfirmPassword;
    private EditText etFullName, etEmail, etPassword, etConfirmPassword;
    private Button btnSignUp, btnLogin, btnGoogle, btnFacebook;
    private TextView tvSwitchMode, tvForgotPassword;
    private boolean isLoginMode = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        initViews();
        setupClickListeners();
        updateUI();
    }

    private void initViews() {
        // TextInputLayouts
        layoutFullName = findViewById(R.id.layoutFullName);
        layoutEmail = findViewById(R.id.layoutEmail);
        layoutPassword = findViewById(R.id.layoutPassword);
        layoutConfirmPassword = findViewById(R.id.layoutConfirmPassword);

        // EditTexts
        etFullName = findViewById(R.id.etFullName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);

        // Buttons
        btnSignUp = findViewById(R.id.btnSignUp);
        btnLogin = findViewById(R.id.btnLogin);
        btnGoogle = findViewById(R.id.btnGoogle);
        btnFacebook = findViewById(R.id.btnFacebook);

        // TextViews
        tvSwitchMode = findViewById(R.id.tvSwitchMode);
        tvForgotPassword = findViewById(R.id.tvForgotPassword);
    }

    private void setupClickListeners() {
        btnSignUp.setOnClickListener(v -> {
            if (validateSignUpForm()) {
                performSignUp();
            }
        });

        btnLogin.setOnClickListener(v -> {
            if (validateLoginForm()) {
                performLogin();
            }
        });

        btnGoogle.setOnClickListener(v -> performGoogleLogin());
        btnFacebook.setOnClickListener(v -> performFacebookLogin());

        tvSwitchMode.setOnClickListener(v -> {
            isLoginMode = !isLoginMode;
            updateUI();
        });

        tvForgotPassword.setOnClickListener(v -> {
            // TODO: Implement forgot password functionality
            Toast.makeText(this, "Forgot Password feature coming soon!", Toast.LENGTH_SHORT).show();
        });
    }

    private void updateUI() {
        if (isLoginMode) {
            // Login mode
            layoutFullName.setVisibility(View.GONE);
            layoutConfirmPassword.setVisibility(View.GONE);
            btnSignUp.setVisibility(View.GONE);
            btnLogin.setVisibility(View.VISIBLE);
            tvSwitchMode.setText("Don't have an account? Sign Up");
            tvForgotPassword.setVisibility(View.VISIBLE);
        } else {
            // Sign up mode
            layoutFullName.setVisibility(View.VISIBLE);
            layoutConfirmPassword.setVisibility(View.VISIBLE);
            btnSignUp.setVisibility(View.VISIBLE);
            btnLogin.setVisibility(View.GONE);
            tvSwitchMode.setText("Already have an account? Log In");
            tvForgotPassword.setVisibility(View.GONE);
        }
    }

    private boolean validateSignUpForm() {
        boolean isValid = true;

        // Validate full name
        if (TextUtils.isEmpty(etFullName.getText().toString().trim())) {
            layoutFullName.setError("Full name is required");
            isValid = false;
        } else {
            layoutFullName.setError(null);
        }

        // Validate email
        if (TextUtils.isEmpty(etEmail.getText().toString().trim())) {
            layoutEmail.setError("Email is required");
            isValid = false;
        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(etEmail.getText().toString().trim()).matches()) {
            layoutEmail.setError("Please enter a valid email");
            isValid = false;
        } else {
            layoutEmail.setError(null);
        }

        // Validate password
        if (TextUtils.isEmpty(etPassword.getText().toString())) {
            layoutPassword.setError("Password is required");
            isValid = false;
        } else if (etPassword.getText().toString().length() < 6) {
            layoutPassword.setError("Password must be at least 6 characters");
            isValid = false;
        } else {
            layoutPassword.setError(null);
        }

        // Validate confirm password
        if (TextUtils.isEmpty(etConfirmPassword.getText().toString())) {
            layoutConfirmPassword.setError("Please confirm your password");
            isValid = false;
        } else if (!etPassword.getText().toString().equals(etConfirmPassword.getText().toString())) {
            layoutConfirmPassword.setError("Passwords do not match");
            isValid = false;
        } else {
            layoutConfirmPassword.setError(null);
        }

        return isValid;
    }

    private boolean validateLoginForm() {
        boolean isValid = true;

        // Validate email
        if (TextUtils.isEmpty(etEmail.getText().toString().trim())) {
            layoutEmail.setError("Email is required");
            isValid = false;
        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(etEmail.getText().toString().trim()).matches()) {
            layoutEmail.setError("Please enter a valid email");
            isValid = false;
        } else {
            layoutEmail.setError(null);
        }

        // Validate password
        if (TextUtils.isEmpty(etPassword.getText().toString())) {
            layoutPassword.setError("Password is required");
            isValid = false;
        } else {
            layoutPassword.setError(null);
        }

        return isValid;
    }

    private void performSignUp() {
        // TODO: Implement actual sign up logic
        Toast.makeText(this, "Sign Up successful!", Toast.LENGTH_SHORT).show();
        goToHome();
    }

    private void performLogin() {
        // TODO: Implement actual login logic
        Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show();
        goToHome();
    }

    private void performGoogleLogin() {
        // TODO: Implement Google sign-in
        Toast.makeText(this, "Google Login coming soon!", Toast.LENGTH_SHORT).show();
    }

    private void performFacebookLogin() {
        // TODO: Implement Facebook login
        Toast.makeText(this, "Facebook Login coming soon!", Toast.LENGTH_SHORT).show();
    }

    private void goToHome() {
        Intent intent = new Intent(this, HomeActivity.class);
        startActivity(intent);
        finish();
    }
}
