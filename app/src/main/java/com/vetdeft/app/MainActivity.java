package com.vetdeft.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String savedName = getSharedPreferences("vetdeft_profile", MODE_PRIVATE)
                .getString("display_name", null);
        String savedRole = getSharedPreferences("vetdeft_profile", MODE_PRIVATE)
                .getString("role", null);
        if (savedName != null && savedRole != null) {
            openDashboard();
            return;
        }
        setContentView(R.layout.activity_main);
        MaterialButton vetButton = findViewById(R.id.vetButton);
        MaterialButton customerButton = findViewById(R.id.customerButton);
        TextView status = findViewById(R.id.statusText);
        vetButton.setOnClickListener(v -> openProfileSetup("veterinarian"));
        customerButton.setOnClickListener(v -> openProfileSetup("customer"));
        status.setText("Create a local profile to get started");
    }

    private void openProfileSetup(String role) {
        Intent intent = new Intent(this, ProfileSetupActivity.class);
        intent.putExtra(ProfileSetupActivity.EXTRA_ROLE, role);
        startActivity(intent);
        finish();
    }

    private void openDashboard() {
        startActivity(new Intent(this, DashboardActivity.class));
        finish();
    }
}
