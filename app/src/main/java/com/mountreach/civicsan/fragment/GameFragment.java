package com.mountreach.civicsan.fragment;

import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

import androidx.fragment.app.Fragment;

import com.mountreach.civicsan.R;

public class GameFragment extends Fragment {

    private TextView tvTimer, tvScore;
    private ProgressBar progressBar;
    private int score = 0;
    private int cleaned = 0;
    private CountDownTimer timer;
    private MediaPlayer mediaPlayer;

    private LinearLayout startLayout;
    private RelativeLayout gameLayout;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_game, container, false);

        startLayout = view.findViewById(R.id.startLayout);
        gameLayout = view.findViewById(R.id.gameLayout);

        Button btnStart = view.findViewById(R.id.btnStart);
        tvTimer = view.findViewById(R.id.tvTimer);
        tvScore = view.findViewById(R.id.tvScore);
        progressBar = view.findViewById(R.id.progressBar);

        ImageView imgTrash = view.findViewById(R.id.imgTrash);
        ImageView imgSink = view.findViewById(R.id.imgSink);
        ImageView imgTissue = view.findViewById(R.id.imgTissue);
        ImageView imgMop = view.findViewById(R.id.imgMop);
        ImageView imgSpray = view.findViewById(R.id.imgSpray);

        btnStart.setOnClickListener(v -> {
            startLayout.setVisibility(View.GONE);
            gameLayout.setVisibility(View.VISIBLE);
            startGame();
        });

        View.OnClickListener cleanListener = v -> {
            if (v.getVisibility() == View.VISIBLE) {

                mediaPlayer = MediaPlayer.create(getContext(), R.raw.clean_sound);
                mediaPlayer.start();

                animateClean(v);
                showPoints(v);

                score += 20;
                cleaned++;
                tvScore.setText("⭐ " + score);
                progressBar.setProgress(cleaned);

                if (cleaned == 5) {
                    finishGame(true);
                }
            }
        };

        imgTrash.setOnClickListener(cleanListener);
        imgSink.setOnClickListener(cleanListener);
        imgTissue.setOnClickListener(cleanListener);
        imgMop.setOnClickListener(cleanListener);
        imgSpray.setOnClickListener(cleanListener);

        return view;
    }

    private void startGame() {
        timer = new CountDownTimer(45000, 1000) {
            public void onTick(long millisUntilFinished) {
                tvTimer.setText("⏳ " + millisUntilFinished / 1000);
            }

            public void onFinish() {
                finishGame(false);
            }
        }.start();
    }

    private void animateClean(View view) {
        view.animate()
                .scaleX(0f)
                .scaleY(0f)
                .alpha(0f)
                .setDuration(400)
                .withEndAction(() -> view.setVisibility(View.INVISIBLE))
                .start();
    }

    private void showPoints(View v) {
        TextView points = new TextView(getContext());
        points.setText("+20");
        points.setTextSize(18);
        points.setTextColor(Color.GREEN);
        points.setX(v.getX());
        points.setY(v.getY());

        ((ViewGroup) v.getParent()).addView(points);

        points.animate()
                .translationYBy(-100)
                .alpha(0f)
                .setDuration(800)
                .withEndAction(() ->
                        ((ViewGroup) v.getParent()).removeView(points))
                .start();
    }

    // ---- Updated finishGame with SharedPreferences integration ----
    private void finishGame(boolean win) {
        if (timer != null) timer.cancel();

        SharedPreferences prefs = getActivity().getSharedPreferences("USER_DATA", getActivity().MODE_PRIVATE);
        int gamePoints = prefs.getInt("game_points", 0);
        int walletCoins = prefs.getInt("coins", 0);

        if (win) {
            // Add 100 points for a win
            gamePoints += 100;

            // Convert every 100 game points to 10 wallet coins
            int coinsToAdd = (gamePoints / 100) * 10;
            walletCoins += coinsToAdd;

            // Keep leftover points
            gamePoints = gamePoints % 100;

            // Save back
            SharedPreferences.Editor editor = prefs.edit();
            editor.putInt("game_points", gamePoints);
            editor.putInt("coins", walletCoins);
            editor.apply();
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle(win ? "🎉 Cleaned Successfully!" : "⏰ Time Over!");
        builder.setMessage("Your Score: " + score + "\nWallet Coins: " + walletCoins);
        builder.setPositiveButton("Play Again", (d, i) -> requireActivity()
                .getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, new GameFragment())
                .commit());
        builder.setNegativeButton("Close", null);
        builder.show();
    }
}