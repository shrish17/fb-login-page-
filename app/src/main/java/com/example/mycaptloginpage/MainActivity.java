package com.example.mycaptloginpage;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etEmail, etPassword;
    Button btnLogin, btnCreateAccount;
    TextView tvForgot;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnCreateAccount = findViewById(R.id.btnCreateAccount);
        tvForgot = findViewById(R.id.tvForgot);

        btnLogin.setOnClickListener(v -> {
            String email = etEmail.getText().toString();
            String pass = etPassword.getText().toString();

            if (email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Enter email & password", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Logging in (mockup)...", Toast.LENGTH_SHORT).show();
            }
        });

        btnCreateAccount.setOnClickListener(v ->
                Toast.makeText(this, "Redirecting to Create Account (mockup)...", Toast.LENGTH_SHORT).show()
        );

        tvForgot.setOnClickListener(v ->
                Toast.makeText(this, "Password recovery screen (mockup)...", Toast.LENGTH_SHORT).show()
        );
    }
}