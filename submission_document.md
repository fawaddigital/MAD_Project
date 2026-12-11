# Assignment 2 Submission Document: ML Explorer

**Project Name:** ML Explorer  
**Package Name:** `com.fawad.mlexplorer`  
**Developer / Student:** [Your Name / Student ID]  
**GitHub Repository URL:** https://github.com/fawaddigital/MAD_Project.git  

---

## 1. Project Overview & Features

**ML Explorer** is a comprehensive Android application developed in Java using Material 3 design principles, XML layouts, and local `SharedPreferences` persistence. It provides a seamless authentication and learning exploration workflow across multiple screens.

### Implemented Features & Navigation Flow:
1. **Landing Screen ([MainActivity.java](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/java/com/fawad/mlexplorer/MainActivity.java)):** Displays the app branding, logo, and a "Get Started" button navigating to the Login screen.
2. **Login Screen ([LoginActivity.java](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/java/com/fawad/mlexplorer/LoginActivity.java)):** Allows users to authenticate using registered email and password, with navigation options for registration and password recovery.
3. **Registration Screen ([RegisterActivity.java](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/java/com/fawad/mlexplorer/RegisterActivity.java)):** Collects name, email, and password with robust input validation and stores credentials locally.
4. **Forgot Password Screen ([ForgotPasswordActivity.java](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/java/com/fawad/mlexplorer/ForgotPasswordActivity.java)):** Accepts email input and initiates simulated password recovery.
5. **New Password Screen ([NewPasswordActivity.java](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/java/com/fawad/mlexplorer/NewPasswordActivity.java)):** Allows updating user credentials with password confirmation validation.
6. **Dashboard Screen ([DashboardActivity.java](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/java/com/fawad/mlexplorer/DashboardActivity.java)):** Displays personalized user welcome, search discovery, feature cards in a `GridLayout`, and a Logout option.

---

## 2. Technical Requirements Checklist

- **Default & Alternative Resources:** Implemented with `strings.xml`, `colors.xml`, and night-mode theme overrides (`values-night/colors.xml`).
- **Layout Demonstrations:** Utilizes `ConstraintLayout` ([activity_main.xml](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/res/layout/activity_main.xml)), `LinearLayout` (forms and cards), and `GridLayout` ([activity_dashboard.xml](file:///C:/Users/fawad/AndroidStudioProjects/MLExplorer/app/src/main/res/layout/activity_dashboard.xml)).
- **Inputs & Validation:** Outlined `TextInputLayout` with email and password input types and regex/length validation.
- **Explicit Intents:** Used across all screens for seamless navigation.

---

## 3. Application Source Code Listings & Screenshots

### A. `MainActivity.java` (Landing & Navigation)

![MainActivity Code Screenshot](C:/Users/fawad/AndroidStudioProjects/MLExplorer/.artifacts/f3ca4c10-c428-465e-b79a-1cfc64ac8cde/mainactivity_code.png)

```java
package com.fawad.mlexplorer;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top,
                    systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnGetStarted = findViewById(R.id.btnGetStarted);

        btnGetStarted.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(intent);
        });
    }
}
```

---

### B. `LoginActivity.java` (Authentication & SharedPreferences)

![LoginActivity Code Screenshot](C:/Users/fawad/AndroidStudioProjects/MLExplorer/.artifacts/f3ca4c10-c428-465e-b79a-1cfc64ac8cde/loginactivity_code.png)

```java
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

        tvForgotPassword.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, ForgotPasswordActivity.class);
            startActivity(intent);
        });

        tvRegister.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });

        btnLogin.setOnClickListener(v -> loginUser());
    }

    private void loginUser() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please enter email and password", Toast.LENGTH_SHORT).show();
            return;
        }

        SharedPreferences preferences = getSharedPreferences("UserData", MODE_PRIVATE);
        String savedEmail = preferences.getString("email", "");
        String savedPassword = preferences.getString("password", "");

        if (email.equals(savedEmail) && password.equals(savedPassword)) {
            Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        } else {
            Toast.makeText(this, "Invalid email or password", Toast.LENGTH_SHORT).show();
        }
    }
}
```

---

### C. `RegisterActivity.java` (Input Validation & Data Saving)

![RegisterActivity Code Screenshot](C:/Users/fawad/AndroidStudioProjects/MLExplorer/.artifacts/f3ca4c10-c428-465e-b79a-1cfc64ac8cde/registeractivity_code.png)

```java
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

public class RegisterActivity extends AppCompatActivity {

    EditText etName, etEmail, etPassword, etConfirmPassword;
    Button btnRegister;
    TextView tvLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_register);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top,
                    systemBars.right, systemBars.bottom);
            return insets;
        });

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnRegister = findViewById(R.id.btnRegister);
        tvLogin = findViewById(R.id.tvLogin);

        btnRegister.setOnClickListener(v -> registerUser());

        tvLogin.setOnClickListener(v -> {
            startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
            finish();
        });
    }

    private void registerUser() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString();
        String confirmPassword = etConfirmPassword.getText().toString();

        if (name.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Enter a valid email");
            return;
        }

        if (password.length() < 6) {
            etPassword.setError("Password must be at least 6 characters");
            return;
        }

        if (!password.equals(confirmPassword)) {
            etConfirmPassword.setError("Passwords do not match");
            return;
        }

        SharedPreferences preferences = getSharedPreferences("UserData", MODE_PRIVATE);
        preferences.edit()
                .putString("name", name)
                .putString("email", email)
                .putString("password", password)
                .apply();

        Toast.makeText(this, "Registration successful!", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
        startActivity(intent);
        finish();
    }
}
```

---

### D. `ForgotPasswordActivity.java` (Email Verification)

![ForgotPasswordActivity Code Screenshot](C:/Users/fawad/AndroidStudioProjects/MLExplorer/.artifacts/f3ca4c10-c428-465e-b79a-1cfc64ac8cde/forgotpasswordactivity_code.png)

```java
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

        SharedPreferences preferences = getSharedPreferences("UserData", MODE_PRIVATE);
        String savedEmail = preferences.getString("email", "");

        if (email.equals(savedEmail)) {
            Intent intent = new Intent(ForgotPasswordActivity.this, NewPasswordActivity.class);
            intent.putExtra("email", email);
            startActivity(intent);
        } else {
            Toast.makeText(this, "Email address not registered", Toast.LENGTH_SHORT).show();
        }
    }
}
```

---

### E. `NewPasswordActivity.java` (Password Update)

![NewPasswordActivity Code Screenshot](C:/Users/fawad/AndroidStudioProjects/MLExplorer/.artifacts/f3ca4c10-c428-465e-b79a-1cfc64ac8cde/newpasswordactivity_code.png)

```java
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
            Toast.makeText(this, "Recovery session expired", Toast.LENGTH_SHORT).show();
            goToLogin();
            return;
        }

        SharedPreferences preferences = getSharedPreferences("UserData", MODE_PRIVATE);
        String savedEmail = preferences.getString("email", "");

        if (!email.equals(savedEmail)) {
            Toast.makeText(this, "User account not found", Toast.LENGTH_SHORT).show();
            goToLogin();
            return;
        }

        preferences.edit().putString("password", newPassword).apply();
        Toast.makeText(this, "Password updated successfully!", Toast.LENGTH_LONG).show();
        goToLogin();
    }

    private void goToLogin() {
        Intent intent = new Intent(NewPasswordActivity.this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
        finish();
    }
}
```

---

### F. `DashboardActivity.java` (Welcome Header & Logout)

![DashboardActivity Code Screenshot](C:/Users/fawad/AndroidStudioProjects/MLExplorer/.artifacts/f3ca4c10-c428-465e-b79a-1cfc64ac8cde/dashboardactivity_code.png)

```java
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

        SharedPreferences preferences = getSharedPreferences("UserData", MODE_PRIVATE);
        String name = preferences.getString("name", getString(R.string.default_student_name));

        tvWelcome.setText(getString(R.string.welcome_user, name));

        if (!name.trim().isEmpty()) {
            String initial = String.valueOf(name.trim().charAt(0)).toUpperCase();
            tvAvatarInitial.setText(initial);
        }

        btnLogout.setOnClickListener(v -> logoutUser());
    }

    private void logoutUser() {
        Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
```

---

## 4. Screenshots of the Application's Output Screens

### A. Landing / Welcome Screen (`MainActivity`)
![Landing Screen Output](C:/Users/fawad/AndroidStudioProjects/MLExplorer/.artifacts/f3ca4c10-c428-465e-b79a-1cfc64ac8cde/landing_screen.png)

### B. Login Screen (`LoginActivity`)
![Login Screen Output](C:/Users/fawad/AndroidStudioProjects/MLExplorer/.artifacts/f3ca4c10-c428-465e-b79a-1cfc64ac8cde/login_screen.png)

### C. Registration Screen (`RegisterActivity`)
![Register Screen Output](C:/Users/fawad/AndroidStudioProjects/MLExplorer/.artifacts/f3ca4c10-c428-465e-b79a-1cfc64ac8cde/register_screen.png)

### D. Forgot Password Screen (`ForgotPasswordActivity`)
![Forgot Password Screen Output](C:/Users/fawad/AndroidStudioProjects/MLExplorer/.artifacts/f3ca4c10-c428-465e-b79a-1cfc64ac8cde/forgot_password_screen.png)

### E. New Password Screen (`NewPasswordActivity`)
![New Password Screen Output](C:/Users/fawad/AndroidStudioProjects/MLExplorer/.artifacts/f3ca4c10-c428-465e-b79a-1cfc64ac8cde/new_password_screen.png)

### F. Dashboard Screen (`DashboardActivity` - Grid Layout & User Info)
![Dashboard Screen Output](C:/Users/fawad/AndroidStudioProjects/MLExplorer/.artifacts/f3ca4c10-c428-465e-b79a-1cfc64ac8cde/dashboard_screen.png)

---

## 5. Screenshot of GitHub Repository

![GitHub Repository Screenshot](C:/Users/fawad/AndroidStudioProjects/MLExplorer/.artifacts/f3ca4c10-c428-465e-b79a-1cfc64ac8cde/github_repo_screenshot.png)
