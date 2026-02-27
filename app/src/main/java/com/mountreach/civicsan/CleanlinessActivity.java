package com.mountreach.civicsan;

import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CleanlinessActivity extends AppCompatActivity {

    CheckBox c1, c2, c3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cleanliness);

        c1 = findViewById(R.id.check1);
        c2 = findViewById(R.id.check2);
        c3 = findViewById(R.id.check3);

        c1.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked)
                Toast.makeText(this, "Great! Clean hands save lives 💙", Toast.LENGTH_SHORT).show();
        });

        c2.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked)
                Toast.makeText(this, "Nice! Clean toilet keeps everyone healthy 💚", Toast.LENGTH_SHORT).show();
        });

        c3.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked)
                Toast.makeText(this, "Awesome! You care about environment 🌍", Toast.LENGTH_SHORT).show();
        });

    }

}