package com.example.mobikazi;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

/**
 * (i) Login screen - verifies the username and password entered by the user.
 */
public class LoginActivity extends Activity {

    // Valid login details (change these if you like)
    private static final String VALID_USERNAME = "admin";
    private static final String VALID_PASSWORD = "1234";

    private int attemptsLeft = 3;

    private EditText etUsername, etPassword, etConfirmPassword;
    private TextView tvStatus;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        tvStatus = findViewById(R.id.tvStatus);
        btnLogin = findViewById(R.id.btnLogin);
        Button btnExit = findViewById(R.id.btnExit);

        btnLogin.setOnClickListener(v -> verifyLogin());
        btnExit.setOnClickListener(v -> finishAffinity());
    }

    private void verifyLogin() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString();
        String confirm = etConfirmPassword.getText().toString();

        if (username.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
            tvStatus.setText("Please fill in all the fields.");
            return;
        }

        if (!password.equals(confirm)) {
            tvStatus.setText("Password and Confirm Password do not match.");
            return;
        }

        if (username.equals(VALID_USERNAME) && password.equals(VALID_PASSWORD)) {
            Toast.makeText(this, "Login successful", Toast.LENGTH_SHORT).show();
            tvStatus.setText("");
            etPassword.setText("");
            etConfirmPassword.setText("");
            attemptsLeft = 3;

            // Successful login -> open the job application form
            Intent intent = new Intent(LoginActivity.this, FormActivity.class);
            startActivity(intent);
        } else {
            attemptsLeft--;
            if (attemptsLeft <= 0) {
                tvStatus.setText("Too many wrong attempts. Login disabled.");
                btnLogin.setEnabled(false);
            } else {
                tvStatus.setText("Wrong username or password. Attempts left: " + attemptsLeft);
            }
        }
    }
}
