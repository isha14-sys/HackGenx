package com.mountreach.civicsan.fragment;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.mountreach.civicsan.R;

public class StatusFragment extends Fragment {

    private RatingBar ratingBar, avgRatingBar;
    private EditText etFeedback;
    private Button btnSubmit;
    private TextView txtBigAverage, txtTotalReviews, txtRecentFeedback, txtMood;
    private ProgressBar progress5, progress4, progress3;

    private SharedPreferences prefs;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_status, container, false);

        ratingBar = view.findViewById(R.id.ratingBar);
        avgRatingBar = view.findViewById(R.id.avgRatingBar);
        etFeedback = view.findViewById(R.id.etFeedback);
        btnSubmit = view.findViewById(R.id.btnSubmitFeedback);

        txtBigAverage = view.findViewById(R.id.txtBigAverage);
        txtTotalReviews = view.findViewById(R.id.txtTotalReviews);
        txtRecentFeedback = view.findViewById(R.id.txtRecentFeedback);
        txtMood = view.findViewById(R.id.txtMood);

        progress5 = view.findViewById(R.id.progress5);
        progress4 = view.findViewById(R.id.progress4);
        progress3 = view.findViewById(R.id.progress3);

        prefs = requireContext().getSharedPreferences("FeedbackData", 0);

        loadFeedback();

        btnSubmit.setOnClickListener(v -> submitFeedback());

        return view;
    }

    private void submitFeedback() {

        float rating = ratingBar.getRating();
        String feedback = etFeedback.getText().toString().trim();

        if (rating == 0) {
            Toast.makeText(getContext(), "Please give rating", Toast.LENGTH_SHORT).show();
            return;
        }

        int totalUsers = prefs.getInt("total_users", 0);
        float totalRating = prefs.getFloat("total_rating", 0);

        int count5 = prefs.getInt("count5", 0);
        int count4 = prefs.getInt("count4", 0);
        int count3 = prefs.getInt("count3", 0);

        totalUsers++;
        totalRating += rating;

        if (rating == 5) count5++;
        if (rating == 4) count4++;
        if (rating == 3) count3++;

        SharedPreferences.Editor editor = prefs.edit();
        editor.putInt("total_users", totalUsers);
        editor.putFloat("total_rating", totalRating);
        editor.putInt("count5", count5);
        editor.putInt("count4", count4);
        editor.putInt("count3", count3);
        editor.putString("last_feedback", feedback);
        editor.apply();

        ratingBar.setRating(0);
        etFeedback.setText("");

        Toast.makeText(getContext(), "Thank you for your feedback 🙏", Toast.LENGTH_SHORT).show();

        loadFeedback();
    }

    private void loadFeedback() {

        int totalUsers = prefs.getInt("total_users", 0);
        float totalRating = prefs.getFloat("total_rating", 0);

        int count5 = prefs.getInt("count5", 0);
        int count4 = prefs.getInt("count4", 0);
        int count3 = prefs.getInt("count3", 0);

        String lastFeedback = prefs.getString("last_feedback", "No feedback yet");

        float average = 0;
        if (totalUsers > 0) {
            average = totalRating / totalUsers;
        }

        txtBigAverage.setText(String.format("%.1f", average));
        avgRatingBar.setRating(average);
        txtTotalReviews.setText(totalUsers + " Reviews");

        txtRecentFeedback.setText("Recent Feedback:\n\"" + lastFeedback + "\"");

        if (totalUsers > 0) {
            progress5.setProgress((count5 * 100) / totalUsers);
            progress4.setProgress((count4 * 100) / totalUsers);
            progress3.setProgress((count3 * 100) / totalUsers);
        }

        if (average >= 4) {
            txtMood.setText("😊 Excellent");
        } else if (average >= 2.5) {
            txtMood.setText("😐 Average");
        } else if (totalUsers == 0) {
            txtMood.setText("No feedback yet");
        } else {
            txtMood.setText("😞 Poor");
        }
    }
}