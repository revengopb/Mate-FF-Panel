package com.mate.ffpanel;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import android.content.SharedPreferences;

public class HudActivity extends Activity {

    LinearLayout root;
    EditText notes;
    SharedPreferences prefs;

    int blue = Color.rgb(0, 170, 255);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prefs = getSharedPreferences("MateHUD", MODE_PRIVATE);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(20, 25, 20, 25);
        root.setBackgroundColor(Color.rgb(10, 16, 27));

        ScrollView scroll = new ScrollView(this);
        scroll.addView(root);
        setContentView(scroll);

        TextView title = new TextView(this);
        title.setText("HUD CUSTOMIZER");
        title.setTextColor(blue);
        title.setTextSize(25);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        addInfo("FIRE BUTTON", "Plan your preferred fire button position.");
        addInfo("JOYSTICK", "Plan your movement control position.");
        addInfo("SCOPE BUTTON", "Plan your scope button placement.");

        TextView label = new TextView(this);
        label.setText("MY HUD NOTES");
        label.setTextColor(Color.WHITE);
        label.setPadding(0, 20, 0, 8);
        root.addView(label);

        notes = new EditText(this);
        notes.setTextColor(Color.WHITE);
        notes.setHintTextColor(Color.GRAY);
        notes.setHint("Write your HUD layout notes...");
        notes.setMinLines(4);
        notes.setGravity(Gravity.TOP);
        root.addView(notes);

        Button save = new Button(this);
        save.setText("SAVE HUD");
        root.addView(save);

        Button load = new Button(this);
        load.setText("LOAD HUD");
        root.addView(load);

        save.setOnClickListener(v -> {
            prefs.edit().putString(
                "notes", notes.getText().toString()
            ).apply();

            Toast.makeText(this, "HUD saved!",
                Toast.LENGTH_SHORT).show();
        });

        load.setOnClickListener(v -> {
            notes.setText(prefs.getString("notes", ""));

            Toast.makeText(this, "HUD loaded!",
                Toast.LENGTH_SHORT).show();
        });

        notes.setText(prefs.getString("notes", ""));
    }

    void addInfo(String heading, String description) {
        TextView text = new TextView(this);
        text.setText(heading + "\n" + description);
        text.setTextColor(Color.WHITE);
        text.setTextSize(16);
        text.setPadding(15, 20, 15, 20);
        root.addView(text);
    }
}
