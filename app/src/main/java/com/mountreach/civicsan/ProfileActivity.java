package com.mountreach.civicsan;

import android.Manifest;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.view.animation.ScaleAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import java.io.IOException;

public class ProfileActivity extends AppCompatActivity {

    private ImageView profileImage;
    private TextView tvName, tvEmail, tvMobile, progressText, walletText;
    private ProgressBar circularProgress;
    private FrameLayout tapArea;
    private Button btnLogout;

    private int gameProgress = 30; // Initial 30%
    private int coins = 0;

    private final int REQUEST_CAMERA = 100;
    private final int REQUEST_GALLERY = 101;

    private ActivityResultLauncher<Intent> galleryLauncher;
    private ActivityResultLauncher<Intent> cameraLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // ---- Views ----
        profileImage = findViewById(R.id.profileImage);
        tvName = findViewById(R.id.tvName);
        tvEmail = findViewById(R.id.tvEmail);
        tvMobile = findViewById(R.id.tvMobile);
        circularProgress = findViewById(R.id.circularProgress);
        progressText = findViewById(R.id.tvProgressPercent);
        walletText = findViewById(R.id.tvCoins);
        tapArea = findViewById(R.id.tapArea);
        btnLogout = findViewById(R.id.btnLogout);

        // Load saved user & game data
        loadUserData();
        loadGameData();

        // ---- Profile Image Tap/Long Press ----
        profileImage.setOnLongClickListener(v -> {
            zoomProfile();
            return true;
        });

        profileImage.setOnClickListener(v -> showImagePickerDialog());

        setupActivityResultLaunchers();

        // ---- Tap area to show circular progress ----
        tapArea.setOnClickListener(v -> {
            circularProgress.setVisibility(View.VISIBLE);
            progressText.setVisibility(View.VISIBLE);
            circularProgress.setProgress(gameProgress);
            progressText.setText(gameProgress + "%");
        });

        // ---- Logout Button ----
        btnLogout.setOnClickListener(v -> showLogoutDialog());

        // Add this inside your existing ProfileActivity onCreate() after walletText initialization
        walletText = findViewById(R.id.tvCoins);
        walletText.setText(coins + " Coins");

// Open CouponsActivity when user clicks on walletText
        walletText.setOnClickListener(v -> {
            startActivity(new Intent(ProfileActivity.this, CouponActivity.class));
        });
    }

    private void zoomProfile() {
        ScaleAnimation scale = new ScaleAnimation(
                1f, 1.5f, 1f, 1.5f,
                ScaleAnimation.RELATIVE_TO_SELF, 0.5f,
                ScaleAnimation.RELATIVE_TO_SELF, 0.5f
        );
        scale.setDuration(300);
        scale.setFillAfter(true);
        profileImage.startAnimation(scale);
    }

    private void showImagePickerDialog() {
        String[] options = {"Camera", "Gallery"};
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Set Profile Picture");
        builder.setItems(options, (dialog, which) -> {
            if (which == 0) {
                if (ActivityCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA);
                } else openCamera();
            } else {
                if (ActivityCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, REQUEST_GALLERY);
                } else openGallery();
            }
        });
        builder.show();
    }

    private void openCamera() {
        Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        cameraLauncher.launch(cameraIntent);
    }

    private void openGallery() {
        Intent galleryIntent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        galleryLauncher.launch(galleryIntent);
    }

    private void setupActivityResultLaunchers() {
        cameraLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Bundle extras = result.getData().getExtras();
                        Bitmap imageBitmap = (Bitmap) extras.get("data");
                        profileImage.setImageBitmap(imageBitmap);
                        saveProfileImage(null);
                    }
                }
        );

        galleryLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Uri imageUri = result.getData().getData();
                        try {
                            Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), imageUri);
                            profileImage.setImageBitmap(bitmap);
                            saveProfileImage(imageUri.toString());
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                }
        );
    }

    private void saveProfileImage(String uri) {
        SharedPreferences prefs = getSharedPreferences("USER_DATA", MODE_PRIVATE);
        prefs.edit().putString("profile_image", uri).apply();
    }

    private void loadUserData() {
        SharedPreferences prefs = getSharedPreferences("USER_DATA", MODE_PRIVATE);
        String name = prefs.getString("name", "John Doe");
        String email = prefs.getString("email", "john@email.com");
        String mobile = prefs.getString("mobile", "9876543210");
        String imageUri = prefs.getString("profile_image", null);

        tvName.setText("Name: " + name);
        tvEmail.setText("Email: " + email);
        tvMobile.setText("Mobile: " + mobile);

        if (imageUri != null) profileImage.setImageURI(Uri.parse(imageUri));
    }

    private void loadGameData() {
        SharedPreferences prefs = getSharedPreferences("USER_DATA", MODE_PRIVATE);
        gameProgress = prefs.getInt("progress", 30);
        coins = prefs.getInt("coins", 0);

        // Set wallet
        walletText.setText(coins + " Coins");

        // Keep progress hidden until tap
        circularProgress.setVisibility(View.GONE);
        progressText.setVisibility(View.GONE);
        circularProgress.setProgress(gameProgress);
        progressText.setText(gameProgress + "%");
    }

    private void showLogoutDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Are you sure you want to logout?")
                .setPositiveButton("Yes", (dialog, which) -> logout())
                .setNegativeButton("No", null)
                .show();
    }

    private void logout() {
        SharedPreferences prefs = getSharedPreferences("USER_DATA", MODE_PRIVATE);
        prefs.edit().clear().apply();
        startActivity(new Intent(ProfileActivity.this, LoginActivity.class));
        finish();
    }
}