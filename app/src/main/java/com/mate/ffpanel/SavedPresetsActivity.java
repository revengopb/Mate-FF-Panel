package com.mate.ffpanel;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import android.content.SharedPreferences;

public class SavedPresetsActivity extends Activity {

    LinearLayout root;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22, 25, 22, 25);
        root.setBackgroundColor(Color.rgb(10, 16, 27));

        ScrollView scroll = new ScrollView(this);
        scroll.addView(root);
        setContentView(scroll);

        TextView title = new TextView(this);
        title.setText("SAVED PRESETS");
        title.setTextColor(Color.rgb(0, 170, 255));
        title.setTextSize(25);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        showSensitivity();
        showHud();
    }

    void addInfo(String heading, String content) {
        TextView text = new TextView(this);
        text.setText(heading + "\n" + content);
        text.setTextColor(Color.WHITE);
        text.setTextSize(15);
        text.setPadding(12, 18, 12, 18);
        root.addView(text);
    }

    void showSensitivity() {
        SharedPreferences p =
            getSharedPreferences("MateSensitivity", MODE_PRIVATE);

        addInfo("SENSITIVITY PRESET",
            "General: " + p.getInt("general", 100) +
            "\nRed Dot: " + p.getInt("redDot", 90) +
            "\n2X Scope: " + p.getInt("scope2x", 85) +
            "\n4X Scope: " + p.getInt("scope4x", 75) +
            "\nSniper: " + p.getInt("sniper", 50));
    }

    void showHud() {
        SharedPreferences p =
            getSharedPreferences("MateHUD", MODE_PRIVATE);

        String notes = p.getString("notes", "");

        if (notes.isEmpty()) {
            notes = "No HUD notes saved yet.";
        }

        addInfo("HUD PRESET", notes);
    }
}
