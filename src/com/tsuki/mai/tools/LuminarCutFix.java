package com.tsuki.mai.tools;

import android.graphics.Rect;
import android.media.Image;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.widget.TextView;
import java.io.File;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.mozilla.javascript.Token;

/* JADX INFO: loaded from: classes3.dex */
public final class LuminarCutFix implements Runnable {
    static final int GRID = 8;
    static final int SIDE = 96;
    private final Object bridge;
    private final float cutThresh;
    private final boolean detect;
    private final boolean guard;
    private final long inMs;
    private final String layerId;
    private final Handler main = new Handler(Looper.getMainLooper());
    private final String mediaId;
    private final long offsetMs;
    private final long outMs;
    private final String path;
    private final boolean rescue;
    private final float sens;
    private final TextView status;

    private LuminarCutFix(Object obj, String str, String str2, String str3, long j, long j2, long j3, boolean z, float f, boolean z2, boolean z3, float f2, TextView textView) {
        this.bridge = obj;
        this.layerId = str;
        this.mediaId = str2;
        this.path = str3;
        this.inMs = j;
        this.outMs = j2;
        this.offsetMs = j3;
        this.detect = z;
        this.sens = f;
        this.rescue = z2;
        this.guard = z3;
        this.cutThresh = f2;
        this.status = textView;
    }

    public static void start(Object obj, String str, int i, float f, boolean z, boolean z2, float f2, TextView textView) {
        String str2 = null;
        String str3 = null;
        try {
            for (String str4 : expand(obj, str)) {
                String str5 = (String) call(obj, "getLayerMediaPath", str4);
                if (str5 != null && new File(str5).exists()) {
                    str3 = str5;
                    str2 = str4;
                    break;
                }
            }
            if (str3 != null) {
                Iterator<String> it = expand(obj, str).iterator();
                while (it.hasNext()) {
                    List list = (List) obj.getClass().getMethod("listKeyframes", String.class, String.class).invoke(obj, it.next(), "time:remap");
                    if (list != null && !list.isEmpty()) {
                        show(textView, "Layer already has a speed/time-remap curve. Undo or reset it first.");
                        return;
                    }
                }
                long jNum = num(obj, "getLayerInMs", str2);
                long jNum2 = num(obj, "getLayerOutMs", str2);
                long jMax = Math.max(0L, num(obj, "getLayerMediaOffsetMs", str2));
                if (jNum2 - jNum >= 120) {
                    show(textView, "Scanning every frame…");
                    new Thread(new LuminarCutFix(obj, str, str2, str3, jNum, jNum2, jMax, i != 0, f, z, z2, f2, textView)).start();
                    return;
                } else {
                    show(textView, "Layer is too short to scan");
                    return;
                }
            }
            show(textView, "Selected layer has no video media file");
        } catch (Throwable th) {
            show(textView, "Could not read layer: " + th.getClass().getSimpleName());
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            final Detector detector = new Detector(this.detect, this.sens, this.rescue, this.guard, this.cutThresh);
            decode(detector);
            final List<long[]> listSegments = detector.segments(this.inMs, this.outMs, this.offsetMs);
            this.main.post(new Runnable() { // from class: com.tsuki.mai.tools.LuminarCutFix.1
                @Override // java.lang.Runnable
                public void run() {
                    LuminarCutFix.this.apply(detector, listSegments);
                }
            });
        } catch (Throwable th) {
            this.main.post(new Runnable() { // from class: com.tsuki.mai.tools.LuminarCutFix.2
                @Override // java.lang.Runnable
                public void run() {
                    LuminarCutFix.show(LuminarCutFix.this.status, "Scan failed: " + th);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void apply(Detector detector, List<long[]> list) {
        int i;
        String str;
        String str2;
        String str3 = detector.frames + " frames checked · " + detector.duplicates + " duplicate · " + detector.cuts + " scene cut";
        if (list.isEmpty()) {
            show(this.status, str3 + ((this.detect && detector.duplicates == 0) ? ". Lower Detection Sensitivity to catch more." : ""));
            return;
        }
        int i2 = 0;
        int i3 = 0;
        try {
            Method method = this.bridge.getClass().getMethod("setSpeed", String.class, Double.TYPE);
            Method declaredMethod = Class.forName("com.tsuki.mai.tools.LuminarTools").getDeclaredMethod("writeRemapCurve", Object.class, String.class, Long.TYPE, Long.TYPE, Long.TYPE, ArrayList.class);
            declaredMethod.setAccessible(true);
            for (String str4 : expand(this.bridge, this.layerId)) {
                long jNum = num(this.bridge, "getLayerInMs", str4);
                long jNum2 = num(this.bridge, "getLayerOutMs", str4);
                ArrayList<long[]> arrayListClip = clip(list, jNum, jNum2);
                long j = 0;
                for (long[] jArr : arrayListClip) {
                    j += jArr[1] - jArr[0];
                }
                long j2 = jNum2 - jNum;
                if (j > 0 && j2 - j >= 100) {
                    i3++;
                    if (((Boolean) method.invoke(this.bridge, str4, Double.valueOf(j2 / (j2 - j)))).booleanValue()) {
                        i2 = ((Boolean) declaredMethod.invoke(null, this.bridge, str4, Long.valueOf(num(this.bridge, "getLayerInMs", str4)), Long.valueOf(num(this.bridge, "getLayerOutMs", str4)), Long.valueOf(jNum2), arrayListClip)).booleanValue() ? i2 + 1 : i2;
                    }
                }
            }
            str = "";
            i = i3;
        } catch (Throwable th) {
            i = i3;
            str = " (" + th.getClass().getSimpleName() + ")";
        }
        TextView textView = this.status;
        StringBuilder sbAppend = new StringBuilder().append(str3);
        if (i2 > 0 && i2 == i && str.isEmpty()) {
            str2 = " · cut on " + i2 + " layer" + (i2 == 1 ? "" : "s");
        } else {
            str2 = " · cut failed on " + Math.max(1, i - i2) + " layer(s)" + str + ". Use Undo.";
        }
        show(textView, sbAppend.append(str2).toString());
    }

    static ArrayList<long[]> clip(List<long[]> list, long j, long j2) {
        ArrayList<long[]> arrayList = new ArrayList<>();
        for (long[] jArr : list) {
            long jMax = Math.max(jArr[0], 1 + j);
            long jMin = Math.min(jArr[1], j2);
            if (jMin > jMax) {
                arrayList.add(new long[]{jMax, jMin});
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d7  */
    private void decode(Detector detector) throws Exception {
        Throwable th;
        MediaExtractor mediaExtractor = new MediaExtractor();
        MediaCodec mediaCodec = null;
        try {
            mediaExtractor.setDataSource(this.path);
            MediaFormat mediaFormat = null;
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 >= mediaExtractor.getTrackCount()) {
                    break;
                }
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(i2);
                if (trackFormat.getString("mime").startsWith("video/")) {
                    mediaExtractor.selectTrack(i2);
                    mediaFormat = trackFormat;
                    break;
                }
                i = i2 + 1;
            }
            if (mediaFormat == null) {
                throw new IllegalStateException("no video track");
            }
            long jMax = Math.max(0L, mediaExtractor.getSampleTime());
            long j = jMax + (this.offsetMs * 1000);
            long j2 = j + ((this.outMs - this.inMs) * 1000);
            mediaExtractor.seekTo(j, 0);
            mediaFormat.setInteger("color-format", 2135033992);
            MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(mediaFormat.getString("mime"));
            try {
                mediaCodecCreateDecoderByType.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 0);
                mediaCodecCreateDecoderByType.start();
                MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                int i3 = 0;
                boolean z = false;
                while (true) {
                    if (z) {
                        z = z;
                    } else {
                        int iDequeueInputBuffer = mediaCodecCreateDecoderByType.dequeueInputBuffer(10000L);
                        if (iDequeueInputBuffer < 0) {
                            z = z;
                        } else {
                            int sampleData = mediaExtractor.readSampleData(mediaCodecCreateDecoderByType.getInputBuffer(iDequeueInputBuffer), 0);
                            if (sampleData < 0) {
                                mediaCodecCreateDecoderByType.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                                z = true;
                            } else {
                                mediaCodecCreateDecoderByType.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, mediaExtractor.getSampleTime(), 0);
                                mediaExtractor.advance();
                                z = z;
                            }
                        }
                    }
                    int iDequeueOutputBuffer = mediaCodecCreateDecoderByType.dequeueOutputBuffer(bufferInfo, 10000L);
                    if (iDequeueOutputBuffer < 0) {
                        int i4 = i3 + 1;
                        if (i4 > 500) {
                            throw new IllegalStateException("decoder stalled");
                        }
                        i3 = i4;
                    } else {
                        long j3 = bufferInfo.presentationTimeUs;
                        boolean z2 = (bufferInfo.flags & 4) != 0;
                        if (bufferInfo.size > 0 && j3 >= j && j3 < j2) {
                            Image outputImage = mediaCodecCreateDecoderByType.getOutputImage(iDequeueOutputBuffer);
                            if (outputImage == null) {
                                throw new IllegalStateException("unsupported decoder output");
                            }
                            detector.add((j3 - jMax) / 1000, luma(outputImage));
                            outputImage.close();
                        }
                        mediaCodecCreateDecoderByType.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        if (!z2 && j3 < j2) {
                            i3 = 0;
                        } else {
                            if (detector.frames < 2) {
                                throw new IllegalStateException("no frames decoded");
                            }
                            if (mediaCodecCreateDecoderByType != null) {
                                mediaCodecCreateDecoderByType.release();
                            }
                            mediaExtractor.release();
                            return;
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                mediaCodec = mediaCodecCreateDecoderByType;
                if (mediaCodec != null) {
                    mediaCodec.release();
                }
                mediaExtractor.release();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static int[] luma(Image image) {
        Image.Plane plane = image.getPlanes()[0];
        ByteBuffer buffer = plane.getBuffer();
        int rowStride = plane.getRowStride();
        int pixelStride = plane.getPixelStride();
        Rect cropRect = image.getCropRect();
        int iWidth = cropRect.width();
        int iHeight = cropRect.height();
        int[] iArr = new int[9216];
        int[] iArr2 = new int[9216];
        byte[] bArr = new byte[((iWidth - 1) * pixelStride) + 1];
        for (int i = 0; i < iHeight; i += 2) {
            buffer.position(((cropRect.top + i) * rowStride) + (cropRect.left * pixelStride));
            buffer.get(bArr);
            int i2 = ((i * 96) / iHeight) * 96;
            for (int i3 = 0; i3 < iWidth; i3 += 2) {
                int i4 = ((i3 * 96) / iWidth) + i2;
                iArr[i4] = iArr[i4] + (bArr[i3 * pixelStride] & 255);
                iArr2[i4] = iArr2[i4] + 1;
            }
        }
        for (int i5 = 0; i5 < iArr.length; i5++) {
            if (iArr2[i5] > 0) {
                iArr[i5] = iArr[i5] / iArr2[i5];
            }
        }
        return iArr;
    }

    static final class Detector {
        final float cutThr;
        int cuts;
        final boolean detect;
        int duplicates;
        int frames;
        final float freezeThr;
        final boolean guard;
        private int[] kept;
        private int[] previous;
        final boolean rescue;
        final ArrayList<Long> pts = new ArrayList<>();
        final ArrayList<Boolean> dup = new ArrayList<>();

        Detector(boolean z, float f, boolean z2, boolean z3, float f2) {
            this.detect = z;
            this.rescue = z2;
            this.guard = z3;
            this.freezeThr = ((1.0f - f) * 2.4f) + 0.1f;
            this.cutThr = 100.0f - f2;
        }

        void add(long j, int[] iArr) {
            boolean z = false;
            if (this.previous != null) {
                if (this.guard && LuminarCutFix.mad(iArr, this.previous) > this.cutThr) {
                    this.cuts++;
                }
                if (this.detect && LuminarCutFix.mad(iArr, this.kept) <= this.freezeThr && (!this.rescue || LuminarCutFix.blockMad(iArr, this.kept) <= this.freezeThr * 2.5f)) {
                    z = true;
                }
            }
            if (z) {
                this.duplicates++;
            } else {
                this.kept = iArr;
            }
            this.previous = iArr;
            this.pts.add(Long.valueOf(j));
            this.dup.add(Boolean.valueOf(z));
            this.frames++;
        }

        List<long[]> segments(long j, long j2, long j3) {
            ArrayList arrayList = new ArrayList();
            int i = 1;
            while (true) {
                int i2 = i;
                if (i2 < this.pts.size()) {
                    if (this.dup.get(i2).booleanValue()) {
                        long jLongValue = i2 + 1 < this.pts.size() ? this.pts.get(i2 + 1).longValue() : (2 * this.pts.get(i2).longValue()) - this.pts.get(i2 - 1).longValue();
                        long jLongValue2 = (this.pts.get(i2).longValue() + j) - j3;
                        long jMin = Math.min(j2, (jLongValue + j) - j3);
                        if (jMin > jLongValue2) {
                            if (arrayList.isEmpty() || jLongValue2 > ((long[]) arrayList.get(arrayList.size() - 1))[1]) {
                                arrayList.add(new long[]{jLongValue2, jMin});
                            } else {
                                ((long[]) arrayList.get(arrayList.size() - 1))[1] = jMin;
                            }
                        }
                    }
                    i = i2 + 1;
                } else {
                    return arrayList;
                }
            }
        }
    }

    static float mad(int[] iArr, int[] iArr2) {
        long jAbs = 0;
        for (int i = 0; i < iArr.length; i++) {
            jAbs += (long) Math.abs(iArr[i] - iArr2[i]);
        }
        return jAbs / iArr.length;
    }

    static float blockMad(int[] iArr, int[] iArr2) {
        float f = 0.0f;
        int i = 0;
        while (i < 8) {
            int i2 = 0;
            float fMax = f;
            while (i2 < 8) {
                int iAbs = 0;
                for (int i3 = i * 12; i3 < (i + 1) * 12; i3++) {
                    for (int i4 = i2 * 12; i4 < (i2 + 1) * 12; i4++) {
                        iAbs += Math.abs(iArr[(i3 * 96) + i4] - iArr2[(i3 * 96) + i4]);
                    }
                }
                i2++;
                fMax = Math.max(fMax, iAbs / Token.SETELEM_OP);
            }
            i++;
            f = fMax;
        }
        return f;
    }

    private static List<String> expand(Object obj, String str) throws Exception {
        Method declaredMethod = Class.forName("com.tsuki.mai.tools.LuminarTools").getDeclaredMethod("expandGroup", Object.class, String.class);
        declaredMethod.setAccessible(true);
        return (List) declaredMethod.invoke(null, obj, str);
    }

    private static Object call(Object obj, String str, String str2) throws Exception {
        return obj.getClass().getMethod(str, String.class).invoke(obj, str2);
    }

    private static long num(Object obj, String str, String str2) throws Exception {
        return ((Number) call(obj, str, str2)).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void show(TextView textView, String str) {
        textView.setText(str);
        textView.setVisibility(0);
    }
}
