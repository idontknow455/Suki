package com.tsuki.mai.tools;

import android.app.Activity;
import android.app.Dialog;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.Locale;
import org.mozilla.javascript.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class LuminarPanel {
    static final int ACCENT = -8622849;

    /* JADX INFO: renamed from: BG */
    static final int f123BG = -15658474;
    static final int CARD = -15000284;
    static final int DIM = -7630946;
    static final int TEXT = -855049;

    /* JADX INFO: renamed from: a */
    private final Activity f124a;
    private final SharedPreferences prefs;
    private TextView status;

    private LuminarPanel(Activity activity) {
        this.f124a = activity;
        this.prefs = activity.getSharedPreferences("luminar_speed_v5", 0);
    }

    public static void show(Activity activity) {
        new LuminarPanel(activity).open();
    }

    private void open() {
        final Dialog dialog = new Dialog(this.f124a);
        dialog.requestWindowFeature(1);
        LinearLayout linearLayoutColumn = column();
        linearLayoutColumn.setPadding(m72dp(16.0f), m72dp(14.0f), m72dp(16.0f), m72dp(20.0f));
        linearLayoutColumn.setBackground(round(f123BG, 24));
        LinearLayout linearLayout = new LinearLayout(this.f124a);
        linearLayout.setGravity(16);
        linearLayout.addView(label("Luminar", 22, TEXT), new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewLabel = label("✕", 20, DIM);
        textViewLabel.setPadding(m72dp(16.0f), m72dp(8.0f), m72dp(4.0f), m72dp(8.0f));
        textViewLabel.setOnClickListener(new View.OnClickListener() { // from class: com.tsuki.mai.tools.LuminarPanel.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        linearLayout.addView(textViewLabel);
        linearLayoutColumn.addView(linearLayout);
        this.status = label("Select a video layer, then pick an action.", 13, DIM);
        this.status.setPadding(0, m72dp(4.0f), 0, m72dp(4.0f));
        linearLayoutColumn.addView(this.status);
        LinearLayout linearLayoutColumn2 = column();
        LinearLayout linearLayoutCard = card(linearLayoutColumn2, "Speed");
        final SeekBar seekBarSlider = slider(linearLayoutCard, "Speed", "speed", 100.0f, 10.0f, 400.0f, 1, "%.0f%%");
        LinearLayout linearLayout2 = new LinearLayout(this.f124a);
        for (final int i : new int[]{25, 50, 100, Context.VERSION_ES6}) {
            Button button = button(i + "%", -14013129);
            button.setOnClickListener(new View.OnClickListener() { // from class: com.tsuki.mai.tools.LuminarPanel.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    seekBarSlider.setProgress(i - 10);
                }
            });
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, m72dp(42.0f), 1.0f);
            layoutParams.setMargins(m72dp(3.0f), 0, m72dp(3.0f), 0);
            linearLayout2.addView(button, layoutParams);
        }
        linearLayoutCard.addView(linearLayout2);
        action(linearLayoutCard, "Apply speed", new Runnable() { // from class: com.tsuki.mai.tools.LuminarPanel.3
            @Override // java.lang.Runnable
            public void run() {
                LuminarPanel.this.invoke("applySpeed", LuminarPanel.this.prefs.getFloat("speed", 100.0f));
            }
        });
        LinearLayout linearLayoutCard2 = card(linearLayoutColumn2, "Duplicate frames");
        slider(linearLayoutCard2, "Sensitivity (lower removes more)", "ff_sens", 0.8f, 0.0f, 1.0f, 100, "%.2f");
        toggle(linearLayoutCard2, "Keep small movement", "ff_rescue");
        toggle(linearLayoutCard2, "Count scene cuts", "ff_guard");
        slider(linearLayoutCard2, "Scene-cut threshold", "ff_thresh", 38.0f, 0.0f, 100.0f, 1, "%.0f");
        action(linearLayoutCard2, "Cut duplicates", new Runnable() { // from class: com.tsuki.mai.tools.LuminarPanel.4
            @Override // java.lang.Runnable
            public void run() {
                LuminarPanel.this.cut();
            }
        });
        LinearLayout linearLayoutCard3 = card(linearLayoutColumn2, "Motion blur");
        action(linearLayoutCard3, "Turn on", new Runnable() { // from class: com.tsuki.mai.tools.LuminarPanel.5
            @Override // java.lang.Runnable
            public void run() {
                LuminarPanel.this.invoke("applyMotionBlur", 1.0f);
            }
        });
        action(linearLayoutCard3, "Turn off", new Runnable() { // from class: com.tsuki.mai.tools.LuminarPanel.6
            @Override // java.lang.Runnable
            public void run() {
                LuminarPanel.this.invoke("applyMotionBlur", 0.0f);
            }
        });
        ScrollView scrollView = new ScrollView(this.f124a);
        scrollView.addView(linearLayoutColumn2);
        linearLayoutColumn.addView(scrollView);
        dialog.setContentView(linearLayoutColumn);
        dialog.show();
        Window window = dialog.getWindow();
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setGravity(80);
        window.setLayout(-1, (int) (this.f124a.getResources().getDisplayMetrics().heightPixels * 0.75f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void invoke(String str, float f) {
        try {
            Method declaredMethod = LuminarTools.class.getDeclaredMethod(str, Activity.class, Float.TYPE);
            declaredMethod.setAccessible(true);
            this.status.setText((String) declaredMethod.invoke(null, this.f124a, Float.valueOf(f)));
        } catch (Throwable th) {
            this.status.setText("Failed: " + th.getClass().getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cut() {
        try {
            Method declaredMethod = LuminarTools.class.getDeclaredMethod("bridge", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, new Object[0]);
            Method declaredMethod2 = LuminarTools.class.getDeclaredMethod("selectedLayer", Object.class);
            declaredMethod2.setAccessible(true);
            String str = (String) declaredMethod2.invoke(null, objInvoke);
            if (str == null) {
                this.status.setText("Select a layer in the timeline first");
            } else {
                LuminarCutFix.start(objInvoke, str, 1, this.prefs.getFloat("ff_sens", 0.8f), this.prefs.getBoolean("ff_rescue", false), this.prefs.getBoolean("ff_guard", false), this.prefs.getFloat("ff_thresh", 38.0f), this.status);
            }
        } catch (Throwable th) {
            this.status.setText("Failed: " + th.getClass().getSimpleName());
        }
    }

    private SeekBar slider(LinearLayout linearLayout, final String str, final String str2, float f, final float f2, float f3, final int i, final String str3) {
        float f4 = this.prefs.getFloat(str2, f);
        final TextView textViewLabel = label(str + "  " + String.format(Locale.US, str3, Float.valueOf(f4)), 14, TEXT);
        linearLayout.addView(textViewLabel);
        SeekBar seekBar = new SeekBar(this.f124a);
        seekBar.setMax(Math.round((f3 - f2) * i));
        seekBar.setProgress(Math.round((f4 - f2) * i));
        seekBar.setPadding(m72dp(12.0f), m72dp(12.0f), m72dp(12.0f), m72dp(16.0f));
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.tsuki.mai.tools.LuminarPanel.7
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i2, boolean z) {
                float f5 = f2 + (i2 / i);
                LuminarPanel.this.prefs.edit().putFloat(str2, f5).apply();
                textViewLabel.setText(str + "  " + String.format(Locale.US, str3, Float.valueOf(f5)));
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }
        });
        linearLayout.addView(seekBar);
        return seekBar;
    }

    private void toggle(LinearLayout linearLayout, String str, final String str2) {
        Switch r0 = new Switch(this.f124a);
        r0.setText(str);
        r0.setTextColor(TEXT);
        r0.setChecked(this.prefs.getBoolean(str2, false));
        r0.setPadding(0, m72dp(6.0f), 0, m72dp(10.0f));
        r0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tsuki.mai.tools.LuminarPanel.8
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                LuminarPanel.this.prefs.edit().putBoolean(str2, z).apply();
            }
        });
        linearLayout.addView(r0);
    }

    private void action(LinearLayout linearLayout, String str, final Runnable runnable) {
        Button button = button(str, ACCENT);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.tsuki.mai.tools.LuminarPanel.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                runnable.run();
            }
        });
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, m72dp(46.0f));
        layoutParams.topMargin = m72dp(8.0f);
        linearLayout.addView(button, layoutParams);
    }

    private LinearLayout card(LinearLayout linearLayout, String str) {
        LinearLayout linearLayoutColumn = column();
        linearLayoutColumn.setPadding(m72dp(14.0f), m72dp(12.0f), m72dp(14.0f), m72dp(14.0f));
        linearLayoutColumn.setBackground(round(CARD, 16));
        TextView textViewLabel = label(str.toUpperCase(Locale.US), 12, DIM);
        textViewLabel.setPadding(0, 0, 0, m72dp(10.0f));
        linearLayoutColumn.addView(textViewLabel);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = m72dp(10.0f);
        linearLayout.addView(linearLayoutColumn, layoutParams);
        return linearLayoutColumn;
    }

    private Button button(String str, int i) {
        Button button = new Button(this.f124a);
        button.setText(str);
        button.setAllCaps(false);
        button.setTextColor(TEXT);
        button.setBackground(round(i, 12));
        return button;
    }

    private LinearLayout column() {
        LinearLayout linearLayout = new LinearLayout(this.f124a);
        linearLayout.setOrientation(1);
        return linearLayout;
    }

    private TextView label(String str, int i, int i2) {
        TextView textView = new TextView(this.f124a);
        textView.setText(str);
        textView.setTextSize(i);
        textView.setTextColor(i2);
        return textView;
    }

    private GradientDrawable round(int i, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(m72dp(i2));
        return gradientDrawable;
    }

    /* JADX INFO: renamed from: dp */
    private int m72dp(float f) {
        return Math.round(this.f124a.getResources().getDisplayMetrics().density * f);
    }
}
