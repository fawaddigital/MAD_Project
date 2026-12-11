package com.fawad.mlexplorer;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class ForgotPasswordActivity extends AppCompatActivity {

    EditText etEmail;
    Button btnRecover;
    TextView tvBackToLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_forgot_password);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top,
                    systemBars.right, systemBars.bottom);
            return insets;
        });

        etEmail = findViewById(R.id.etEmail);
        btnRecover = findViewById(R.id.btnRecover);
        tvBackToLogin = findViewById(R.id.tvBackToLogin);

        btnRecover.setOnClickListener(v -> recoverPassword());

        tvBackToLogin.setOnClickListener(v -> finish());
    }

    private void recoverPassword() {

        String email = etEmail.getText().toString().trim();

        if (email.isEmpty()) {
            etEmail.setError("Please enter your email");
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Enter a valid email address");
            return;
        }

        SharedPreferences preferences =
                getSharedPreferences("UserData", MODE_PRIVATE);

        String savedEmail = preferences.getString("email", "");

        if (email.equals(savedEmail)) {

            Intent intent = new Intent(
                    ForgotPasswordActivity.this,
                    NewPasswordActivity.class
            );

            intent.putExtra("email", email);
            startActivity(intent);

        } else {
            Toast.makeText(this,
                    "Email address not registered",
                    Toast.LENGTH_SHORT).show();
        }
    }
}
