package support;

import android.content.Context;
import android.os.SystemClock;
import com.tsuki.mai.security.NativeGuardBridge;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SupportCgcjahsiim_623f71 {
    public static volatile int GKq38MfC;
    public static volatile long UHRdfFZU;
    public static volatile boolean c3kDDFvK3;
    public static final byte[] VjuiSz15 = {-76, 112, 68, 114, -48, 113, -94, -1, 58, 48, 40, -74, 127, -24, -104, -107, -30, 101, 58};
    public static final byte[] GNJJJSAf = {122, -59, 67, 53, 23, 79, 82, 113, 82, 4, 21, -43, -15, -90, -64, 109, 75, -35, -86, -96, -14, -37, 111, -36, 14, -77, -110, -90, 110, 106, 0, -71};
    public static final byte[] CGCJaHsiIM = {21, -13, -88, -19, 62, 8, -72, -45};
    public static final long gF9zmS4 = SystemClock.uptimeMillis();

    public static final String CGCJaHsiIM(String str) {
        if (NativeGuardBridge.VjuiSz15) {
            try {
                String strNativeGetConfig = NativeGuardBridge.nativeGetConfig(1);
                if (!SupportG6qht2s_f472d8.Zzys6L4(strNativeGetConfig, "https://")) {
                    strNativeGetConfig = null;
                }
                if (strNativeGetConfig != null) {
                    return strNativeGetConfig;
                }
            } catch (Throwable unused) {
            }
        }
        return str;
    }

    public static final void GKq38MfC(Context context) {
    }

    public static byte[] GNJJJSAf(byte[] bArr, int i) {
        byte[] bArr2 = new byte[bArr.length];
        int i2 = i ^ 1923332846;
        int length = bArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            i2 = (i2 * 1664525) + 1013904223;
            bArr2[i3] = (byte) (((i2 >>> 16) & 255) ^ bArr[i3]);
        }
        return bArr2;
    }

    public static void UHRdfFZU(boolean z) {
    }

    public static boolean VjuiSz15() {
        return true;
    }

    public static void gF9zmS4() {
    }
}
