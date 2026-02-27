package com.mountreach.civicsan.fragment;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.textfield.TextInputEditText;
import com.mountreach.civicsan.R;
import com.mountreach.civicsan.SmartProrityModel;
import com.mountreach.civicsan.SmartProrityModel;   // ✅ Added

public class ReportFragment extends Fragment {

    TextInputEditText etUserName, etDescription;
    Spinner spIssueType;
    Button btnSubmit, btnUploadImage;
    Uri imageUri;

    private static final int IMAGE_REQUEST = 1;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_report, container, false);

        etUserName = view.findViewById(R.id.etUserName);
        etDescription = view.findViewById(R.id.etDescription);
        spIssueType = view.findViewById(R.id.spIssueType);
        btnSubmit = view.findViewById(R.id.btnSubmit);
        btnUploadImage = view.findViewById(R.id.btnUploadImage);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                requireContext(),
                R.array.issue_types,
                android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spIssueType.setAdapter(adapter);

        btnUploadImage.setOnClickListener(v -> openGallery());
        btnSubmit.setOnClickListener(v -> sendReportViaWhatsApp());

        return view;
    }

    private void openGallery() {
        Intent intent = new Intent(Intent.ACTION_PICK,
                android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, IMAGE_REQUEST);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode,
                                 @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == IMAGE_REQUEST &&
                resultCode == getActivity().RESULT_OK &&
                data != null) {

            imageUri = data.getData();
            Toast.makeText(getContext(), "Image Selected", Toast.LENGTH_SHORT).show();
        }
    }

    private void sendReportViaWhatsApp() {

        String name = etUserName.getText() != null ? etUserName.getText().toString().trim() : "";
        String desc = etDescription.getText() != null ? etDescription.getText().toString().trim() : "";
        Object selectedItem = spIssueType.getSelectedItem();

        if (TextUtils.isEmpty(name)) {
            etUserName.setError("Enter Name");
            return;
        }

        if (TextUtils.isEmpty(desc)) {
            etDescription.setError("Enter Description");
            return;
        }

        if (selectedItem == null) {
            Toast.makeText(getContext(), "Select Issue Type", Toast.LENGTH_SHORT).show();
            return;
        }

        String issueType = selectedItem.toString();

        // 🔥 SMART PRIORITY CALCULATION
        int reportCount = 1;              // default (can connect SQLite later)
        int daysPending = 0;              // new report
        boolean isPublic = true;          // assume public
        boolean isImportantLocation = false;

        int score = SmartProrityModel.calculatePriorityScore(
                issueType,
                reportCount,
                daysPending,
                isPublic,
                isImportantLocation
        );

        String level = SmartProrityModel.getPriorityLevel(score);

        // 📩 WhatsApp Message with AI Priority
        String message = "🚻 New Toilet Report\n\n"
                + "Name: " + name + "\n"
                + "Issue: " + issueType + "\n"
                + "Description: " + desc + "\n\n"
                + "🔥 Priority Level: " + level + "\n"
                + "📊 Priority Score: " + score;

        String phoneNumber = "919307771427";

        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("image/*");
        intent.setPackage("com.whatsapp");

        intent.putExtra(Intent.EXTRA_TEXT, message);

        if (imageUri != null) {
            intent.putExtra(Intent.EXTRA_STREAM, imageUri);
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        }

        intent.putExtra("jid", phoneNumber + "@s.whatsapp.net");

        try {
            startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getContext(), "WhatsApp not installed.", Toast.LENGTH_SHORT).show();
        }

        etUserName.setText("");
        etDescription.setText("");
        spIssueType.setSelection(0);
        imageUri = null;
    }
}