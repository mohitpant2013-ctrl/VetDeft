package com.vetdeft.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class DashboardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        String role = getSharedPreferences("vetdeft_profile", MODE_PRIVATE)
                .getString("role", "customer");
        String name = getSharedPreferences("vetdeft_profile", MODE_PRIVATE)
                .getString("display_name", "there");
        String practice = getSharedPreferences("vetdeft_profile", MODE_PRIVATE)
                .getString("practice_name", "");

        boolean vet = "veterinarian".equals(role);
        ((TextView) findViewById(R.id.dashboardGreeting)).setText("Hello, " + name + " 👋");
        ((TextView) findViewById(R.id.dashboardTitle)).setText(
                vet ? "Veterinarian workspace" : "Pet parent home");
        ((TextView) findViewById(R.id.dashboardDescription)).setText(vet
                ? practice + "\nYour practice workspace is ready."
                : "Your pets and trusted veterinarians will live here.");
        ((TextView) findViewById(R.id.primarySectionTitle)).setText(
                vet ? "Practice management" : "Your pet care");
        ((TextView) findViewById(R.id.tileOneTitle)).setText(
                vet ? "Customers & patients" : "My pets");
        ((TextView) findViewById(R.id.tileOneDescription)).setText(
                vet ? "Customer profiles and patient records" : "Create profiles for your dogs and cats");
        ((TextView) findViewById(R.id.tileTwoTitle)).setText(
                vet ? "Appointments" : "My appointments");
        ((TextView) findViewById(R.id.tileTwoDescription)).setText(
                vet ? "Create and manage veterinary visits" : "View visits arranged by your veterinarian");
        ((TextView) findViewById(R.id.tileThreeTitle)).setText(
                vet ? "Public profile & followers" : "Discover veterinarians");
        ((TextView) findViewById(R.id.tileThreeDescription)).setText(
                vet ? "Your professional profile and community" : "Find and follow veterinary professionals");

        MaterialButton profileButton = findViewById(R.id.editProfileButton);
        profileButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, ProfileSetupActivity.class);
            intent.putExtra(ProfileSetupActivity.EXTRA_ROLE, role);
            startActivity(intent);
        });
        MaterialButton aiButton = findViewById(R.id.aiButton);
        aiButton.setOnClickListener(v -> Toast.makeText(this,
                "VetDeft AI will be connected through a secure server in a later milestone.",
                Toast.LENGTH_LONG).show());
        MaterialButton nextButton = findViewById(R.id.nextStepsButton);
        nextButton.setOnClickListener(v -> Toast.makeText(this,
                "Customer, pet and appointment modules are next in development.",
                Toast.LENGTH_LONG).show());
    }
}
