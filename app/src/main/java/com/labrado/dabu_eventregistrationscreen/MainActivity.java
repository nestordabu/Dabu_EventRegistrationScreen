package com.labrado.dabu_eventregistrationscreen;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_NAME = "com.example.dabu_eventregistrationscreen.EXTRA_NAME";
    public static final String EXTRA_EMAIL = "com.example.dabu_eventregistrationscreen.EXTRA_EMAIL";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        Button registerButton = findViewById(R.id.register_button);

        TextView nameInput = findViewById(R.id.name_input);
        TextView emailInput = findViewById(R.id.email_input);
        TextView statusText = findViewById(R.id.status_message);

        registerButton.setOnClickListener(v -> {
            String name = nameInput.getText().toString().trim();
            String email = emailInput.getText().toString().trim();
            if (name.isEmpty()) {
                statusText.setText("Enter your full name first.");
                return;
            }
            if (email.isEmpty()) {
                statusText.setText("Enter your student email first.");
                return;
            }
            Intent intent = new Intent(MainActivity.this,
                    RegistrationDetailsActivity.class);
            intent.putExtra(EXTRA_NAME, name);
            intent.putExtra(EXTRA_EMAIL, email);
            startActivity(intent);
        });
    }
}