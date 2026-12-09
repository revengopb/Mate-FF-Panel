package com.mate.ffpanel;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class DpiActivity extends Activity {

    int blue = Color.rgb(0, 170, 255);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(24, 30, 24, 24);
        root.setBackgroundColor(Color.rgb(10, 16, 27));

        TextView title = new TextView(this);
        title.setText("DPI GUIDE");
        title.setTextColor(blue);
        title.setTextSize(26);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        addInfo(root, "What is DPI?",
            "DPI describes display density. It affects how Android UI elements appear.");

        addInfo(root, "Display Density",
            "Android uses density-independent pixels to keep interface elements consistent.");

        addInfo(root, "Gaming Tip",
            "Use your phone's normal display settings and test sensitivity in practice mode.");

        addInfo(root, "Important",
            "Changing DPI does not automatically improve aim or guarantee headshots.");

        ScrollView scroll = new ScrollView(this);
        scroll.addView(root);
        setContentView(scroll);
    }

    void addInfo(LinearLayout root, String heading, String description) {

        TextView text = new TextView(this);
        text.setText(heading + "\n" + description);
        text.setTextColor(Color.WHITE);
        text.setTextSize(16);
        text.setPadding(15, 20, 15, 20);

        root.addView(text);
    }
}
