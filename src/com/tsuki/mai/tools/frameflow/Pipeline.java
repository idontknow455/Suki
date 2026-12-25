package com.tsuki.mai.tools.frameflow;

/** Time control, cadence heuristics, cut handling, cascade, flow filters and approximate RSMB. */
public final class Pipeline {
  public interface Source { float[] frame(int i); int count(); int width(); int height(); }
  public static final class Config {
    public int timeMode, offset, freeze, search, cutAction, cascade = 1, pyramid = 1; // freeze 0 off,5,4; cut 0 snap,1 hold,2 fade,3 skip
    public float speed = 100, manual, blur, sensitivity = 1, cutThreshold = 38, shield = 30, fluidity = 50, smoothing;
    public boolean particle, guard, antiWarp;
    public float[] keyframes; // speed % per output frame; null = constant
    /** 0 default, 1 real life, 2 real+cuts, 3 anime, 4 anime+cuts. Values chosen here: none were specified. */
    public static Config preset(int p) {
      Config c = new Config();
      if (p == 0) c.timeMode = 2; else c.timeMode = 1;
      if (p >= 3) { c.freeze = 5; c.fluidity = 0; }
      if (p == 2 || p == 4) c.guard = true;
      return c;
    }
  }
  private final Engine engine; private final Config c; private float[] prev;
  public Pipeline(Engine e, Config c) { engine = e; this.c = c; }

  public double sourcePosition(int out, double fpsRatio) { // fpsRatio = sourceFps / outputFps
    double s = c.timeMode == 2 ? c.manual : out * fpsRatio;
    if (c.timeMode == 1) {
      if (c.keyframes == null) s *= c.speed / 100.0;
      else { s = 0; for (int i = 0; i < out; i++) s += fpsRatio * c.keyframes[Math.min(i, c.keyframes.length - 1)] / 100.0; }
    }
    return s + c.offset;
  }
  static float mad(float[] a, float[] b, int w, int x0, int y0, int x1, int y1) {
    double d = 0;
    for (int y = y0; y < y1; y++) for (int i = (y * w + x0) * 3; i < (y * w + x1) * 3; i++) d += Math.abs(a[i] - b[i]);
    return (float) (d * 255 / ((x1 - x0) * (y1 - y0) * 3));
  }
  boolean frozen(float[] a, float[] b, int w, int h) {
    float thr = (1 - c.sensitivity * (c.freeze == 4 ? .85f : 1)) * 2.4f + .1f;
    if (mad(a, b, w, 0, 0, w, h) > thr) return false;
    if (c.particle && c.freeze != 4) {
      int bw = Math.max(1, w / 8), bh = Math.max(1, h / 8);
      for (int y = 0; y + bh <= h; y += bh) for (int x = 0; x + bw <= w; x += bw)
        if (mad(a, b, w, x, y, x + bw, y + bh) > thr * 2.5f) return false;
    }
    return true;
  }
  public float[] render(Source src, int out, double fpsRatio) {
    int n = src.count(), w = src.width(), h = src.height();
    double s = Math.max(0, Math.min(n - 1, sourcePosition(out, fpsRatio)));
    int a = (int) s, b = Math.min(n - 1, a + 1); float t = (float) (s - a);
    float[] A = src.frame(a), B = src.frame(b);
    if (c.freeze != 0 && b > a && frozen(A, B, w, h)) {
      int end = Math.min(n - 1, a + (c.search == 0 ? 4 : c.search)), j = b + 1;
      while (j <= end && frozen(A, src.frame(j), w, h)) j++;
      if (j > end) return A.clone();
      t = (float) ((s - a) / (j - a)); b = j; B = src.frame(j);
    }
    if (c.guard && mad(A, B, w, 0, 0, w, h) > 100 - c.cutThreshold) {
      prev = null;
      if (c.cutAction == 1) return A.clone();
      if (c.cutAction == 3) return B.clone();
      if (c.cutAction == 0) return (t < .5f ? A : B).clone();
      float[] o = new float[A.length];
      for (int i = 0; i < o.length; i++) o[i] = A[i] + (B[i] - A[i]) * t;
      return o;
    }
    if (t == 0) return A.clone();
    return interpolate(A, B, w, h, t, c.cascade);
  }
  private float[] interpolate(float[] A, float[] B, int w, int h, float t, int depth) {
    if (depth > 1 && Math.abs(t - .5f) > 1e-4f) { // bisect toward t
      float[] M = interpolate(A, B, w, h, .5f, 1);
      return t < .5f ? interpolate(A, M, w, h, 2 * t, depth / 2) : interpolate(M, B, w, h, 2 * t - 1, depth / 2);
    }
    int S = engine.S;
    float[] a = Engine.resize(A, w, h, 3, S, S), b = Engine.resize(B, w, h, 3, S, S), f = engine.flow(a, b, t);
    float[] r = c.antiWarp ? engine.flow(b, a, 1 - t) : null;
    for (int l = 0; l < c.pyramid; l++) blur(f, S, l == 0 ? 0 : .5f);
    blur(f, S, c.smoothing / 100);
    float alpha = 1 - c.fluidity / 100 * .9f;
    if (prev != null) for (int i = 0; i < f.length; i++) if (i % 5 < 4) f[i] = alpha * f[i] + (1 - alpha) * prev[i];
    prev = f;
    float[] o = engine.composite(A, B, w, h, f);
    if (r != null) {
      float[] q = engine.composite(B, A, w, h, r);
      for (int i = 0; i < o.length; i++) o[i] += (q[i] - o[i]) * c.shield / 100;
    }
    return c.blur > 0 ? rsmb(o, w, h, f, S) : o;
  }
  private static void blur(float[] f, int S, float v) { // 3x3 gaussian on flow, blended by v
    if (v <= 0) return;
    float[] in = f.clone();
    for (int y = 0; y < S; y++) for (int x = 0; x < S; x++) for (int k = 0; k < 4; k++) {
      float g = 0;
      for (int j = -1; j <= 1; j++) for (int i = -1; i <= 1; i++)
        g += in[(Math.max(0, Math.min(S - 1, y + j)) * S + Math.max(0, Math.min(S - 1, x + i))) * 5 + k] * (2 - Math.abs(i)) * (2 - Math.abs(j)) / 16;
      int p = (y * S + x) * 5 + k; f[p] += (g - f[p]) * v;
    }
  }
  /** Approximation of RSMB (reference/rsmb.py): the exact compiled shader is unavailable. */
  private float[] rsmb(float[] img, int w, int h, float[] flow, int S) {
    int n = Math.max(3, Math.min(9, Math.round(3 + c.blur / 100 * 6))); float st = c.blur / 100;
    float[] f = Engine.resize(flow, S, S, 5, w, h), o = new float[img.length];
    for (int y = 0; y < h; y++) for (int x = 0; x < w; x++) for (int k = 0; k < 3; k++) {
      int p = y * w + x; float sum = 0;
      for (int i = 0; i < n; i++) {
        float d = ((float) i / (n - 1) - .5f) * st;
        sum += Engine.sample(img, w, h, 3, k, x + f[p * 5] * d * w / S, y + f[p * 5 + 1] * d * h / S);
      }
      o[p * 3 + k] = img[p * 3 + k] * (1 - st * .5f) + sum / n * st * .5f;
    }
    return o;
  }
}
