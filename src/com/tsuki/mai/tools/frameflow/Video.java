package com.tsuki.mai.tools.frameflow;

import android.content.Context;
import android.graphics.*;
import android.media.*;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.IntConsumer;

/** Frame source plus H.264 export with AAC passthrough. */
final class Video implements Pipeline.Source {
  private final Context ctx; private final Uri uri;
  private final MediaMetadataRetriever r = new MediaMetadataRetriever();
  private final Map<Integer, float[]> cache = new LinkedHashMap<Integer, float[]>(8, .75f, true) {
    protected boolean removeEldestEntry(Map.Entry<Integer, float[]> e) { return size() > 6; } };
  float fps = 30; private int n, w, h;

  Video(Context c, Uri u) throws Exception {
    ctx = c; uri = u; r.setDataSource(c, u);
    MediaExtractor x = new MediaExtractor(); x.setDataSource(c, u, null);
    for (int i = 0; i < x.getTrackCount(); i++) {
      MediaFormat f = x.getTrackFormat(i);
      if (f.getString(MediaFormat.KEY_MIME).startsWith("video/") && f.containsKey(MediaFormat.KEY_FRAME_RATE)) fps = f.getInteger(MediaFormat.KEY_FRAME_RATE);
    }
    x.release();
    n = Math.max(1, (int) (Long.parseLong(r.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION)) * fps / 1000));
    Bitmap b = r.getFrameAtTime(0); w = b.getWidth() & ~1; h = b.getHeight() & ~1;
  }
  public int count() { return n; }
  public int width() { return w; }
  public int height() { return h; }
  public float[] frame(int i) {
    float[] f = cache.get(i);
    if (f != null) return f;
    Bitmap b = r.getFrameAtTime((long) ((i + .25) * 1e6 / fps), MediaMetadataRetriever.OPTION_CLOSEST);
    if (b == null) throw new IllegalStateException("Cannot decode frame " + i);
    int[] p = new int[w * h]; b.getPixels(p, 0, w, 0, 0, w, h); f = new float[w * h * 3];
    for (int k = 0; k < p.length; k++) { f[k * 3] = (p[k] >> 16 & 255) / 255f; f[k * 3 + 1] = (p[k] >> 8 & 255) / 255f; f[k * 3 + 2] = (p[k] & 255) / 255f; }
    cache.put(i, f); return f;
  }
  Bitmap bitmap(float[] f) {
    int[] p = new int[w * h];
    for (int k = 0; k < p.length; k++) p[k] = Color.rgb(Math.round(f[k * 3] * 255), Math.round(f[k * 3 + 1] * 255), Math.round(f[k * 3 + 2] * 255));
    return Bitmap.createBitmap(p, w, h, Bitmap.Config.ARGB_8888);
  }
  void export(Pipeline pl, Pipeline.Config c, Uri dest, AtomicBoolean cancel, IntConsumer progress) throws Exception {
    int total = n;
    if (c.timeMode != 2) for (total = 0; total < n * 100 && pl.sourcePosition(total, 1) <= n - 1; ) total++;
    total = Math.max(1, total);
    MediaExtractor audio = new MediaExtractor(); audio.setDataSource(ctx, uri, null);
    MediaFormat af = null;
    for (int i = 0; i < audio.getTrackCount() && af == null; i++)
      if ("audio/mp4a-latm".equals(audio.getTrackFormat(i).getString(MediaFormat.KEY_MIME))) { af = audio.getTrackFormat(i); audio.selectTrack(i); }
    MediaFormat vf = MediaFormat.createVideoFormat("video/avc", w, h);
    vf.setInteger(MediaFormat.KEY_COLOR_FORMAT, MediaCodecInfo.CodecCapabilities.COLOR_FormatSurface);
    vf.setInteger(MediaFormat.KEY_BIT_RATE, w * h * 6); vf.setFloat(MediaFormat.KEY_FRAME_RATE, fps); vf.setInteger(MediaFormat.KEY_I_FRAME_INTERVAL, 1);
    MediaCodec enc = MediaCodec.createEncoderByType("video/avc");
    try (ParcelFileDescriptor fd = ctx.getContentResolver().openFileDescriptor(dest, "rwt")) {
      enc.configure(vf, null, null, MediaCodec.CONFIGURE_FLAG_ENCODE);
      Surface s = enc.createInputSurface(); enc.start();
      MediaMuxer mux = new MediaMuxer(fd.getFileDescriptor(), MediaMuxer.OutputFormat.MUXER_OUTPUT_MPEG_4);
      MediaCodec.BufferInfo info = new MediaCodec.BufferInfo();
      int vt = -1, at = -1, written = 0;
      for (int i = 0; i <= total; i++) {
        boolean end = i == total || cancel.get();
        if (end) enc.signalEndOfInputStream();
        else {
          Bitmap b = bitmap(pl.render(this, i, 1));
          Canvas cv = s.lockHardwareCanvas(); cv.drawBitmap(b, 0, 0, null); s.unlockCanvasAndPost(cv);
          progress.accept((i + 1) * 100 / total);
        }
        while (true) {
          int o = enc.dequeueOutputBuffer(info, end ? 100000 : 10000);
          if (o == MediaCodec.INFO_OUTPUT_FORMAT_CHANGED) { vt = mux.addTrack(enc.getOutputFormat()); if (af != null) at = mux.addTrack(af); mux.start(); }
          else if (o >= 0) {
            if ((info.flags & MediaCodec.BUFFER_FLAG_CODEC_CONFIG) == 0 && info.size > 0) {
              info.presentationTimeUs = (long) (written++ * 1e6 / fps);
              mux.writeSampleData(vt, enc.getOutputBuffer(o), info);
            }
            enc.releaseOutputBuffer(o, false);
            if ((info.flags & MediaCodec.BUFFER_FLAG_END_OF_STREAM) != 0) break;
          } else if (!end) break;
        }
        if (end) break;
      }
      if (at >= 0) {
        ByteBuffer buf = ByteBuffer.allocate(1 << 20); int size;
        while ((size = audio.readSampleData(buf, 0)) >= 0 && audio.getSampleTime() < written * 1e6 / fps) {
          info.set(0, size, audio.getSampleTime(), MediaCodec.BUFFER_FLAG_KEY_FRAME); mux.writeSampleData(at, buf, info); audio.advance();
        }
      }
      mux.stop(); mux.release();
    } finally { enc.release(); audio.release(); }
  }
}
