
package com.mate.ffpanel;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.content.Intent;
import android.view.Gravity;
import android.widget.*;
import android.view.View;
import android.graphics.drawable.GradientDrawable;

public class MainActivity extends Activity {

    LinearLayout root;

    int blue = Color.rgb(0, 170, 255);
    int background = Color.rgb(10, 16, 27);
    int panel = Color.rgb(28, 39, 55);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(20, 25, 20, 25);
        root.setBackgroundColor(background);

        scroll.addView(root);
        setContentView(scroll);

        buildDashboard();
    }

    void buildDashboard() {

        addTitle("MATE FF PANEL");
        addSubtitle("ANDROID GAMING UTILITY");

        addSection("AIM TRAINING");

        addTool("Aim Practice",
                "Practice target tracking");

        addTool("Headshot Practice",
                "Improve your aiming skills");

        addTool("Reaction Test",
                "Test your reaction speed");

        addSection("SENSITIVITY");

        addTool("Sensitivity Manager",
                "Save custom sensitivity presets");

        addTool("DPI Guide",
                "View Android DPI information");

        addTool("HUD Customizer",
                "Plan your custom HUD layout");

        addSection("SETTINGS");

        addTool("Saved Presets",
                "Manage your configurations");

        addTool("About Mate FF",
                "Version 1.0.0");

        addSubtitle("MATE FF PANEL • VERSION 1.0.0");
    }

    void addTitle(String value) {

        TextView title = new TextView(this);
        title.setText(value);
        title.setTextColor(blue);
        title.setTextSize(28);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 20, 0, 8);

        root.addView(title);
    }

    void addSubtitle(String value) {

        TextView text = new TextView(this);
        text.setText(value);
        text.setTextColor(Color.LTGRAY);
        text.setTextSize(12);
        text.setGravity(Gravity.CENTER);
        text.setPadding(0, 8, 0, 20);

        root.addView(text);
    }

    void addSection(String value) {

        TextView section = new TextView(this);
        section.setText(value);
        section.setTextColor(blue);
        section.setTextSize(16);
        section.setTypeface(null, Typeface.BOLD);
        section.setPadding(0, 22, 0, 10);

        root.addView(section);
    }

    void addTool(String name, String description) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(18, 16, 18, 16);
        card.setBackground(createBackground(panel));

        TextView title = new TextView(this);
        title.setText(name);
        title.setTextColor(Color.WHITE);
        title.setTextSize(17);
        title.setTypeface(null, Typeface.BOLD);

        TextView info = new TextView(this);
        info.setText(description);
        info.setTextColor(Color.LTGRAY);
        info.setTextSize(12);
        info.setPadding(0, 5, 0, 10);

        Button button = new Button(this);
        button.setText("OPEN");
        button.setTextColor(Color.WHITE);
        button.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(blue)
        );

        button.setOnClickListener(v -> openTool(name));

        card.addView(title);
        card.addView(info);
        card.addView(button);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, -2);

        params.setMargins(0, 8, 0, 8);

        root.addView(card, params);
    }

    GradientDrawable createBackground(int color) {

        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(20);
        drawable.setStroke(1, blue);

        return drawable;
    }

    void openTool(String name) {

        if (name.equals("Aim Practice")
                || name.equals("Headshot Practice")
                || name.equals("Reaction Test")) {

            Intent intent = new Intent(
                MainActivity.this,
                AimTrainerActivity.class
            );

            startActivity(intent);

        } else if (name.equals("About Mate FF")) {

            new android.app.AlertDialog.Builder(this)
                .setTitle("Mate FF Panel")
                .setMessage(
                    "Version: 1.0.0\n\n" +
                    "Android Gaming Utility\n" +
                    "Created by Mate FF"
                )
                .setPositiveButton("OK", null)
                .show();

        } else {

            Toast.makeText(
                this,
                name + " coming soon!",
                Toast.LENGTH_SHORT
            ).show();
        }
    }
}
