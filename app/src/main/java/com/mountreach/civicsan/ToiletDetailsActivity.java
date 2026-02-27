package com.mountreach.civicsan;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ToiletDetailsActivity extends AppCompatActivity {

    TextView name, description, location;
    Button btnDirections;

    double destinationLat;
    double destinationLng;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_toilet_details);

        name = findViewById(R.id.tvName);
        description = findViewById(R.id.tvDescription);
        location = findViewById(R.id.tvLocation);
        btnDirections = findViewById(R.id.btnDirection);

        Intent intent = getIntent();

        if (intent != null) {
            name.setText(intent.getStringExtra("name"));
            description.setText("Status: " + intent.getStringExtra("status"));
            location.setText("Location: " + intent.getStringExtra("location"));

            destinationLat = intent.getDoubleExtra("lat", 0.0);
            destinationLng = intent.getDoubleExtra("lng", 0.0);
        }

        btnDirections.setOnClickListener(v -> {

            if (destinationLat == 0.0 && destinationLng == 0.0) {
                Toast.makeText(this,
                        "Location not available",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Uri uri = Uri.parse("google.navigation:q="
                    + destinationLat + "," + destinationLng + "&mode=w");

            Intent mapIntent = new Intent(Intent.ACTION_VIEW, uri);
            mapIntent.setPackage("com.google.android.apps.maps");

            if (mapIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(mapIntent);
            } else {
                Toast.makeText(this,
                        "Google Maps not installed",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}