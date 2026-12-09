package com.mate.ffpanel;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import android.content.SharedPreferences;

public class SensitivityActivity extends Activity {

    LinearLayout root;
    SharedPreferences prefs;

    EditText general, redDot, scope2x, scope4x, sniper;

    int blue = Color.rgb(0, 170, 255);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prefs = getSharedPreferences("MateSensitivity", MODE_PRIVATE);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22, 25, 22, 25);
        root.setBackgroundColor(Color.rgb(10, 16, 27));

        ScrollView scroll = new ScrollView(this);
        scroll.addView(root);
        setContentView(scroll);

        TextView title = new TextView(this);
        title.setText("SENSITIVITY MANAGER");
        title.setTextColor(blue);
        title.setTextSize(23);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        general = addField("General", "general");
        redDot = addField("Red Dot", "redDot");
        scope2x = addField("2X Scope", "scope2x");
        scope4x = addField("4X Scope", "scope4x");
        sniper = addField("Sniper Scope", "sniper");

        Button save = new Button(this);
        save.setText("SAVE PRESET");
        root.addView(save);

        Button load = new Button(this);
        load.setText("LOAD PRESET");
        root.addView(load);

        save.setOnClickListener(v -> savePreset());
        load.setOnClickListener(v -> loadPreset());

        loadPreset();
    }

    EditText addField(String label, String key) {

        TextView title = new TextView(this);
        title.setText(label);
        title.setTextColor(Color.WHITE);
        title.setPadding(0, 15, 0, 5);
        root.addView(title);

        EditText field = new EditText(this);
        field.setSingleLine(true);
        field.setInputType(2);
        field.setHint("Enter value (0-200)");
        field.setTextColor(Color.WHITE);
        field.setHintTextColor(Color.GRAY);
        root.addView(field);

        return field;
    }

    void savePreset() {

        if (!valid(general) || !valid(redDot)
                || !valid(scope2x) || !valid(scope4x)
                || !valid(sniper)) {
            Toast.makeText(this,
                "Enter values between 0 and 200",
                Toast.LENGTH_SHORT).show();
            return;
        }

        prefs.edit()
            .putInt("general", value(general))
            .putInt("redDot", value(redDot))
            .putInt("scope2x", value(scope2x))
            .putInt("scope4x", value(scope4x))
            .putInt("sniper", value(sniper))
            .apply();

        Toast.makeText(this,
            "Preset saved!",
            Toast.LENGTH_SHORT).show();
    }

    void loadPreset() {

        general.setText(String.valueOf(prefs.getInt("general", 100)));
        redDot.setText(String.valueOf(prefs.getInt("redDot", 90)));
        scope2x.setText(String.valueOf(prefs.getInt("scope2x", 85)));
        scope4x.setText(String.valueOf(prefs.getInt("scope4x", 75)));
        sniper.setText(String.valueOf(prefs.getInt("sniper", 50)));

        Toast.makeText(this,
            "Preset loaded!",
            Toast.LENGTH_SHORT).show();
    }

    boolean valid(EditText field) {
        try {
            int n = Integer.parseInt(field.getText().toString());
            return n >= 0 && n <= 200;
        } catch (Exception e) {
            return false;
        }
    }

    int value(EditText field) {
        return Integer.parseInt(field.getText().toString());
    }
}
