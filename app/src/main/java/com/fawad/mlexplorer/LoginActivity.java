package com.fawad.mlexplorer;

import android.os.Bundle;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class LoginActivity extends AppCompatActivity {

    EditText etEmail, etPassword;
    Button btnLogin;
    TextView tvRegister, tvForgotPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_login);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top,
                    systemBars.right, systemBars.bottom);
            return insets;
        });

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvRegister = findViewById(R.id.tvRegister);
        tvForgotPassword = findViewById(R.id.tvForgotPassword);

        // Highlight Register Link
        tvRegister.setText(android.text.Html.fromHtml("Don't have an account? <font color='#4F46E5'><b>Register</b></font>", android.text.Html.FROM_HTML_MODE_LEGACY));

        // Open Forgot Password Screen
        tvForgotPassword.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this,
                    ForgotPasswordActivity.class);
            startActivity(intent);
        });

        // Open Registration Screen
        tvRegister.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this,
                    RegisterActivity.class);
            startActivity(intent);
        });

        // Login Button
        btnLogin.setOnClickListener(v -> loginUser());

    }

    private void loginUser() {

        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please enter email and password",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        SharedPreferences preferences =
                getSharedPreferences("UserData", MODE_PRIVATE);

        String savedEmail = preferences.getString("email", "");
        String savedPassword = preferences.getString("password", "");

        if (email.equals(savedEmail) && password.equals(savedPassword)) {

            Toast.makeText(this, "Login successful!",
                    Toast.LENGTH_SHORT).show();

            // Open Dashboard Screen
            Intent intent = new Intent(
                    LoginActivity.this,
                    DashboardActivity.class
            );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(intent);

        } else {
            Toast.makeText(this, "Invalid email or password",
                    Toast.LENGTH_SHORT).show();
        }
    }
}
