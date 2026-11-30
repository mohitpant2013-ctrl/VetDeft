package com.vetdeft.app;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class DashboardActivity extends AppCompatActivity {
    private String role;
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);
        android.content.SharedPreferences prefs = getSharedPreferences("vetdeft_profile", MODE_PRIVATE);
        role = prefs.getString("role", "customer");
        String name = prefs.getString("display_name", "there");
        String practice = prefs.getString("practice_name", "");
        boolean vet = "veterinarian".equals(role);
        ((TextView)findViewById(R.id.dashboardGreeting)).setText("Hello, " + name + " 👋");
        ((TextView)findViewById(R.id.dashboardTitle)).setText(vet ? "Veterinarian workspace" : "Pet parent home");
        ((TextView)findViewById(R.id.dashboardDescription)).setText(vet
                ? practice + "  •  Your practice overview"
                : "Keep your pets' care and vet contacts organised.");
        ((TextView)findViewById(R.id.primarySectionTitle)).setText(vet
                ? "Appointments, customers and patient care"
                : "Your pets and veterinary contact");
        ((TextView)findViewById(R.id.roleChip)).setText(vet ? "VETERINARIAN" : "PET PARENT");

        MaterialButton appointments = findViewById(R.id.appointmentsButton);
        appointments.setText(vet ? "  📅   Manage appointments" : "  📅   My appointments");
        appointments.setOnClickListener(v -> {
            if (vet) openSection("appointments");
            else Toast.makeText(this, "Your veterinarian manages appointment scheduling.", Toast.LENGTH_LONG).show();
        });
        MaterialButton records = findViewById(R.id.recordsButton);
        records.setText(vet ? "  👥   Customers & patients" : "  🐾   Manage my pets");
        records.setOnClickListener(v -> openSection(vet ? "customers" : "pets"));

        MaterialButton call = findViewById(R.id.callButton);
        call.setText(vet ? "  ☎   Call clinic contact" : "  ☎   Call veterinarian");
        call.setOnClickListener(v -> {
            String phone = prefs.getString("phone", "").trim();
            if (phone.isEmpty()) {
                Toast.makeText(this, vet ? "Add your clinic phone in Edit profile first." :
                        "Add your veterinarian's contact number in Edit profile first.", Toast.LENGTH_LONG).show();
                openProfile();
                return;
            }
            Intent dial = new Intent(Intent.ACTION_DIAL, Uri.fromParts("tel", phone, null));
            if (dial.resolveActivity(getPackageManager()) != null) startActivity(dial);
            else Toast.makeText(this, "No dialler app is available on this device.", Toast.LENGTH_LONG).show();
        });
        findViewById(R.id.editProfileButton).setOnClickListener(v -> openProfile());
        findViewById(R.id.aiButton).setOnClickListener(v -> Toast.makeText(this,
                "AI assistant is not connected yet. It will use a secure server-side API.", Toast.LENGTH_LONG).show());
    }
    private void openSection(String section) {
        Intent i = new Intent(this, WorkspaceActivity.class); i.putExtra("section", section); startActivity(i);
    }
    private void openProfile() {
        Intent i = new Intent(this, ProfileSetupActivity.class); i.putExtra(ProfileSetupActivity.EXTRA_ROLE, role); startActivity(i);
    }
}
