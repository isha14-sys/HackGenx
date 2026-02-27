package com.mountreach.civicsan;

import static com.mountreach.civicsan.R.id.near_by;
import static com.mountreach.civicsan.R.id.profile;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.mountreach.civicsan.fragment.HomeFragment;
import com.mountreach.civicsan.fragment.GameFragment;
import com.mountreach.civicsan.fragment.ReportFragment;
import com.mountreach.civicsan.fragment.StatusFragment;

public class HomeActivity extends AppCompatActivity {

    BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        bottomNavigationView = findViewById(R.id.bottom_navigation);

        // Default fragment
        loadFragment(new HomeFragment());

        bottomNavigationView.setOnItemSelectedListener(item -> {

            Fragment fragment = null;

            if (item.getItemId() == R.id.nav_home) {
                fragment = new HomeFragment();
            }
            else if (item.getItemId() == R.id.nav_report) {
                fragment = new ReportFragment();
            }
            else if (item.getItemId() == R.id.nav_status) {
                fragment = new StatusFragment();
            }
            else if (item.getItemId() == R.id.nav_person) {
                fragment = new GameFragment();
            }

            return loadFragment(fragment);
        });
    }

    private boolean loadFragment(Fragment fragment) {
        if (fragment != null) {
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .commit();
            return true;
        }
        return false;
    }

    // Action bar menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the main menu
        getMenuInflater().inflate(R.menu.top_menu, menu);

        return true;
    }
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        if (item.getItemId() == R.id.near_by) {
            startActivity(new Intent(this, NearbyActivity.class));
            return true;
        }
        if (item.getItemId() == R.id.profile) {
            // Open profile activity
            Intent intent = new Intent(this, ProfileActivity.class);
            startActivity(intent);
            return true;
        }


        return super.onOptionsItemSelected(item);
    }

}