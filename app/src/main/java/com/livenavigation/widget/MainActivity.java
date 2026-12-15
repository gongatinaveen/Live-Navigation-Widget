
package com.livenavigation.widget;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    LinearLayout root;
    TextView distance, time, traffic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(24, 30, 24, 24);
        root.setBackgroundColor(Color.rgb(5, 15, 35));

        TextView title = new TextView(this);
        title.setText("LIVE NAVIGATION");
        title.setTextColor(Color.WHITE);
        title.setTextSize(25);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Resizable Navigation Widget");
        subtitle.setTextColor(Color.CYAN);
        subtitle.setGravity(Gravity.CENTER);
        root.addView(subtitle);

        addToggle("OFF KM", 0);
        addToggle("OFF TIME", 1);
        addToggle("OFF TRAFFIC", 2);

        TextView map = new TextView(this);
        map.setText("\n\n       LIVE MAP\n\n       Navigation Route\n\n       ▲\n\n");
        map.setTextColor(Color.CYAN);
        map.setTextSize(22);
        map.setGravity(Gravity.CENTER);
        map.setBackgroundColor(Color.rgb(15, 40, 65));
        root.addView(map);

        distance = addInfo("18.5 km  |  Turn right in 800 m");
        time = addInfo("32 min  |  ETA 11:28 AM");
        traffic = addInfo("Heavy Traffic");

        setContentView(root);
    }

    TextView addInfo(String text) {
        TextView view = new TextView(this);
        view.setText(text);
        view.setTextColor(Color.WHITE);
        view.setTextSize(18);
        view.setPadding(15, 20, 15, 20);
        root.addView(view);
        return view;
    }

    void addToggle(String label, int type) {
        Switch button = new Switch(this);
        button.setText(label);
        button.setTextColor(Color.WHITE);
        button.setTextSize(18);
        button.setPadding(5, 20, 5, 20);

        button.setOnCheckedChangeListener((v, checked) -> {
            if (type == 0 && distance != null)
                distance.setVisibility(checked ? 8 : 0);

            if (type == 1 && time != null)
                time.setVisibility(checked ? 8 : 0);

            if (type == 2 && traffic != null)
                traffic.setVisibility(checked ? 8 : 0);
        });

        root.addView(button);
    }
}
