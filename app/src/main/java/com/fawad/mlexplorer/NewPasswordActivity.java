package com.fawad.mlexplorer;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class NewPasswordActivity extends AppCompatActivity {

    EditText etNewPassword, etConfirmPassword;
    Button btnSavePassword;
    TextView tvBackToLogin;

    String email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_new_password);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top,
                    systemBars.right, systemBars.bottom);
            return insets;
        });

        etNewPassword = findViewById(R.id.etNewPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnSavePassword = findViewById(R.id.btnSavePassword);
        tvBackToLogin = findViewById(R.id.tvBackToLogin);

        email = getIntent().getStringExtra("email");

        btnSavePassword.setOnClickListener(v -> saveNewPassword());

        tvBackToLogin.setOnClickListener(v -> goToLogin());
    }

    private void saveNewPassword() {

        String newPassword = etNewPassword.getText().toString();
        String confirmPassword = etConfirmPassword.getText().toString();

        if (newPassword.isEmpty()) {
            etNewPassword.setError("Enter your new password");
            return;
        }

        if (confirmPassword.isEmpty()) {
            etConfirmPassword.setError("Confirm your password");
            return;
        }

        if (newPassword.length() < 6) {
            etNewPassword.setError("Password must be at least 6 characters");
            return;
        }

        if (!newPassword.equals(confirmPassword)) {
            etConfirmPassword.setError("Passwords do not match");
            return;
        }

        if (email == null || email.isEmpty()) {
            Toast.makeText(this, "Recovery session expired",
                    Toast.LENGTH_SHORT).show();
            goToLogin();
            return;
        }

        SharedPreferences preferences =
                getSharedPreferences("UserData", MODE_PRIVATE);

        String savedEmail = preferences.getString("email", "");

        if (!email.equals(savedEmail)) {
            Toast.makeText(this, "User account not found",
                    Toast.LENGTH_SHORT).show();
            goToLogin();
            return;
        }

        preferences.edit()
                .putString("password", newPassword)
                .apply();

        Toast.makeText(this, "Password updated successfully!",
                Toast.LENGTH_LONG).show();

        goToLogin();
    }

    private void goToLogin() {

        Intent intent = new Intent(
                NewPasswordActivity.this,
                LoginActivity.class
        );

        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP |
                Intent.FLAG_ACTIVITY_SINGLE_TOP);

        startActivity(intent);
        finish();
    }
}
