package com.tsuki.mai.tools.frameflow;

/** IFNet forward using only the FrameFlow weights. Images are HWC floats 0..1. Models run at SxS. */
public final class Engine {
  public interface Net { void run(int model, float[] in, float[] out); } // -1 encode, 0..4 blocks
  private final Net net; public final int S;
  public Engine(Net net, int s) { this.net = net; S = s; }

  static float sample(float[] a, int w, int h, int c, int k, float x, float y) { // bilinear, border
    x = Math.max(0, Math.min(w - 1, x)); y = Math.max(0, Math.min(h - 1, y));
    int x0 = (int) x, y0 = (int) y, x1 = Math.min(w - 1, x0 + 1), y1 = Math.min(h - 1, y0 + 1);
    float fx = x - x0, fy = y - y0;
    float p = a[(y0 * w + x0) * c + k], q = a[(y0 * w + x1) * c + k], r = a[(y1 * w + x0) * c + k], s = a[(y1 * w + x1) * c + k];
    return (p + (q - p) * fx) * (1 - fy) + (r + (s - r) * fx) * fy;
  }
  public static float[] resize(float[] a, int w, int h, int c, int W, int H) { // align_corners=False
    float[] o = new float[W * H * c];
    for (int y = 0; y < H; y++) for (int x = 0; x < W; x++) for (int k = 0; k < c; k++)
      o[(y * W + x) * c + k] = sample(a, w, h, c, k, (x + .5f) * w / W - .5f, (y + .5f) * h / H - .5f);
    return o;
  }
  /** Copies channels [from,from+n) of img, warped by flow channels f,f+1 (stride 5), into dst. */
  private void warpInto(float[] dst, int dc, int at, float[] img, int ic, float[] flow, int f) {
    for (int y = 0; y < S; y++) for (int x = 0; x < S; x++) {
      int p = y * S + x;
      for (int k = 0; k < ic; k++) dst[p * dc + at + k] = sample(img, S, S, ic, k, x + flow[p * 5 + f], y + flow[p * 5 + f + 1]);
    }
  }
  private static void put(float[] dst, int dc, int at, float[] src, int sc, int from, int n) {
    for (int p = 0; p < src.length / sc; p++) System.arraycopy(src, p * sc + from, dst, p * dc + at, n);
  }
  /** a, b are SxSx3. Returns SxSx5: flow (4) and mask logit (1), in SxS pixels. */
  public float[] flow(float[] a, float[] b, float t) {
    int n = S * S;
    float[] fa = new float[n * 4], fb = new float[n * 4], acc = new float[n * 5], feat = new float[n * 8], tp = new float[n];
    net.run(-1, a, fa); net.run(-1, b, fb); java.util.Arrays.fill(tp, t);
    for (int i = 0; i < 5; i++) {
      int scale = 16 >> i, s = S / scale, c = i == 0 ? 15 : 24;
      float[] x = new float[n * c];
      if (i == 0) { put(x, c, 0, a, 3, 0, 3); put(x, c, 3, b, 3, 0, 3); put(x, c, 6, fa, 4, 0, 4); put(x, c, 10, fb, 4, 0, 4); put(x, c, 14, tp, 1, 0, 1); }
      else {
        warpInto(x, c, 0, a, 3, acc, 0); warpInto(x, c, 3, b, 3, acc, 2); warpInto(x, c, 6, fa, 4, acc, 0); warpInto(x, c, 10, fb, 4, acc, 2);
        put(x, c, 14, tp, 1, 0, 1); put(x, c, 15, acc, 5, 4, 1); put(x, c, 16, feat, 8, 0, 8);
      }
      float[] in = resize(x, S, S, c, s, s);
      if (i > 0) {
        float[] fl = resize(acc, S, S, 5, s, s), j = new float[s * s * 28];
        put(j, 28, 0, in, 24, 0, 24);
        for (int p = 0; p < s * s; p++) for (int k = 0; k < 4; k++) j[p * 28 + 24 + k] = fl[p * 5 + k] / scale;
        in = j;
      }
      float[] o = new float[s * s * 13]; net.run(i, in, o);
      o = resize(o, s, s, 13, S, S);
      for (int p = 0; p < n; p++) {
        for (int k = 0; k < 4; k++) acc[p * 5 + k] += o[p * 13 + k] * scale;
        acc[p * 5 + 4] = o[p * 13 + 4];
      }
      put(feat, 8, 0, o, 13, 5, 8);
    }
    return acc;
  }
  /** Full-resolution warp and blend using the SxS flow. */
  public float[] composite(float[] a, float[] b, int w, int h, float[] fl) {
    float[] f = resize(fl, S, S, 5, w, h), o = new float[w * h * 3];
    float sx = (float) w / S, sy = (float) h / S;
    for (int y = 0; y < h; y++) for (int x = 0; x < w; x++) {
      int p = y * w + x;
      float m = (float) (1 / (1 + Math.exp(-f[p * 5 + 4])));
      for (int k = 0; k < 3; k++)
        o[p * 3 + k] = Math.max(0, Math.min(1, m * sample(a, w, h, 3, k, x + f[p * 5] * sx, y + f[p * 5 + 1] * sy)
            + (1 - m) * sample(b, w, h, 3, k, x + f[p * 5 + 2] * sx, y + f[p * 5 + 3] * sy)));
    }
    return o;
  }
}
