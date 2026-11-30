package com.vetdeft.app;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class ProfileSetupActivity extends AppCompatActivity {
    public static final String EXTRA_ROLE = "extra_role";
    private String role;
    private EditText nameInput;
    private EditText practiceInput;
    private EditText phoneInput;
    private View practiceLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_setup);

        role = getIntent().getStringExtra(EXTRA_ROLE);
        if (!"veterinarian".equals(role) && !"customer".equals(role)) {
            role = "customer";
        }

        TextView title = findViewById(R.id.profileTitle);
        TextView subtitle = findViewById(R.id.profileSubtitle);
        nameInput = findViewById(R.id.nameInput);
        practiceInput = findViewById(R.id.practiceInput);
        phoneInput = findViewById(R.id.phoneInput);
        android.content.SharedPreferences existing = getSharedPreferences("vetdeft_profile", MODE_PRIVATE);
        nameInput.setText(existing.getString("display_name", ""));
        practiceInput.setText(existing.getString("practice_name", ""));
        phoneInput.setText(existing.getString("phone", ""));
        practiceLayout = findViewById(R.id.practiceLayout);
        MaterialButton saveButton = findViewById(R.id.saveProfileButton);

        boolean veterinarian = "veterinarian".equals(role);
        title.setText(veterinarian ? "Veterinarian profile" : "Pet parent profile");
        subtitle.setText(veterinarian
                ? "Set up your professional workspace."
                : "Set up your profile to organise your pets and care.");
        practiceLayout.setVisibility(veterinarian ? View.VISIBLE : View.GONE);
        saveButton.setOnClickListener(v -> saveProfile());
    }

    private void saveProfile() {
        String name = nameInput.getText().toString().trim();
        String practice = practiceInput.getText().toString().trim();
        String phone = phoneInput.getText().toString().trim();
        if (name.isEmpty()) {
            nameInput.setError("Please enter your name");
            nameInput.requestFocus();
            return;
        }
        if ("veterinarian".equals(role) && practice.isEmpty()) {
            practiceInput.setError("Please enter your practice or clinic name");
            practiceInput.requestFocus();
            return;
        }

        SharedPreferences prefs = getSharedPreferences("vetdeft_profile", MODE_PRIVATE);
        prefs.edit()
                .putString("display_name", name)
                .putString("role", role)
                .putString("practice_name", practice)
                .putString("phone", phone)
                .apply();
        Toast.makeText(this, "Profile saved on this device", Toast.LENGTH_SHORT).show();
        startActivity(new android.content.Intent(this, DashboardActivity.class));
        finish();
    }
}
