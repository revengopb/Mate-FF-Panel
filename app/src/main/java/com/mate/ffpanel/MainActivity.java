package com.mate.ffpanel;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {

    LinearLayout root;
    int blue = Color.rgb(0, 170, 255);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22, 30, 22, 30);
        root.setBackgroundColor(Color.rgb(10, 16, 27));

        scroll.addView(root);
        setContentView(scroll);

        addTitle("MATE FF PANEL");
        addSubtitle("ANDROID GAMING UTILITY");

        addSection("AIM TRAINING");
        addTool("Aim Practice", "Practice target tracking");
        addTool("Headshot Practice", "Improve your aiming skills");
        addTool("Reaction Test", "Test your reaction speed");

        addSection("SENSITIVITY");
        addTool("Sensitivity Manager", "Save custom sensitivity presets");
        addTool("DPI Guide", "View Android DPI information");
        addTool("HUD Customizer", "Plan your custom HUD layout");

        addSection("SETTINGS");
        addTool("Saved Presets", "Manage your configurations");
        addTool("About Mate FF", "Version 1.0.0");

        addSubtitle("MATE FF PANEL • VERSION 1.0.0");
    }

    void addTitle(String value) {
        TextView title = new TextView(this);
        title.setText(value);
        title.setTextColor(blue);
        title.setTextSize(27);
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
        card.setBackgroundColor(Color.rgb(28, 39, 55));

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

        button.setOnClickListener(v ->
            Toast.makeText(this, name, Toast.LENGTH_SHORT).show()
        );

        card.addView(title);
        card.addView(info);
        card.addView(button);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                -1, -2
            );
        params.setMargins(0, 8, 0, 8);

        root.addView(card, params);
    }
}
