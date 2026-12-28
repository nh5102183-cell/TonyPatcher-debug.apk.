package com.tonytools;

import android.app.Activity;
import android.os.Bundle;
import android.os.Build;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.graphics.Color;
import android.graphics.Typeface;
import android.util.TypedValue;

public class MainActivity extends Activity {
    private int dp(float value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView v = new TextView(this);
        v.setText(value);
        v.setTextSize(TypedValue.COMPLEX_UNIT_SP, size);
        v.setTextColor(color);
        if (bold) v.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return v;
    }

    private void addCard(LinearLayout parent, String heading, String detail) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(16), dp(14), dp(16), dp(14));
        card.setBackgroundColor(Color.rgb(30, 41, 59));
        card.addView(text(heading, 15, Color.WHITE, true));
        LinearLayout.LayoutParams body = new LinearLayout.LayoutParams(-1, -2);
        body.topMargin = dp(6);
        card.addView(text(detail, 13, Color.rgb(203, 213, 225), false), body);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -2);
        params.bottomMargin = dp(12);
        parent.addView(card, params);
    }

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(16, 24, 39));
        getWindow().setNavigationBarColor(Color.rgb(16, 24, 39));

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(Color.rgb(16, 24, 39));
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(20), dp(24), dp(20), dp(20));
        scroll.addView(page);

        page.addView(text("TONYTOOLS / ANDROID UTILITY", 12,
                Color.rgb(96, 165, 250), true));
        TextView title = text("Device Dashboard", 27, Color.WHITE, true);
        LinearLayout.LayoutParams titleParams = new LinearLayout.LayoutParams(-1, -2);
        titleParams.topMargin = dp(18);
        page.addView(title, titleParams);

        TextView subtitle = text("Local device information and quick diagnostics",
                13, Color.rgb(148, 163, 184), false);
        LinearLayout.LayoutParams subParams = new LinearLayout.LayoutParams(-1, -2);
        subParams.topMargin = dp(6);
        subParams.bottomMargin = dp(22);
        page.addView(subtitle, subParams);

        addCard(page, "DEVICE", Build.MANUFACTURER + " " + Build.MODEL);
        addCard(page, "ANDROID VERSION",
                "Android " + Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT + ")");
        addCard(page, "CPU ABI",
                Build.SUPPORTED_ABIS.length > 0 ? Build.SUPPORTED_ABIS[0] : "Unknown");
        addCard(page, "APP VERSION", "TonyTools 1.0");

        Button refresh = new Button(this);
        refresh.setText("Refresh device information");
        refresh.setAllCaps(false);
        refresh.setOnClickListener(v ->
                subtitle.setText("Updated just now · " + Build.MODEL));
        page.addView(refresh, new LinearLayout.LayoutParams(-1, -2));

        TextView footer = text("TONYTOOLS • Runs locally • No root required",
                11, Color.rgb(100, 116, 139), false);
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams footerParams = new LinearLayout.LayoutParams(-1, -2);
        footerParams.topMargin = dp(24);
        page.addView(footer, footerParams);
        setContentView(scroll);
    }
}
