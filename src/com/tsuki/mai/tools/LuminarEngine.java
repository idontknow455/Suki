package com.tsuki.mai.tools;

import android.content.Context;
import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import org.mozilla.javascript.Parser;

/* JADX INFO: loaded from: classes3.dex */
public final class LuminarEngine {
    private long handle;

    private static native long nativeCreate(byte[] bArr);

    private static native void nativeDestroy(long j);

    private static native int[] nativeInterpolate(long j, int[] iArr, int[] iArr2, int i, int i2, float f);

    static {
        System.loadLibrary("luminar_net");
    }

    private LuminarEngine(long j) {
        this.handle = j;
    }

    public static LuminarEngine create(Context context) throws Exception {
        InputStream inputStreamOpen = context.getAssets().open("luminar/flow_v11_26_fp16.bin");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[Parser.ARGC_LIMIT];
        while (true) {
            int i = inputStreamOpen.read(bArr);
            if (i <= 0) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
        inputStreamOpen.close();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        long jNativeCreate = nativeCreate(byteArray);
        if (jNativeCreate == 0) {
            throw new IllegalStateException("weights rejected (" + byteArray.length + " bytes)");
        }
        return new LuminarEngine(jNativeCreate);
    }

    public boolean isAlive() {
        return this.handle != 0;
    }

    public Bitmap interpolate(Bitmap bitmap, Bitmap bitmap2, float f) {
        if (this.handle == 0) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false);
        Bitmap bitmapCopy2 = bitmap2.copy(Bitmap.Config.ARGB_8888, false);
        int i = width * height;
        int[] iArr = new int[i];
        int[] iArr2 = new int[i];
        bitmapCopy.getPixels(iArr, 0, width, 0, 0, width, height);
        bitmapCopy2.getPixels(iArr2, 0, width, 0, 0, width, height);
        int[] iArrNativeInterpolate = nativeInterpolate(this.handle, iArr, iArr2, width, height, f);
        if (iArrNativeInterpolate == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.setPixels(iArrNativeInterpolate, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
    }

    public void close() {
        if (this.handle != 0) {
            nativeDestroy(this.handle);
            this.handle = 0L;
        }
    }
}
