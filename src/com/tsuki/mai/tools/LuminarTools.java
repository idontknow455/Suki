package com.tsuki.mai.tools;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class LuminarTools {
    private static final int C_BG = -15855596;
    private static final int C_BLUE = -8740105;
    private static final int C_FIELD = -15328477;
    private static final int C_FIELD_STROKE = -14077634;
    private static final int C_GREEN = -11019869;
    private static final int C_MUTED = -8419176;
    private static final int C_RED = -38037;
    private static final int C_ROW_LINE = -14802132;
    private static final int C_TEXT = -1249292;
    private static final String K_ENGINE = "engine";
    private static final String K_FF_ACTION = "ff_action";
    private static final String K_FF_DETECT = "ff_detect";
    private static final String K_FF_GUARD = "ff_guard";
    private static final String K_FF_RANGE = "ff_range";
    private static final String K_FF_RESCUE = "ff_rescue";
    private static final String K_FF_SENS = "ff_sens";
    private static final String K_FF_THRESH = "ff_thresh";
    private static final String K_MANUAL = "manual_frame";
    private static final String K_MBLUR = "motion_blur";
    private static final String K_SPEED = "speed";
    private static final String K_TIME_MODE = "time_mode";
    private static final String PREFS = "luminar_speed_v5";
    private static Dialog current;
    private static LuminarEngine ifnet;
    private static final String[] ENGINE_OPTS = {"Laminar Tensor AI v11.26 FP16", "Laminar Tensor AI v11.26"};
    private static final String[] TIME_MODE_OPTS = {"Auto TimeRemap / Cut", "Stretch (Speed %)", "Manual Source Frame"};
    private static final String[] DETECT_OPTS = {"Off (Raw Source Frame)", "Global Freeze-Frame", "Snap Clean (No Morph)"};
    private static final String[] ACTION_OPTS = {"Snap Clean (No Morph)", "Hold", "Interpolate", "Skip"};

    private interface NumApply {
        void onValue(float f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showPanel(Activity activity) {
        LuminarPanel.show(activity);
    }

    private LuminarTools() {
    }

    public static void ensureInstalled(Context context) {
        if (context == null) {
            return;
        }
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            File filesDir = context.getFilesDir();
            deleteRecursive(new File(new File(filesDir, "plugins"), "custom.luminar"));
            deleteRecursive(new File(new File(filesDir, "tools"), "luminar"));
        } catch (Throwable th) {
        }
    }

    private static void deleteRecursive(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                deleteRecursive(file2);
            }
        }
        file.delete();
    }

    private static Object bridge() throws Exception {
        Field declaredField = Class.forName("KfScriptEditorBridge").getDeclaredField("INSTANCE");
        declaredField.setAccessible(true);
        return declaredField.get(null);
    }

    private static Activity resolveActivity() {
        try {
            Object objBridge = bridge();
            Object objInvoke = objBridge.getClass().getMethod("getActivity", new Class[0]).invoke(objBridge, new Object[0]);
            if (objInvoke instanceof Activity) {
                return (Activity) objInvoke;
            }
        } catch (Throwable th) {
        }
        try {
            Method declaredMethod = Class.forName("KfScriptEditorBridge").getDeclaredMethod("resolveActivity", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke2 = declaredMethod.invoke(null, new Object[0]);
            if (objInvoke2 instanceof Activity) {
                return (Activity) objInvoke2;
            }
        } catch (Throwable th2) {
        }
        return null;
    }

    private static String selectedLayer(Object obj) throws Exception {
        List list = (List) obj.getClass().getMethod("getSelectedLayerIds", new Class[0]).invoke(obj, new Object[0]);
        if (list == null || list.isEmpty() || list.get(0) == null) {
            return null;
        }
        return (String) list.get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String applySpeed(Activity activity, float f) {
        try {
            Object objBridge = bridge();
            String strSelectedLayer = selectedLayer(objBridge);
            if (strSelectedLayer == null) {
                return "Select a layer in the timeline first";
            }
            ArrayList<String> arrayListExpandGroup = expandGroup(objBridge, strSelectedLayer);
            Method method = objBridge.getClass().getMethod("setSpeed", String.class, Double.TYPE);
            int i = 0;
            for (int i2 = 0; i2 < arrayListExpandGroup.size(); i2++) {
                try {
                    Object objInvoke = method.invoke(objBridge, arrayListExpandGroup.get(i2), Double.valueOf(((double) f) / 100.0d));
                    if ((objInvoke instanceof Boolean) && ((Boolean) objInvoke).booleanValue()) {
                        i++;
                    }
                } catch (Throwable th) {
                }
            }
            if (i > 0) {
                return String.format(Locale.US, "Speed %.1f%% applied to %d layer%s (time:remap)", Float.valueOf(f), Integer.valueOf(i), i == 1 ? "" : "s");
            }
            return "Could not set speed on selected layer";
        } catch (Throwable th2) {
            th = th2;
            if (th.getCause() != null) {
                th = th.getCause();
            }
            return "Speed failed: " + th.getClass().getSimpleName();
        }
    }

    private static ArrayList<String> expandGroup(Object obj, String str) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (str == null) {
            return arrayList;
        }
        HashMap map = new HashMap();
        try {
            Object objInvoke = obj.getClass().getMethod("listLayers", new Class[0]).invoke(obj, new Object[0]);
            if (objInvoke instanceof List) {
                for (Object obj2 : (List) objInvoke) {
                    if (obj2 instanceof Map) {
                        Map map2 = (Map) obj2;
                        Object obj3 = map2.get("id");
                        Object obj4 = map2.get("parentId");
                        if ((obj3 instanceof String) && (obj4 instanceof String) && !((String) obj4).isEmpty()) {
                            String str2 = (String) obj4;
                            ArrayList arrayList2 = (ArrayList) map.get(str2);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                map.put(str2, arrayList2);
                            }
                            if (!arrayList2.contains(obj3)) {
                                arrayList2.add((String) obj3);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(str);
        HashSet hashSet = new HashSet();
        while (!arrayDeque.isEmpty()) {
            String str3 = (String) arrayDeque.poll();
            if (str3 != null && hashSet.add(str3)) {
                arrayList.add(str3);
                ArrayList arrayList3 = (ArrayList) map.get(str3);
                if (arrayList3 != null) {
                    for (int i = 0; i < arrayList3.size(); i++) {
                        arrayDeque.add((String) arrayList3.get(i));
                    }
                }
            }
        }
        return arrayList;
    }

    private static String[] findMediaChild(Object obj, String str) {
        try {
            ArrayList<String> arrayListExpandGroup = expandGroup(obj, str);
            Method method = obj.getClass().getMethod("getLayerMediaPath", String.class);
            for (int i = 0; i < arrayListExpandGroup.size(); i++) {
                String str2 = arrayListExpandGroup.get(i);
                if (!str2.equals(str)) {
                    Object objInvoke = method.invoke(obj, str2);
                    if ((objInvoke instanceof String) && !((String) objInvoke).isEmpty()) {
                        return new String[]{str2, (String) objInvoke};
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String applyMotionBlur(Activity activity, float f) {
        try {
            Object objBridge = bridge();
            String strSelectedLayer = selectedLayer(objBridge);
            if (strSelectedLayer == null) {
                return "Select a layer in the timeline first";
            }
            if (((Boolean) objBridge.getClass().getMethod("setLayerMotionBlur", String.class, Boolean.TYPE).invoke(objBridge, strSelectedLayer, Boolean.valueOf(f > 1.0E-4f))).booleanValue()) {
                return f > 1.0E-4f ? "Motion blur enabled on selected layer" : "Motion blur disabled on selected layer";
            }
            return "Could not change motion blur on selected layer";
        } catch (Throwable th) {
            th = th;
            if (th.getCause() != null) {
                th = th.getCause();
            }
            return "Motion blur failed: " + th.getClass().getSimpleName();
        }
    }

    public static void open() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tsuki.mai.tools.LuminarTools.1
                @Override // java.lang.Runnable
                public void run() {
                    LuminarTools.open();
                }
            });
            return;
        }
        Activity activityResolveActivity = resolveActivity();
        if (activityResolveActivity == null) {
            return;
        }
        try {
            ensureInstalled(activityResolveActivity);
            showToolsList(activityResolveActivity);
        } catch (Throwable th) {
            toast(activityResolveActivity, "Tools error: " + th.getClass().getSimpleName());
        }
    }

    public static void showToolsList(final Activity activity) {
        LinearLayout linearLayoutColumn = column(activity);
        linearLayoutColumn.setBackgroundColor(C_BG);
        LinearLayout linearLayoutRow = row(activity);
        linearLayoutRow.setPadding(m73dp(activity, 14.0f), m73dp(activity, 12.0f), m73dp(activity, 8.0f), m73dp(activity, 10.0f));
        LinearLayout linearLayoutColumn2 = column(activity);
        linearLayoutColumn2.addView(text(activity, "Tools", 19.0f, C_TEXT, true));
        linearLayoutColumn2.addView(text(activity, "Editor tools", 11.0f, C_MUTED, false));
        linearLayoutRow.addView(linearLayoutColumn2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewText = text(activity, "隨ｨ", 13.0f, C_MUTED, true);
        textViewText.setGravity(17);
        textViewText.setPadding(m73dp(activity, 10.0f), m73dp(activity, 8.0f), m73dp(activity, 10.0f), m73dp(activity, 8.0f));
        textViewText.setOnClickListener(new View.OnClickListener() { // from class: com.tsuki.mai.tools.LuminarTools.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (LuminarTools.current != null) {
                    LuminarTools.current.dismiss();
                }
            }
        });
        linearLayoutRow.addView(textViewText);
        linearLayoutColumn.addView(linearLayoutRow);
        linearLayoutColumn.addView(hairline(activity));
        ScrollView scrollView = new ScrollView(activity);
        scrollView.setFillViewport(true);
        LinearLayout linearLayoutColumn3 = column(activity);
        linearLayoutColumn3.setPadding(m73dp(activity, 12.0f), m73dp(activity, 10.0f), m73dp(activity, 12.0f), m73dp(activity, 24.0f));
        linearLayoutColumn3.addView(toolRow(activity, 1, "Luminar", "Speed ｾゑｽｷ duplicate cut ｾゑｽｷ motion blur", new View.OnClickListener() { // from class: com.tsuki.mai.tools.LuminarTools.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LuminarTools.showPanel(activity);
            }
        }));
        scrollView.addView(linearLayoutColumn3, new FrameLayout.LayoutParams(-1, -2));
        linearLayoutColumn.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        showFullScreen(activity, linearLayoutColumn);
    }

    private static View toolRow(Activity activity, int i, String str, String str2, View.OnClickListener onClickListener) {
        LinearLayout linearLayoutRow = row(activity);
        linearLayoutRow.setPadding(m73dp(activity, 10.0f), m73dp(activity, 9.0f), m73dp(activity, 8.0f), m73dp(activity, 9.0f));
        linearLayoutRow.setClickable(true);
        linearLayoutRow.setOnClickListener(onClickListener);
        View viewTile = ToolIcons.tile(activity, i, 38);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ToolIcons.m74dp(activity, 38.0f), ToolIcons.m74dp(activity, 38.0f));
        layoutParams.rightMargin = m73dp(activity, 12.0f);
        linearLayoutRow.addView(viewTile, layoutParams);
        LinearLayout linearLayoutColumn = column(activity);
        linearLayoutColumn.addView(text(activity, str, 14.5f, C_TEXT, true));
        linearLayoutColumn.addView(text(activity, str2, 11.0f, C_MUTED, false));
        linearLayoutRow.addView(linearLayoutColumn, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewText = text(activity, "遯ｶｽｺ", 18.0f, C_MUTED, true);
        textViewText.setPadding(m73dp(activity, 6.0f), 0, m73dp(activity, 4.0f), 0);
        linearLayoutRow.addView(textViewText);
        LinearLayout linearLayoutColumn2 = column(activity);
        linearLayoutColumn2.addView(linearLayoutRow);
        linearLayoutColumn2.addView(hairline(activity));
        return linearLayoutColumn2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dp */
    public static int m73dp(Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    private static GradientDrawable roundRect(int i, int i2, float f, Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(m73dp(context, f));
        if (i2 != 0) {
            gradientDrawable.setStroke(Math.max(1, m73dp(context, 1.0f)), i2);
        }
        return gradientDrawable;
    }

    private static TextView text(Context context, String str, float f, int i, boolean z) {
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(2, f);
        textView.setTextColor(i);
        if (z) {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
        }
        return textView;
    }

    private static LinearLayout column(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        return linearLayout;
    }

    private static LinearLayout row(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        return linearLayout;
    }

    private static View hairline(Context context) {
        View view = new View(context);
        view.setBackgroundColor(C_ROW_LINE);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, Math.max(1, m73dp(context, 1.0f))));
        return view;
    }

    private static void toast(Context context, String str) {
        try {
            Toast.makeText(context, str, 0).show();
        } catch (Throwable th) {
        }
    }

    private static void showFullScreen(Activity activity, View view) {
        if (current != null) {
            try {
                current.dismiss();
            } catch (Throwable th) {
            }
        }
        Dialog dialog = new Dialog(activity);
        dialog.requestWindowFeature(1);
        dialog.setContentView(view);
        dialog.setCanceledOnTouchOutside(false);
        dialog.show();
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(C_BG));
            window.setLayout(-1, -1);
            window.setGravity(17);
        }
        current = dialog;
    }

    private static TextView dropdown(final Activity activity, final SharedPreferences sharedPreferences, final String str, final String[] strArr, int i, final Runnable runnable) {
        int i2 = sharedPreferences.getInt(str, i);
        if (i2 >= 0 && i2 < strArr.length) {
            i = i2;
        }
        final int[] iArr = {i};
        final TextView textViewText = text(activity, strArr[i] + "  隨ｽｾ", 11.5f, C_TEXT, false);
        textViewText.setGravity(17);
        textViewText.setPadding(m73dp(activity, 9.0f), m73dp(activity, 4.0f), m73dp(activity, 9.0f), m73dp(activity, 4.0f));
        textViewText.setBackground(roundRect(C_FIELD, C_FIELD_STROKE, 5.0f, activity));
        textViewText.setClickable(true);
        textViewText.setOnClickListener(new View.OnClickListener() { // from class: com.tsuki.mai.tools.LuminarTools.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                new AlertDialog.Builder(activity).setTitle(LuminarTools.keyToTitle(str)).setSingleChoiceItems(strArr, iArr[0], new DialogInterface.OnClickListener() { // from class: com.tsuki.mai.tools.LuminarTools.5.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i3) {
                        iArr[0] = i3;
                        sharedPreferences.edit().putInt(str, i3).apply();
                        textViewText.setText(strArr[i3] + "  隨ｽｾ");
                        dialogInterface.dismiss();
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                }).show();
            }
        });
        return textViewText;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String keyToTitle(String str) {
        if (K_ENGINE.equals(str)) {
            return "GPU Interpolation Engine";
        }
        if (K_TIME_MODE.equals(str)) {
            return "Time Control Mode";
        }
        if (K_FF_DETECT.equals(str)) {
            return "Freeze-Frame Detection";
        }
        return K_FF_ACTION.equals(str) ? "On Scene Cut Action" : str;
    }

    private static TextView checkbox(Activity activity, final SharedPreferences sharedPreferences, final String str, boolean z, final Runnable runnable) {
        final boolean[] zArr = {sharedPreferences.getBoolean(str, z)};
        final TextView textViewText = text(activity, zArr[0] ? "隨" : "隨", 15.0f, zArr[0] ? C_BLUE : C_MUTED, false);
        textViewText.setGravity(17);
        textViewText.setPadding(m73dp(activity, 4.0f), m73dp(activity, 1.0f), m73dp(activity, 4.0f), m73dp(activity, 1.0f));
        textViewText.setClickable(true);
        textViewText.setOnClickListener(new View.OnClickListener() { // from class: com.tsuki.mai.tools.LuminarTools.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                zArr[0] = !zArr[0];
                sharedPreferences.edit().putBoolean(str, zArr[0]).apply();
                textViewText.setText(zArr[0] ? "隨" : "隨");
                textViewText.setTextColor(zArr[0] ? LuminarTools.C_BLUE : LuminarTools.C_MUTED);
                if (runnable != null) {
                    runnable.run();
                }
            }
        });
        return textViewText;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String fmt(float f, int i) {
        return i <= 0 ? String.valueOf(Math.round(f)) : String.format(Locale.US, "%." + i + "f", Float.valueOf(f));
    }

    private static TextView numeric(final Activity activity, final SharedPreferences sharedPreferences, final String str, float f, final int i, final float f2, final float f3, TextView textView, final NumApply numApply) {
        final float[] fArr = {f};
        final TextView textViewText = text(activity, fmt(f, i), 12.0f, C_BLUE, true);
        textViewText.setGravity(17);
        textViewText.setPadding(m73dp(activity, 6.0f), m73dp(activity, 3.0f), m73dp(activity, 6.0f), m73dp(activity, 3.0f));
        textViewText.setClickable(true);
        textViewText.setOnClickListener(new View.OnClickListener() { // from class: com.tsuki.mai.tools.LuminarTools.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                final EditText editText = new EditText(activity);
                editText.setInputType(12290);
                editText.setText(LuminarTools.fmt(fArr[0], i));
                editText.setSelectAllOnFocus(true);
                editText.setTextColor(LuminarTools.C_TEXT);
                editText.setHintTextColor(LuminarTools.C_MUTED);
                new AlertDialog.Builder(activity).setTitle(LuminarTools.keyToTitle(str)).setView(editText).setPositiveButton("OK", new DialogInterface.OnClickListener() { // from class: com.tsuki.mai.tools.LuminarTools.7.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i2) {
                        try {
                            float f4 = Float.parseFloat(editText.getText().toString().trim().replace(',', '.'));
                            if (f4 < f2) {
                                f4 = f2;
                            }
                            if (f4 > f3) {
                                f4 = f3;
                            }
                            fArr[0] = f4;
                            boolean zEquals = LuminarTools.K_FF_RANGE.equals(str);
                            ViewOnClickListenerC03297 viewOnClickListenerC03297 = ViewOnClickListenerC03297.this;
                            if (zEquals) {
                                sharedPreferences.edit().putInt(str, Math.round(f4)).apply();
                            } else {
                                sharedPreferences.edit().putFloat(str, f4).apply();
                            }
                            textViewText.setText(LuminarTools.fmt(f4, i));
                            if (numApply != null) {
                                numApply.onValue(f4);
                            }
                        } catch (Throwable th) {
                        }
                    }
                }).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
            }
        });
        return textViewText;
    }

    /* JADX INFO: renamed from: com.tsuki.mai.tools.LuminarTools$8 */
    class ViewOnClickListenerC03308 implements View.OnClickListener {
        final /* synthetic */ Activity val$a;
        final /* synthetic */ SharedPreferences val$prefs;

        ViewOnClickListenerC03308(SharedPreferences sharedPreferences, Activity activity) {
            this.val$prefs = sharedPreferences;
            this.val$a = activity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.val$prefs.edit().clear().apply();
            LuminarTools.showPanel(this.val$a);
        }
    }

    /* JADX INFO: renamed from: com.tsuki.mai.tools.LuminarTools$9 */
    class ViewOnClickListenerC03319 implements View.OnClickListener {
        ViewOnClickListenerC03319() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LuminarTools.current != null) {
                LuminarTools.current.dismiss();
            }
        }
    }

    /* JADX INFO: renamed from: com.tsuki.mai.tools.LuminarTools$10 */
    class C031810 implements NumApply {
        final /* synthetic */ Activity val$a;
        final /* synthetic */ TextView val$status;

        C031810(TextView textView, Activity activity) {
            this.val$status = textView;
            this.val$a = activity;
        }

        @Override // com.tsuki.mai.tools.LuminarTools.NumApply
        public void onValue(float f) {
            this.val$status.setText(LuminarTools.applySpeed(this.val$a, f));
            this.val$status.setTextColor(LuminarTools.C_BLUE);
            this.val$status.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: com.tsuki.mai.tools.LuminarTools$11 */
    class C031911 implements NumApply {
        final /* synthetic */ Activity val$a;
        final /* synthetic */ TextView val$status;

        C031911(TextView textView, Activity activity) {
            this.val$status = textView;
            this.val$a = activity;
        }

        @Override // com.tsuki.mai.tools.LuminarTools.NumApply
        public void onValue(float f) {
            this.val$status.setText(LuminarTools.applyMotionBlur(this.val$a, f));
            this.val$status.setTextColor(LuminarTools.C_BLUE);
            this.val$status.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: com.tsuki.mai.tools.LuminarTools$12 */
    class ViewOnClickListenerC032012 implements View.OnClickListener {
        final /* synthetic */ Activity val$a;
        final /* synthetic */ SharedPreferences val$prefs;
        final /* synthetic */ TextView val$status;

        ViewOnClickListenerC032012(TextView textView, Activity activity, SharedPreferences sharedPreferences) {
            this.val$status = textView;
            this.val$a = activity;
            this.val$prefs = sharedPreferences;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.val$status.setText("Scanning selected layer遯ｶｽｦ");
            this.val$status.setTextColor(LuminarTools.C_MUTED);
            this.val$status.setVisibility(0);
            LuminarTools.runCadence(this.val$a, this.val$prefs, this.val$status);
        }
    }

    /* JADX INFO: renamed from: com.tsuki.mai.tools.LuminarTools$13 */
    class ViewOnClickListenerC032113 implements View.OnClickListener {
        final /* synthetic */ Activity val$a;
        final /* synthetic */ TextView val$status;

        ViewOnClickListenerC032113(TextView textView, Activity activity) {
            this.val$status = textView;
            this.val$a = activity;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.val$status.setText("Running IFNet (Tensor AI v11.26 FP16)遯ｶｽｦ");
            this.val$status.setTextColor(LuminarTools.C_MUTED);
            this.val$status.setVisibility(0);
            LuminarTools.runIfnetPreview(this.val$a, this.val$status);
        }
    }

    /* JADX INFO: renamed from: com.tsuki.mai.tools.LuminarTools$14 */
    class ViewOnClickListenerC032214 implements View.OnClickListener {
        final /* synthetic */ TextView val$arrow;
        final /* synthetic */ LinearLayout val$groupBody;

        ViewOnClickListenerC032214(LinearLayout linearLayout, TextView textView) {
            this.val$groupBody = linearLayout;
            this.val$arrow = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z = this.val$groupBody.getVisibility() == 0;
            this.val$groupBody.setVisibility(z ? 8 : 0);
            this.val$arrow.setText(z ? "隨ｽｸ" : "隨ｽｾ");
        }
    }

    private static void addRow(Activity activity, LinearLayout linearLayout, String str, View view) {
        LinearLayout linearLayoutRow = row(activity);
        linearLayoutRow.setPadding(m73dp(activity, 12.0f), m73dp(activity, 7.0f), m73dp(activity, 12.0f), m73dp(activity, 7.0f));
        linearLayoutRow.addView(text(activity, str, 12.5f, C_TEXT, false), new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayoutRow.addView(view);
        linearLayout.addView(linearLayoutRow);
        linearLayout.addView(hairline(activity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float mad(int[] iArr, int[] iArr2) {
        int length = iArr.length;
        long jAbs = 0;
        for (int i = 0; i < length; i++) {
            jAbs += (long) Math.abs(iArr[i] - iArr2[i]);
        }
        return (float) (jAbs / ((double) length));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float blockMad(int[] iArr, int[] iArr2, int i, int i2) {
        int iMax = Math.max(1, i2 / 8);
        int iMax2 = Math.max(1, i / 8);
        float f = 0.0f;
        for (int i3 = 0; i3 <= i2 - iMax; i3 += iMax) {
            for (int i4 = 0; i4 <= i - iMax2; i4 += iMax2) {
                long jAbs = 0;
                int i5 = 0;
                for (int i6 = i3; i6 < i3 + iMax; i6++) {
                    int i7 = i6 * i * 3;
                    for (int i8 = i4; i8 < i4 + iMax2; i8++) {
                        int i9 = (i8 * 3) + i7;
                        int iAbs = Math.abs(iArr[i9] - iArr2[i9]);
                        int i10 = i9 + 1;
                        int i11 = i9 + 2;
                        jAbs += (long) (iAbs + Math.abs(iArr[i10] - iArr2[i10]) + Math.abs(iArr[i11] - iArr2[i11]));
                        i5 += 3;
                    }
                }
                float f2 = (float) (jAbs / ((double) i5));
                if (f2 > f) {
                    f = f2;
                }
            }
        }
        return f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int[] toRgb(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = width * height;
        int[] iArr = new int[i];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int[] iArr2 = new int[i * 3];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            int i4 = i2 * 3;
            iArr2[i4] = (i3 >> 16) & 255;
            iArr2[i4 + 1] = (i3 >> 8) & 255;
            iArr2[i4 + 2] = i3 & 255;
        }
        return iArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void runCadence(Activity activity, SharedPreferences sharedPreferences, TextView textView) {
        int i = sharedPreferences.getInt(K_FF_DETECT, 0);
        float f = sharedPreferences.getFloat(K_FF_SENS, 1.0f);
        boolean z = sharedPreferences.getBoolean(K_FF_RESCUE, false);
        boolean z2 = sharedPreferences.getBoolean(K_FF_GUARD, false);
        float f2 = sharedPreferences.getFloat(K_FF_THRESH, 38.0f);
        if (i == 0 && !z2) {
            textView.setText("Freeze-Frame Detection is Off (enable it or Auto Scene-Cut Guard)");
            textView.setTextColor(C_MUTED);
            return;
        }
        try {
            Object objBridge = bridge();
            String strSelectedLayer = selectedLayer(objBridge);
            if (strSelectedLayer == null) {
                textView.setText("Select a layer in the timeline first");
                textView.setTextColor(C_RED);
            } else {
                LuminarCutFix.start(objBridge, strSelectedLayer, i, f, z, z2, f2, textView);
            }
        } catch (Throwable th) {
            textView.setText("Could not read layer media");
        }
    }

    /* JADX INFO: renamed from: com.tsuki.mai.tools.LuminarTools$15 */
    class RunnableC032315 implements Runnable {
        final /* synthetic */ int val$detectMode;
        final /* synthetic */ boolean val$guard;
        final /* synthetic */ String val$layerId;
        final /* synthetic */ String val$path;
        final /* synthetic */ boolean val$rescue;
        final /* synthetic */ float val$sens;
        final /* synthetic */ TextView val$status;
        final /* synthetic */ float val$thresh;

        RunnableC032315(String str, float f, float f2, int i, boolean z, boolean z2, String str2, TextView textView) {
            this.val$path = str;
            this.val$sens = f;
            this.val$thresh = f2;
            this.val$detectMode = i;
            this.val$rescue = z;
            this.val$guard = z2;
            this.val$layerId = str2;
            this.val$status = textView;
        }

        /* JADX WARN: Code duplicated, block: B:164:0x0236 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v45, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v49, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v53, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Throwable] */
        @Override // java.lang.Runnable
        public void run() {
            final int i;
            final long j;
            final long[] jArr;
            final int i2;
            final int i3;
            final String str;
            long j2;
            ArrayList arrayList;
            int i4;
            int width;
            int height;
            boolean z;
            String string;
            int i5;
            Object[] objArr;
            ArrayList arrayList2;
            int i6;
            int i7;
            int i8;
            Bitmap frameAtTime;
            int i9 = 0;
            long[] jArr2 = new long[0];
            long j3 = 1000;
            int i10 = 24;
            MediaMetadataRetriever mediaMetadataRetriever = null;
            try {
                mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(this.val$path);
                    try {
                        try {
                            try {
                                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
                                j2 = strExtractMetadata != null ? Long.parseLong(strExtractMetadata) : 0L;
                                while (true) {
                                    z = true;
                                    if (i4 >= 24) {
                                        break;
                                    }
                                    long j4 = j3;
                                    try {
                                        long jMax = ((j3 * j3) * ((long) i4)) / ((long) Math.max(1, 23));
                                        try {
                                            if (Build.VERSION.SDK_INT >= 27) {
                                                i8 = height;
                                                i7 = width;
                                                arrayList2 = arrayList;
                                                i6 = i4;
                                                try {
                                                    frameAtTime = mediaMetadataRetriever.getScaledFrameAtTime(jMax, 2, 64, 64);
                                                } catch (Throwable th) {
                                                    frameAtTime = null;
                                                }
                                            } else {
                                                arrayList2 = arrayList;
                                                i7 = width;
                                                i8 = height;
                                                i6 = i4;
                                                frameAtTime = mediaMetadataRetriever.getFrameAtTime(jMax, 2);
                                            }
                                        } catch (Throwable th2) {
                                            arrayList2 = arrayList;
                                            i6 = i4;
                                            i7 = width;
                                            i8 = height;
                                        }
                                        if (frameAtTime == null) {
                                            height = i8;
                                            width = i7;
                                        } else {
                                            if (i7 != 0) {
                                                height = i8;
                                                width = i7;
                                            } else {
                                                width = frameAtTime.getWidth();
                                                height = frameAtTime.getHeight();
                                            }
                                            arrayList2.add(LuminarTools.toRgb(frameAtTime));
                                            frameAtTime.recycle();
                                        }
                                        i4 = i6 + 1;
                                        arrayList = arrayList2;
                                        j3 = j4;
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                    mediaMetadataRetriever = mediaMetadataRetriever;
                                    j3 = j3;
                                    try {
                                        String str2 = "Cadence scan failed: " + th.getClass().getSimpleName();
                                        if (mediaMetadataRetriever != null) {
                                            try {
                                                mediaMetadataRetriever.release();
                                            } catch (Throwable th4) {
                                            }
                                        }
                                        i2 = i9;
                                        str = str2;
                                        i = i10;
                                        j = j3;
                                        jArr = jArr2;
                                        i3 = LuminarTools.C_RED;
                                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tsuki.mai.tools.LuminarTools.15.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                try {
                                                    String str3 = str;
                                                    int i11 = i3;
                                                    if (i2 > 0 && RunnableC032315.this.val$detectMode != 0) {
                                                        int iRemoveFreezeFrames = LuminarTools.removeFreezeFrames(RunnableC032315.this.val$layerId, jArr, j, i);
                                                        if (iRemoveFreezeFrames > 0) {
                                                            str3 = str3 + " 遯ｶ removed " + iRemoveFreezeFrames + " duplicate frame" + (iRemoveFreezeFrames == 1 ? "" : "s");
                                                            i11 = LuminarTools.C_GREEN;
                                                        } else {
                                                            str3 = str3 + " 遯ｶ removal failed (no free timeline range)";
                                                        }
                                                    }
                                                    RunnableC032315.this.val$status.setText(str3);
                                                    RunnableC032315.this.val$status.setTextColor(i11);
                                                    RunnableC032315.this.val$status.setVisibility(0);
                                                } catch (Throwable th5) {
                                                }
                                            }
                                        });
                                    } catch (Throwable th5) {
                                        if (mediaMetadataRetriever != null) {
                                            try {
                                                mediaMetadataRetriever.release();
                                                throw th5;
                                            } catch (Throwable th6) {
                                                throw th5;
                                            }
                                        }
                                        throw th5;
                                    }
                                }
                            } catch (Throwable th7) {
                                j2 = 0;
                            }
                            mediaMetadataRetriever.release();
                        } catch (Throwable th8) {
                        }
                        arrayList = new ArrayList();
                        i4 = 0;
                        width = 0;
                        height = 0;
                        long j5 = j3;
                        ArrayList arrayList3 = arrayList;
                        int i11 = width;
                        int i12 = height;
                        if (arrayList3.size() < 2) {
                            string = "Could not decode frames from layer media";
                            i5 = LuminarTools.C_RED;
                        } else {
                            int size = arrayList3.size();
                            boolean[] zArr = new boolean[size];
                            boolean[] zArr2 = new boolean[size];
                            float f = ((1.0f - this.val$sens) * 2.4f) + 0.1f;
                            float f2 = 100.0f - this.val$thresh;
                            long[] jArr3 = new long[size];
                            int i13 = 0;
                            int i14 = 1;
                            while (i14 < size) {
                                try {
                                    boolean z2 = z;
                                    boolean[] zArr3 = zArr;
                                    int i15 = i14 - 1;
                                    long[] jArr4 = jArr2;
                                    try {
                                        float fMad = LuminarTools.mad((int[]) arrayList3.get(i14), (int[]) arrayList3.get(i15));
                                        if (this.val$detectMode != 0 && fMad <= f) {
                                            if (!this.val$rescue || LuminarTools.blockMad((int[]) arrayList3.get(i14), (int[]) arrayList3.get(i15), i11, i12) <= 2.5f * f) {
                                                objArr = z2 ? 1 : 0;
                                            } else {
                                                objArr = null;
                                            }
                                            if (objArr != null) {
                                                zArr3[i14] = z2;
                                                jArr3[i9] = (((j3 * j5) * ((long) i14)) / ((long) Math.max(z2 ? 1 : 0, size - 1))) / j5;
                                                i9++;
                                            }
                                        }
                                        if (!this.val$guard || fMad <= f2) {
                                            i13 = i13;
                                        } else {
                                            zArr2[i14] = true;
                                            i13++;
                                        }
                                        i14++;
                                        i12 = i12;
                                        zArr = zArr3;
                                        jArr2 = jArr4;
                                        z = true;
                                    } catch (Throwable th9) {
                                        th = th9;
                                        jArr2 = jArr4;
                                        i9 = 0;
                                        i10 = 24;
                                        String str3 = "Cadence scan failed: " + th.getClass().getSimpleName();
                                        if (mediaMetadataRetriever != null) {
                                            mediaMetadataRetriever.release();
                                        }
                                        i2 = i9;
                                        str = str3;
                                        i = i10;
                                        j = j3;
                                        jArr = jArr2;
                                        i3 = LuminarTools.C_RED;
                                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tsuki.mai.tools.LuminarTools.15.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                try {
                                                    String str4 = str;
                                                    int i16 = i3;
                                                    if (i2 > 0 && RunnableC032315.this.val$detectMode != 0) {
                                                        int iRemoveFreezeFrames = LuminarTools.removeFreezeFrames(RunnableC032315.this.val$layerId, jArr, j, i);
                                                        if (iRemoveFreezeFrames > 0) {
                                                            str4 = str4 + " 遯ｶ removed " + iRemoveFreezeFrames + " duplicate frame" + (iRemoveFreezeFrames == 1 ? "" : "s");
                                                            i16 = LuminarTools.C_GREEN;
                                                        } else {
                                                            str4 = str4 + " 遯ｶ removal failed (no free timeline range)";
                                                        }
                                                    }
                                                    RunnableC032315.this.val$status.setText(str4);
                                                    RunnableC032315.this.val$status.setTextColor(i16);
                                                    RunnableC032315.this.val$status.setVisibility(0);
                                                } catch (Throwable th10) {
                                                }
                                            }
                                        });
                                    }
                                } catch (Throwable th10) {
                                    th = th10;
                                }
                            }
                            long[] jArr5 = jArr2;
                            int i16 = i13;
                            try {
                                jArr2 = new long[i9];
                                try {
                                    System.arraycopy(jArr3, 0, jArr2, 0, i9);
                                    try {
                                        String str4 = "";
                                        StringBuilder sbAppend = new StringBuilder().append("Cadence: ").append(i9).append(" freeze frame").append(i9 == 1 ? "" : "s").append(" ｾゑｽｷ ").append(i16).append(" scene cut");
                                        if (i16 != 1) {
                                            str4 = "s";
                                        }
                                        string = sbAppend.append(str4).append(" (over ").append(size).append(" sampled frames)").toString();
                                        i5 = (i9 > 0 || i16 > 0) ? LuminarTools.C_BLUE : LuminarTools.C_GREEN;
                                        i10 = size;
                                    } catch (Throwable th11) {
                                        th = th11;
                                        i10 = size;
                                        mediaMetadataRetriever = mediaMetadataRetriever;
                                        j3 = j3;
                                        String str5 = "Cadence scan failed: " + th.getClass().getSimpleName();
                                        if (mediaMetadataRetriever != null) {
                                            mediaMetadataRetriever.release();
                                        }
                                        i2 = i9;
                                        str = str5;
                                        i = i10;
                                        j = j3;
                                        jArr = jArr2;
                                        i3 = LuminarTools.C_RED;
                                    }
                                } catch (Throwable th12) {
                                    th = th12;
                                    i9 = 0;
                                    mediaMetadataRetriever = mediaMetadataRetriever;
                                    j3 = j3;
                                    i10 = 24;
                                    String str6 = "Cadence scan failed: " + th.getClass().getSimpleName();
                                    if (mediaMetadataRetriever != null) {
                                        mediaMetadataRetriever.release();
                                    }
                                    i2 = i9;
                                    str = str6;
                                    i = i10;
                                    j = j3;
                                    jArr = jArr2;
                                    i3 = LuminarTools.C_RED;
                                }
                            } catch (Throwable th13) {
                                th = th13;
                                i9 = 0;
                                mediaMetadataRetriever = mediaMetadataRetriever;
                                j3 = j3;
                                jArr2 = jArr5;
                                i10 = 24;
                                String str7 = "Cadence scan failed: " + th.getClass().getSimpleName();
                                if (mediaMetadataRetriever != null) {
                                    mediaMetadataRetriever.release();
                                }
                                i2 = i9;
                                str = str7;
                                i = i10;
                                j = j3;
                                jArr = jArr2;
                                i3 = LuminarTools.C_RED;
                            }
                        }
                        String str8 = string;
                        i2 = i9;
                        str = str8;
                        jArr = jArr2;
                        i = i10;
                        j = j3;
                        i3 = i5;
                    } catch (Throwable th14) {
                        th = th14;
                    }
                    j3 = j2 <= 0 ? 1000L : j2;
                } catch (Throwable th15) {
                    th = th15;
                    mediaMetadataRetriever = mediaMetadataRetriever;
                }
            } catch (Throwable th16) {
                th = th16;
            }
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tsuki.mai.tools.LuminarTools.15.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        String str9 = str;
                        int i17 = i3;
                        if (i2 > 0 && RunnableC032315.this.val$detectMode != 0) {
                            int iRemoveFreezeFrames = LuminarTools.removeFreezeFrames(RunnableC032315.this.val$layerId, jArr, j, i);
                            if (iRemoveFreezeFrames > 0) {
                                str9 = str9 + " 遯ｶ removed " + iRemoveFreezeFrames + " duplicate frame" + (iRemoveFreezeFrames == 1 ? "" : "s");
                                i17 = LuminarTools.C_GREEN;
                            } else {
                                str9 = str9 + " 遯ｶ removal failed (no free timeline range)";
                            }
                        }
                        RunnableC032315.this.val$status.setText(str9);
                        RunnableC032315.this.val$status.setTextColor(i17);
                        RunnableC032315.this.val$status.setVisibility(0);
                    } catch (Throwable th17) {
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int removeFreezeFrames(String str, long[] jArr, long j, int i) {
        String str2;
        Object obj;
        char c;
        ArrayList<String> arrayList;
        int i2;
        int i3;
        int i4;
        ArrayList arrayList2;
        long jLongValue;
        int i5 = 0;
        try {
            Object objBridge = bridge();
            ArrayList<String> arrayListExpandGroup = expandGroup(objBridge, str);
            int i6 = 1;
            Method method = objBridge.getClass().getMethod("getLayerInMs", String.class);
            Method method2 = objBridge.getClass().getMethod("getLayerOutMs", String.class);
            Method method3 = objBridge.getClass().getMethod("getLayerMediaPath", String.class);
            char c2 = 2;
            Method method4 = objBridge.getClass().getMethod("setSpeed", String.class, Double.TYPE);
            int i7 = 0;
            int i8 = 0;
            while (i7 < arrayListExpandGroup.size()) {
                try {
                    String str3 = arrayListExpandGroup.get(i7);
                    try {
                        Object objInvoke = method3.invoke(objBridge, str3);
                        str2 = objInvoke instanceof String ? (String) objInvoke : null;
                    } catch (Throwable th) {
                        str2 = null;
                    }
                    if (TextUtils.isEmpty(str2)) {
                        obj = objBridge;
                        method = method;
                        method2 = method2;
                        method3 = method3;
                        c = c2;
                        arrayList = arrayListExpandGroup;
                        i2 = i6;
                        i3 = i5;
                        method4 = method4;
                        i4 = i7;
                    } else {
                        try {
                            long jLongValue2 = ((Number) method.invoke(objBridge, str3)).longValue();
                            long jLongValue3 = ((Number) method2.invoke(objBridge, str3)).longValue();
                            int i9 = i5;
                            obj = objBridge;
                            long j2 = jLongValue3 - jLongValue2;
                            if (j2 < 120) {
                                method = method;
                                method2 = method2;
                                method3 = method3;
                                method4 = method4;
                                c = c2;
                                arrayList = arrayListExpandGroup;
                                i2 = i6;
                                i3 = i9;
                                i4 = i7;
                            } else {
                                arrayList = arrayListExpandGroup;
                                long jMax = Math.max(16L, j2 / ((long) Math.max(i6, i - 1)));
                                ArrayList arrayList3 = new ArrayList();
                                int i10 = i9;
                                while (i10 < jArr.length) {
                                    long j3 = jLongValue2 + ((long) (j2 * (j > 0 ? jArr[i10] / j : 0.0d)));
                                    long jMax2 = Math.max(jLongValue2 + 1, j3 - (jMax / 2));
                                    long jMin = Math.min(jLongValue3 - 1, j3 + (jMax / 2));
                                    if (jMin > jMax2) {
                                        if (arrayList3.isEmpty() || jMax2 > ((long[]) arrayList3.get(arrayList3.size() - i6))[i6]) {
                                            long[] jArr2 = new long[2];
                                            jArr2[i9] = jMax2;
                                            jArr2[i6] = jMin;
                                            arrayList3.add(jArr2);
                                        } else if (jMin > ((long[]) arrayList3.get(arrayList3.size() - i6))[i6]) {
                                            ((long[]) arrayList3.get(arrayList3.size() - i6))[i6] = jMin;
                                        }
                                    }
                                    i10++;
                                    jArr = jArr;
                                    j = j;
                                    i7 = i7;
                                    jMax = jMax;
                                }
                                i4 = i7;
                                if (arrayList3.isEmpty()) {
                                    c = 2;
                                    method = method;
                                    method2 = method2;
                                    method3 = method3;
                                    method4 = method4;
                                    i2 = i6;
                                    i3 = i9;
                                    obj = obj;
                                } else {
                                    long j4 = 0;
                                    for (int i11 = i9; i11 < arrayList3.size(); i11++) {
                                        j4 += ((long[]) arrayList3.get(i11))[i6] - ((long[]) arrayList3.get(i11))[i9];
                                    }
                                    double d = j2;
                                    long j5 = (long) (0.7d * d);
                                    if (j4 <= j5) {
                                        i2 = i6;
                                        i3 = i9;
                                        arrayList2 = arrayList3;
                                    } else {
                                        int i12 = i9;
                                        j4 = 0;
                                        while (true) {
                                            i2 = i6;
                                            if (i12 >= arrayList3.size()) {
                                                break;
                                            }
                                            long j6 = j4 + (((long[]) arrayList3.get(i12))[i2] - ((long[]) arrayList3.get(i12))[i9]);
                                            if (j6 > j5) {
                                                break;
                                            }
                                            i12++;
                                            i6 = i2;
                                            j4 = j6;
                                        }
                                        if (j4 <= 0) {
                                            method = method;
                                            method2 = method2;
                                            method3 = method3;
                                            method4 = method4;
                                            i3 = i9;
                                            obj = obj;
                                            c = 2;
                                        } else {
                                            i3 = i9;
                                            arrayList2 = new ArrayList(arrayList3.subList(i3, i12));
                                        }
                                    }
                                    long j7 = j2 - j4;
                                    if (j7 < 80) {
                                        method = method;
                                        method2 = method2;
                                        method3 = method3;
                                        method4 = method4;
                                        obj = obj;
                                        c = 2;
                                    } else {
                                        try {
                                            try {
                                                Object objInvoke2 = method4.invoke(obj, str3, Double.valueOf(d / j7));
                                                if (!(objInvoke2 instanceof Boolean)) {
                                                    obj = obj;
                                                    method = method;
                                                    method2 = method2;
                                                    method3 = method3;
                                                    method4 = method4;
                                                    c = 2;
                                                } else if (((Boolean) objInvoke2).booleanValue()) {
                                                    try {
                                                        jLongValue2 = ((Number) method.invoke(obj, str3)).longValue();
                                                        jLongValue = ((Number) method2.invoke(obj, str3)).longValue();
                                                    } catch (Throwable th2) {
                                                        jLongValue = jLongValue2 + j7;
                                                    }
                                                    if (jLongValue - jLongValue2 < 40) {
                                                        obj = obj;
                                                        method = method;
                                                        method2 = method2;
                                                        method3 = method3;
                                                        method4 = method4;
                                                        c = 2;
                                                    } else {
                                                        method = method;
                                                        long j8 = jLongValue;
                                                        method4 = method4;
                                                        method2 = method2;
                                                        method3 = method3;
                                                        long j9 = jLongValue2;
                                                        c = 2;
                                                        boolean zWriteRemapCurve = writeRemapCurve(obj, str3, j9, j8, jLongValue3, arrayList2);
                                                        obj = obj;
                                                        if (zWriteRemapCurve) {
                                                            i8++;
                                                        }
                                                    }
                                                } else {
                                                    obj = obj;
                                                    method = method;
                                                    method2 = method2;
                                                    method3 = method3;
                                                    method4 = method4;
                                                    c = 2;
                                                }
                                            } catch (Throwable th3) {
                                                obj = obj;
                                                c = 2;
                                            }
                                        } catch (Throwable th4) {
                                            obj = obj;
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th5) {
                            obj = objBridge;
                            method = method;
                            method2 = method2;
                            method3 = method3;
                            c = c2;
                            arrayList = arrayListExpandGroup;
                            i2 = i6;
                            i3 = i5;
                            method4 = method4;
                            i4 = i7;
                        }
                    }
                    i7 = i4 + 1;
                    method = method;
                    method2 = method2;
                    method3 = method3;
                    method4 = method4;
                    objBridge = obj;
                    i5 = i3;
                    c2 = c;
                    arrayListExpandGroup = arrayList;
                    i6 = i2;
                } catch (Throwable th6) {
                    i5 = i8;
                    return i5;
                }
            }
            return i8;
        } catch (Throwable th7) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Throwable] */
    private static boolean writeRemapCurve(Object obj, String str, long j, long j2, long j3, ArrayList<long[]> arrayList) {
        Object obj2;
        boolean z;
        int i;
        long j4;
        boolean z2 = false;
        try {
            Field declaredField = obj.getClass().getDeclaredField("sKeyframesRef");
            char c = 1;
            declaredField.setAccessible(true);
            Object obj3 = declaredField.get(null);
            if (!(obj3 instanceof WeakReference) || (obj2 = ((WeakReference) obj3).get()) == null) {
                return false;
            }
            Class<?> cls = Class.forName("Support_8c6358");
            Class<?> cls2 = Class.forName("d24Zke");
            Object obj4 = cls2.getField("LINEAR").get(null);
            Constructor<?> declaredConstructor = cls.getDeclaredConstructor(String.class, Long.TYPE, Float.TYPE, cls2, Class.forName("LeN7m3vlA"), Class.forName("LeN7m3vlA"), Integer.TYPE, Class.forName("LLGma1wH"), List.class, Float.class, Float.class, Integer.TYPE);
            declaredConstructor.setAccessible(true);
            ArrayList arrayList2 = new ArrayList();
            int i2 = 4089;
            arrayList2.add(declaredConstructor.newInstance(null, Long.valueOf(j), Float.valueOf(j), obj4, null, null, 0, null, null, null, null, 4089));
            long j5 = 0;
            int i3 = 0;
            while (true) {
                z = z2;
                try {
                    if (i3 >= arrayList.size()) {
                        i = i2;
                        break;
                    }
                    i = i2;
                    long j6 = j5;
                    long j7 = arrayList.get(i3)[z ? 1 : 0];
                    int i4 = i3;
                    long j8 = arrayList.get(i3)[c];
                    long j9 = j7 - j6;
                    if (j9 <= j) {
                        c = c;
                        j5 = j6 + (j8 - j7);
                        i4 = i4;
                    } else {
                        if (j9 >= j2) {
                            break;
                        }
                        long jMin = Math.min(j2, j9 + 1);
                        if (jMin > j9) {
                            j4 = j8;
                            arrayList2.add(declaredConstructor.newInstance(null, Long.valueOf(j9), Float.valueOf(j7), obj4, null, null, Integer.valueOf(z ? 1 : 0), null, null, null, null, Integer.valueOf(i)));
                            arrayList2.add(declaredConstructor.newInstance(null, Long.valueOf(jMin), Float.valueOf(j4), obj4, null, null, Integer.valueOf(z ? 1 : 0), null, null, null, null, Integer.valueOf(i)));
                        } else {
                            j4 = j8;
                        }
                        j5 = j6 + (j4 - j7);
                    }
                    i3 = i4 + 1;
                    i2 = i;
                    z2 = z ? 1 : 0;
                    c = c;
                } catch (Throwable th) {
                    return z;
                }
            }
            if (j2 > j) {
                arrayList2.add(declaredConstructor.newInstance(null, Long.valueOf(j2), Float.valueOf(j3), obj4, null, null, Integer.valueOf(z ? 1 : 0), null, null, null, null, Integer.valueOf(i)));
            }
            Class<?> cls3 = obj2.getClass();
            Class<?>[] clsArr = new Class[3];
            clsArr[z ? 1 : 0] = String.class;
            clsArr[c] = String.class;
            clsArr[2] = List.class;
            Method method = cls3.getMethod("UgSSdblux", clsArr);
            method.setAccessible(c);
            method.invoke(obj2, str, "time:remap", arrayList2);
            return true;
        } catch (Throwable th2) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void runIfnetPreview(final Activity activity, final TextView textView) {
        try {
            Object objBridge = bridge();
            String strSelectedLayer = selectedLayer(objBridge);
            if (strSelectedLayer == null) {
                textView.setText("Select a layer in the timeline first");
                textView.setTextColor(C_RED);
                return;
            }
            Object objInvoke = objBridge.getClass().getMethod("getLayerMediaPath", String.class).invoke(objBridge, strSelectedLayer);
            final String str = objInvoke instanceof String ? (String) objInvoke : null;
            if (TextUtils.isEmpty(str) || !new File(str).exists()) {
                textView.setText("Selected layer has no video media file");
                textView.setTextColor(C_RED);
            } else {
                new Thread(new Runnable() { // from class: com.tsuki.mai.tools.LuminarTools.16
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v0 */
                    /* JADX WARN: Type inference failed for: r1v1 */
                    /* JADX WARN: Type inference failed for: r1v10 */
                    /* JADX WARN: Type inference failed for: r1v11 */
                    /* JADX WARN: Type inference failed for: r1v12 */
                    /* JADX WARN: Type inference failed for: r1v13 */
                    /* JADX WARN: Type inference failed for: r1v3 */
                    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
                    /* JADX WARN: Type inference failed for: r1v5 */
                    /* JADX WARN: Type inference failed for: r1v6 */
                    /* JADX WARN: Type inference failed for: r1v7 */
                    /* JADX WARN: Type inference failed for: r1v9 */
                    /* JADX WARN: Type inference failed for: r2v10 */
                    /* JADX WARN: Type inference failed for: r2v11 */
                    /* JADX WARN: Type inference failed for: r2v12 */
                    /* JADX WARN: Type inference failed for: r2v2 */
                    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
                    /* JADX WARN: Type inference failed for: r2v4 */
                    /* JADX WARN: Type inference failed for: r2v6 */
                    /* JADX WARN: Type inference failed for: r2v7 */
                    /* JADX WARN: Type inference failed for: r2v9 */
                    /* JADX WARN: Type inference failed for: r3v0 */
                    /* JADX WARN: Type inference failed for: r3v1 */
                    /* JADX WARN: Type inference failed for: r3v5 */
                    /* JADX WARN: Type inference failed for: r4v13 */
                    /* JADX WARN: Type inference failed for: r4v14 */
                    /* JADX WARN: Type inference failed for: r4v23 */
                    /* JADX WARN: Type inference failed for: r4v24 */
                    /* JADX WARN: Type inference failed for: r4v4 */
                    /* JADX WARN: Type inference failed for: r4v5, types: [android.graphics.Bitmap] */
                    @Override // java.lang.Runnable
                    public void run() {
                        ?? r3;
                        final ?? r2;
                        final ?? r1;
                        final ?? r4;
                        Bitmap frameAtTime;
                        Bitmap frameAtTime2;
                        ?? r5 = -38037;
                        ?? r6 = -38037;
                        MediaMetadataRetriever mediaMetadataRetriever = null;
                        ?? r7 = 0;
                        try {
                            MediaMetadataRetriever mediaMetadataRetriever2 = new MediaMetadataRetriever();
                            try {
                                mediaMetadataRetriever2.setDataSource(str);
                                long j = 1000;
                                try {
                                    String strExtractMetadata = mediaMetadataRetriever2.extractMetadata(9);
                                    if (strExtractMetadata != null && Long.parseLong(strExtractMetadata) > 0) {
                                        j = Long.parseLong(strExtractMetadata);
                                    }
                                } catch (Throwable th) {
                                }
                                float f = j * 1000.0f;
                                long j2 = (long) (0.25f * f);
                                long j3 = (long) (f * 0.75f);
                                try {
                                    try {
                                        if (Build.VERSION.SDK_INT >= 27) {
                                            frameAtTime = mediaMetadataRetriever2.getScaledFrameAtTime(j2, 2, 96, 96);
                                            frameAtTime2 = mediaMetadataRetriever2.getScaledFrameAtTime(j3, 2, 96, 96);
                                        } else {
                                            frameAtTime = mediaMetadataRetriever2.getFrameAtTime(j2, 2);
                                            frameAtTime2 = mediaMetadataRetriever2.getFrameAtTime(j3, 2);
                                        }
                                    } catch (Throwable th2) {
                                        frameAtTime2 = null;
                                    }
                                } catch (Throwable th3) {
                                    frameAtTime = null;
                                }
                                if (frameAtTime == null || frameAtTime2 == null) {
                                    r4 = 0;
                                    r2 = LuminarTools.C_RED;
                                    r1 = "Could not decode two frames from layer media";
                                } else {
                                    int iMax = Math.max(4, Math.min(96, (frameAtTime.getWidth() / 4) * 4));
                                    int iMax2 = Math.max(4, Math.min(96, (frameAtTime.getHeight() / 4) * 4));
                                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(frameAtTime, iMax, iMax2, true);
                                    Bitmap bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(frameAtTime2, iMax, iMax2, true);
                                    if (LuminarTools.ifnet == null || !LuminarTools.ifnet.isAlive()) {
                                        LuminarEngine unused = LuminarTools.ifnet = LuminarEngine.create(activity);
                                    }
                                    long jNanoTime = System.nanoTime();
                                    Bitmap bitmapInterpolate = LuminarTools.ifnet.interpolate(bitmapCreateScaledBitmap, bitmapCreateScaledBitmap2, 0.5f);
                                    long jNanoTime2 = (System.nanoTime() - jNanoTime) / 1000000;
                                    if (bitmapInterpolate == null) {
                                        r4 = bitmapInterpolate;
                                        r2 = LuminarTools.C_RED;
                                        r1 = "IFNet returned no frame";
                                    } else {
                                        String str2 = "IFNet preview " + iMax + "x" + iMax2 + " ｾゑｽｷ t=0.50 ｾゑｽｷ " + jNanoTime2 + " ms";
                                        r4 = bitmapInterpolate;
                                        r7 = LuminarTools.C_GREEN;
                                        r6 = str2;
                                        r1 = r6;
                                        r2 = r7;
                                    }
                                }
                                try {
                                    mediaMetadataRetriever2.release();
                                } catch (Throwable th4) {
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                r3 = r7;
                                mediaMetadataRetriever = mediaMetadataRetriever2;
                                r5 = r6;
                                try {
                                    String str3 = "IFNet preview failed: " + th.getClass().getSimpleName() + (th.getMessage() != null ? " (" + th.getMessage() + ")" : "");
                                    if (mediaMetadataRetriever != null) {
                                        try {
                                            mediaMetadataRetriever.release();
                                        } catch (Throwable th6) {
                                        }
                                    }
                                    r2 = r5;
                                    r1 = str3;
                                    r4 = r3;
                                } catch (Throwable th7) {
                                    if (mediaMetadataRetriever != null) {
                                        try {
                                            mediaMetadataRetriever.release();
                                            throw th7;
                                        } catch (Throwable th8) {
                                            throw th7;
                                        }
                                    }
                                    throw th7;
                                }
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            r3 = 0;
                        }
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tsuki.mai.tools.LuminarTools.16.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    textView.setText(r1);
                                    textView.setTextColor(r2);
                                    textView.setVisibility(0);
                                    if (r4 != null) {
                                        ImageView imageView = new ImageView(activity);
                                        imageView.setAdjustViewBounds(true);
                                        imageView.setImageBitmap(r4);
                                        int iM73dp = LuminarTools.m73dp(activity, 12.0f);
                                        imageView.setPadding(iM73dp, iM73dp, iM73dp, iM73dp);
                                        new AlertDialog.Builder(activity).setTitle("IFNet preview ｾゑｽｷ t = 0.50").setView(imageView).setPositiveButton("Close", (DialogInterface.OnClickListener) null).show();
                                    }
                                } catch (Throwable th10) {
                                }
                            }
                        });
                    }
                }).start();
            }
        } catch (Throwable th) {
            textView.setText("Could not read layer media");
            textView.setTextColor(C_RED);
        }
    }
}
