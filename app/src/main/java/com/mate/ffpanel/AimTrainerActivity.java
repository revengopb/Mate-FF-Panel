package com.mate.ffpanel;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.os.Handler;
import android.os.Looper;
import java.util.Random;

public class AimTrainerActivity extends Activity {

    FrameLayout arena;
    TextView scoreText, timeText;
    int score = 0, seconds = 30;
    boolean running = false;
    Handler handler = new Handler(Looper.getMainLooper());
    Random random = new Random();

    Runnable timer = new Runnable() {
        @Override
        public void run() {
            if (!running) return;

            seconds--;
            timeText.setText("TIME: " + seconds);

            if (seconds <= 0) {
                running = false;
                new android.app.AlertDialog.Builder(
                    AimTrainerActivity.this
                )
                .setTitle("Practice Finished!")
                .setMessage("Your score: " + score)
                .setPositiveButton("RESTART", (d, w) -> startGame())
                .setCancelable(false)
                .show();
            } else {
                handler.postDelayed(this, 1000);
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(16, 20, 16, 16);
        root.setBackgroundColor(Color.rgb(10, 16, 27));

        scoreText = new TextView(this);
        scoreText.setText("SCORE: 0");
        scoreText.setTextColor(Color.WHITE);
        scoreText.setTextSize(20);
        scoreText.setGravity(Gravity.CENTER);

        timeText = new TextView(this);
        timeText.setText("TIME: 30");
        timeText.setTextColor(Color.CYAN);
        timeText.setTextSize(18);
        timeText.setGravity(Gravity.CENTER);

        arena = new FrameLayout(this);
        arena.setBackgroundColor(Color.rgb(25, 35, 50));

        root.addView(scoreText);
        root.addView(timeText);
        root.addView(arena, new LinearLayout.LayoutParams(
            -1, 0, 1
        ));

        Button start = new Button(this);
        start.setText("START PRACTICE");
        start.setOnClickListener(v -> startGame());
        root.addView(start);

        setContentView(root);
    }

    void startGame() {
        handler.removeCallbacks(timer);
        score = 0;
        seconds = 30;
        running = true;
        arena.removeAllViews();
        updateScore();
        timer.run();
        spawnTarget();
    }

    void updateScore() {
        scoreText.setText("SCORE: " + score);
        timeText.setText("TIME: " + seconds);
    }

    void spawnTarget() {
        if (!running) return;

        int size = 90;
        TextView target = new TextView(this);
        target.setText("●");
        target.setTextSize(55);
        target.setTextColor(Color.CYAN);
        target.setGravity(Gravity.CENTER);

        FrameLayout.LayoutParams params =
            new FrameLayout.LayoutParams(size, size);

        int maxX = Math.max(1, arena.getWidth() - size);
        int maxY = Math.max(1, arena.getHeight() - size);

        params.leftMargin = random.nextInt(maxX);
        params.topMargin = random.nextInt(maxY);

        arena.addView(target, params);

        target.setOnClickListener(v -> {
            if (!running) return;

            score++;
            updateScore();
            arena.removeAllViews();
            spawnTarget();
        });
    }

    @Override
    protected void onDestroy() {
        running = false;
        handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}
