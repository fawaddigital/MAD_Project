package com.fawad.mlexplorer;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    TextView tvWelcome;
    Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        tvWelcome = findViewById(R.id.tvWelcome);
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
