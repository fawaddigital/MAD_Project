package com.fawad.mlexplorer;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class DashboardActivity extends AppCompatActivity {

    TextView tvWelcome, tvAvatarInitial;
    Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_dashboard);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top,
                    systemBars.right, systemBars.bottom);
            return insets;
        });

        tvWelcome = findViewById(R.id.tvWelcome);
        tvAvatarInitial = findViewById(R.id.tvAvatarInitial);
        btnLogout = findViewById(R.id.btnLogout);

        // Get the registered user's name
        SharedPreferences preferences =
                getSharedPreferences("UserData", MODE_PRIVATE);

        String name = preferences.getString(
                "name",
                getString(R.string.default_student_name)
        );

        // Display the user's name
        tvWelcome.setText(
                getString(R.string.welcome_user, name)
        );

        // Set avatar initial
        if (!name.trim().isEmpty()) {
            String initial = String.valueOf(name.trim().charAt(0)).toUpperCase();
            tvAvatarInitial.setText(initial);
        }

        // Logout button
        btnLogout.setOnClickListener(v -> logoutUser());
    }

    private void logoutUser() {

        Intent intent = new Intent(
                DashboardActivity.this,
                LoginActivity.class
        );

        intent.setFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK |
                        Intent.FLAG_ACTIVITY_CLEAR_TASK
        );

        startActivity(intent);
        finish();
    }
}
