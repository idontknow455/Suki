package com.tsuki.mai.tools.frameflow;

import android.app.Activity;
import android.content.*;
import android.net.Uri;
import android.os.*;
import android.view.*;
import android.widget.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicBoolean;

public final class FrameFlowActivity extends Activity {
  private final Pipeline.Config c = new Pipeline.Config();
  private final ExecutorService worker = Executors.newSingleThreadExecutor();
  private final Handler ui = new Handler(Looper.getMainLooper());
  private final AtomicBoolean cancel = new AtomicBoolean();
  private final List<Runnable> sync = new ArrayList<>();
  private LinearLayout card; private TextView status; private ImageView preview; private SharedPreferences prefs;
  private Video video; private Engine engine; private TFLiteNet net; private float maxFrame = 1000;
  private final Runnable render = () -> run(false, null);

  @Override protected void onCreate(Bundle b) {
    super.onCreate(b); prefs = getSharedPreferences("frameflow", 0);
    for (java.lang.reflect.Field f : Pipeline.Config.class.getFields()) if (prefs.contains(f.getName())) set(f.getName(), prefs.getFloat(f.getName(), 0));
    LinearLayout root = new LinearLayout(this); root.setOrientation(1); root.setPadding(24, 24, 24, 24); root.setFitsSystemWindows(true);
    String[] presets = {"Choose preset", "Default (Manual)", "Real-Life Footage", "Real-Life + Scene Cuts", "Anime Dedupe", "Anime Dedupe + Scene Cuts"};
    spinner(root, presets).setOnItemSelectedListener(pick(i -> {
      if (i == 0) return;
      Pipeline.Config p = Pipeline.Config.preset(i - 1);
      for (java.lang.reflect.Field f : Pipeline.Config.class.getFields()) if (!f.getName().equals("keyframes")) set(f.getName(), get(p, f.getName()));
      changed();
    }));
    section(root, "Time");
    choice("Time Control Mode", "timeMode", new int[]{0, 1, 2}, "Auto", "Speed %", "Manual Source Frame");
    slider("Speed %", "speed", 1, 800, 10, () -> c.timeMode == 1);
    slider("Manual Source Frame", "manual", 0, -1, 100, () -> c.timeMode == 2);
    slider("Start Frame Offset", "offset", 0, 300, 1, null);
    section(root, "Cadence and cuts");
    choice("Freeze-Frame Detection", "freeze", new int[]{0, 5, 4}, "Off", "v5", "v4");
    slider("Detection Sensitivity", "sensitivity", 0, 1, 100, () -> c.freeze != 0);
    slider("Search Range (0=Auto)", "search", 0, 16, 1, () -> c.freeze != 0);
    check("Particle 1s Rescue", "particle", () -> c.freeze == 5);
    check("Auto Scene-Cut Guard", "guard", null);
    slider("Scene-Cut Threshold", "cutThreshold", 0, 100, 10, () -> c.guard);
    choice("On Scene Cut", "cutAction", new int[]{0, 1, 2, 3}, "Snap Clean", "Hold Previous", "Cross-Fade", "Skip Interpolation");
    section(root, "Quality");
    choice("Cascade Mode", "cascade", new int[]{1, 2, 4, 8}, "Direct", "2x", "4x", "8x");
    check("Anti-Warp Ensemble", "antiWarp", null);
    slider("Anti-Warp Shield %", "shield", 0, 100, 1, () -> c.antiWarp);
    slider("Motion Fluidity %", "fluidity", 0, 100, 1, null);
    choice("Flow Pyramid Quality", "pyramid", new int[]{1, 2, 3}, "Low", "Medium", "High");
    slider("Flow Smoothing %", "smoothing", 0, 100, 1, null);
    slider("Motion Blur (RSMB)", "blur", 0, 100, 1, null);
    status = new TextView(this); root.addView(status); preview = new ImageView(this); preview.setAdjustViewBounds(true); root.addView(preview);
    button(root, "Open Video", () -> startActivityForResult(new Intent(Intent.ACTION_OPEN_DOCUMENT).setType("video/*"), 1));
    button(root, "Render Preview", render);
    button(root, "Export MP4", () -> { if (video != null) startActivityForResult(new Intent(Intent.ACTION_CREATE_DOCUMENT).setType("video/mp4").putExtra(Intent.EXTRA_TITLE, "frameflow.mp4"), 2); });
    button(root, "Cancel export", () -> cancel.set(true));
    ScrollView sv = new ScrollView(this); sv.addView(root); setContentView(sv); changed();
  }
  private void run(boolean export, Uri dest) {
    if (video == null) return;
    Video v = video; cancel.set(false);
    worker.execute(() -> {
      try {
        if (engine == null) { net = new TFLiteNet(getAssets()); engine = new Engine(net, 512); }
        Pipeline p = new Pipeline(engine, c); long start = SystemClock.elapsedRealtime();
        if (export) { v.export(p, c, dest, cancel, pc -> say("Exporting " + pc + "%")); say(cancel.get() ? "Cancelled (partial file)" : "Export finished"); }
        else {
          android.graphics.Bitmap bm = v.bitmap(p.render(v, 0, 1));
          ui.post(() -> preview.setImageBitmap(bm));
          say("IFNet | flow 512x512 | " + (SystemClock.elapsedRealtime() - start) + " ms/frame | " + net.delegate);
        }
      } catch (Throwable e) { say("Error: " + e); }
    });
  }
  @Override protected void onActivityResult(int req, int res, Intent d) {
    if (res != RESULT_OK || d == null) return;
    Uri u = d.getData();
    if (req == 2) { run(true, u); return; }
    worker.execute(() -> {
      try { Video v = new Video(this, u); ui.post(() -> { video = v; maxFrame = v.count() - 1; changed(); }); }
      catch (Exception e) { say("Error: " + e); }
    });
  }
  private void say(String s) { ui.post(() -> status.setText(s)); }
  private float get(Pipeline.Config from, String name) {
    try { Object o = Pipeline.Config.class.getField(name).get(from); return o instanceof Boolean ? ((Boolean) o ? 1 : 0) : o == null ? 0 : ((Number) o).floatValue(); }
    catch (ReflectiveOperationException e) { throw new AssertionError(e); }
  }
  private void set(String name, float v) {
    try {
      java.lang.reflect.Field f = Pipeline.Config.class.getField(name);
      if (f.getType() == int.class) f.setInt(c, Math.round(v)); else if (f.getType() == float.class) f.setFloat(c, v); else if (f.getType() == boolean.class) f.setBoolean(c, v != 0);
    } catch (ReflectiveOperationException e) { throw new AssertionError(e); }
  }
  private void changed() {
    SharedPreferences.Editor e = prefs.edit();
    for (java.lang.reflect.Field f : Pipeline.Config.class.getFields()) if (!f.getName().equals("keyframes")) e.putFloat(f.getName(), get(c, f.getName()));
    e.apply(); for (Runnable r : sync) r.run();
    ui.removeCallbacks(render); ui.postDelayed(render, 80);
  }
  private void update(String name, float v) { if (get(c, name) != v) { set(name, v); changed(); } }
  private void section(LinearLayout root, String title) {
    LinearLayout body = new LinearLayout(this); body.setOrientation(1);
    button(root, title, () -> body.setVisibility(body.getVisibility() == View.GONE ? View.VISIBLE : View.GONE)); root.addView(body); card = body;
  }
  private void button(LinearLayout p, String t, Runnable r) { Button b = new Button(this); b.setText(t); b.setOnClickListener(v -> r.run()); p.addView(b); }
  private Spinner spinner(LinearLayout p, String[] items) { Spinner s = new Spinner(this); s.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, items)); p.addView(s); return s; }
  private AdapterView.OnItemSelectedListener pick(java.util.function.IntConsumer f) {
    return new AdapterView.OnItemSelectedListener() {
      public void onItemSelected(AdapterView<?> a, View v, int i, long id) { f.accept(i); }
      public void onNothingSelected(AdapterView<?> a) {} };
  }
  private TextView label(String t) { TextView v = new TextView(this); v.setText(t); card.addView(v); return v; }
  private void choice(String t, String name, int[] values, String... items) {
    label(t); Spinner s = spinner(card, items); s.setOnItemSelectedListener(pick(i -> update(name, values[i])));
    sync.add(() -> { for (int i = 0; i < values.length; i++) if (values[i] == get(c, name)) s.setSelection(i); if (name.equals("cutAction")) s.setEnabled(c.guard); });
  }
  private void check(String t, String name, java.util.function.BooleanSupplier on) {
    CheckBox b = new CheckBox(this); b.setText(t); card.addView(b); b.setOnCheckedChangeListener((v, x) -> update(name, x ? 1 : 0));
    sync.add(() -> { b.setChecked(get(c, name) != 0); b.setEnabled(on == null || on.getAsBoolean()); });
  }
  private void slider(String t, String name, float min, float max, int scale, java.util.function.BooleanSupplier on) {
    TextView l = label(t); SeekBar s = new SeekBar(this); card.addView(s);
    s.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
      public void onProgressChanged(SeekBar b, int p, boolean user) { if (user) update(name, min + (float) p / scale); }
      public void onStartTrackingTouch(SeekBar b) {}
      public void onStopTrackingTouch(SeekBar b) {} });
    sync.add(() -> {
      s.setMax(Math.round(((max < 0 ? maxFrame : max) - min) * scale)); s.setProgress(Math.round((get(c, name) - min) * scale));
      s.setEnabled(on == null || on.getAsBoolean());
      l.setText(t + ": " + String.format(Locale.GERMANY, scale == 100 ? "%.2f" : scale == 10 ? "%.1f" : "%.0f", get(c, name)));
    });
  }
}
