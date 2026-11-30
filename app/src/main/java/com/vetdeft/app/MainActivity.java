package com.vetdeft.app;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        MaterialButton vetButton = findViewById(R.id.vetButton);
        MaterialButton customerButton = findViewById(R.id.customerButton);
        TextView status = findViewById(R.id.statusText);

        vetButton.setOnClickListener(v -> {
            status.setText("Veterinarian workspace selected • Dashboard foundation");
            Toast.makeText(this, "Veterinarian workspace selected", Toast.LENGTH_SHORT).show();
        });
        customerButton.setOnClickListener(v -> {
            status.setText("Pet parent workspace selected • Customer foundation");
            Toast.makeText(this, "Pet parent workspace selected", Toast.LENGTH_SHORT).show();
        });
    }
}
