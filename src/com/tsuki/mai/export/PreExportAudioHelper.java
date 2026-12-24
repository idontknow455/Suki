package com.tsuki.mai.export;

import android.app.ActivityManager;
import android.content.Context;
import android.media.MediaExtractor;
import android.os.SystemClock;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import support.SupportAawjf6fh_461551;
import support.SupportF6rokew_45c9ae;
import support.SupportG6qht2s_f472d8;
import support.SupportUgssdblux_a627d9;
import support.SupportInvoke_e311db;
import support.SupportEquals_e51b68;
import support.SupportWzgcypw_642ed9;
import support.SupportCgcjahsiim_3c7454;
import support.SupportF6rokew_6e0884;
import support.SupportEzdzcv6_eee0ac;
import support.SupportInvoke_0aa894;
import support.SupportInvoke_c9d11a;
import support.Support_86d7ec;
import support.Support_e7be89;
import support.Support_b3e2fb;
import support.SupportA05t2pmh_a7e81a;
import support.SupportEzdzcv6_66d031;

/* JADX INFO: loaded from: classes3.dex */
public final class PreExportAudioHelper {
    public static final ConcurrentHashMap VjuiSz15 = new ConcurrentHashMap();

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 6521. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static boolean CGCJaHsiIM(java.lang.String r30, java.lang.String r31, java.lang.String r32, long r33, long r35) {
        /*
            Method dump skipped, instruction units count: 652
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tsuki.mai.export.PreExportAudioHelper.CGCJaHsiIM(java.lang.String, java.lang.String, java.lang.String, long, long):boolean");
    }

    public static boolean GKq38MfC(File file, File file2) throws IllegalAccessException, InvocationTargetException {
        if (file.isFile() && file.length() > 0) {
            File file3 = new File(file2.getParentFile(), file2.getName() + ".bak");
            if (file3.exists()) {
                file3.delete();
            }
            boolean zExists = file2.exists();
            if (zExists && !file2.renameTo(file3)) {
                file2.delete();
                zExists = false;
            }
            if (!file.renameTo(file2)) {
                try {
                    VjuiSz15(file, file2);
                    file.delete();
                    if (zExists) {
                        file3.delete();
                    }
                } catch (IOException unused) {
                    if (zExists && file3.exists()) {
                        file3.renameTo(file2);
                    }
                }
            } else if (zExists) {
                file3.delete();
                return true;
            }
            return true;
        }
        return false;
    }

    public static int GNJJJSAf(MediaExtractor mediaExtractor, String str) {
        int trackCount = mediaExtractor.getTrackCount();
        for (int i = 0; i < trackCount; i++) {
            String string = mediaExtractor.getTrackFormat(i).getString("mime");
            if (string != null && SupportG6qht2s_f472d8.Zzys6L4(string, str)) {
                return i;
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x017d A[LOOP:5: B:62:0x017b->B:63:0x017d, LOOP_END] */
    public static int UHRdfFZU(ArrayList arrayList, LinkedHashMap linkedHashMap, long j, long j2, long j3, File file) throws Throwable {
        Object obj;
        int size;
        int i;
        char c = 2;
        int i2 = 1;
        SupportInvoke_e311db hyCS97 = new SupportInvoke_e311db(linkedHashMap, i2, new SupportF6rokew_6e0884(new SupportWzgcypw_642ed9(), 7));
        SupportInvoke_c9d11a acfaiw = new SupportInvoke_c9d11a(25);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            arrayList2.add(new SupportEzdzcv6_66d031((SupportEquals_e51b68) obj2, j, acfaiw));
        }
        if (arrayList2.isEmpty()) {
            return 0;
        }
        SupportInvoke_0aa894 xf9BNCqkM = new SupportInvoke_0aa894(6, arrayList2);
        SupportEzdzcv6_eee0ac x5PRUel = new SupportEzdzcv6_eee0ac(file.getAbsolutePath());
        try {
            float[] fArr = new float[8192];
            short[] sArr = new short[8192];
            float[] fArr2 = new float[2];
            long j4 = j2;
            int i5 = 0;
            long j5 = 0;
            while (j4 < j3) {
                if (Thread.currentThread().isInterrupted()) {
                    throw new CancellationException("Pre-export audio cancelled");
                }
                char c2 = c;
                int i6 = i2;
                try {
                    int iMin = (int) Math.min(4096L, j3 - j4);
                    int i7 = iMin * 2;
                    float f = 0.0f;
                    Arrays.fill(fArr, i3, i7, 0.0f);
                    int size3 = arrayList2.size();
                    int i8 = i5;
                    int i9 = i3;
                    while (i9 < size3) {
                        long j6 = j4;
                        int i10 = iMin;
                        float f2 = f;
                        long j7 = j5;
                        int i11 = i9;
                        int i12 = size3;
                        if (((SupportEzdzcv6_66d031) arrayList2.get(i9)).whjgU(fArr, j6, i10, j7, hyCS97, xf9BNCqkM, fArr2)) {
                            i8 = i6;
                        }
                        i9 = i11 + 1;
                        f = f2;
                        iMin = i10;
                        size3 = i12;
                        j5 = j7;
                        j4 = j6;
                    }
                    long j8 = j4;
                    int i13 = iMin;
                    float f3 = f;
                    long j9 = j5;
                    int i14 = i3;
                    while (i14 < i7) {
                        float f4 = f3;
                        float f5 = fArr[i14];
                        int i15 = Support_b3e2fb.VjuiSz15;
                        if (Float.isNaN(f5) || Float.isInfinite(f5)) {
                            f5 = f4;
                        } else {
                            float f6 = f5 < f4 ? -f5 : f5;
                            if (f6 > 0.9f) {
                                float f7 = (f6 - 0.9f) / 0.1f;
                                float f8 = ((f7 / (f7 + 1.0f)) * 0.1f) + 0.9f;
                                if (f8 > 0.9995f) {
                                    f8 = 0.9995f;
                                }
                                f5 = f5 < f4 ? -f8 : f8;
                            }
                        }
                        sArr[i14] = (short) (f5 * 32767.0f);
                        i14++;
                        f3 = f4;
                    }
                    long j10 = i13;
                    int iMax = (int) Math.max(0L, Math.min(j10, ((long) x5PRUel.QVd7WzeM) - x5PRUel.AAWjF6fH));
                    x5PRUel.AAWjF6fH += j10;
                    x5PRUel.whjgU(sArr, iMax, i13 - iMax);
                    j5 = j9 + 1;
                    fArr = fArr;
                    j4 = j8 + j10;
                    c = c2;
                    i2 = i6;
                    i5 = i8;
                    i3 = 0;
                } catch (Throwable th) {
                    th = th;
                    int size4 = arrayList2.size();
                    int i16 = 0;
                    while (i16 < size4) {
                        Object obj3 = arrayList2.get(i16);
                        i16++;
                        ((SupportEzdzcv6_66d031) obj3).f6rOkeW();
                    }
                    x5PRUel.ul9uLJUM();
                    throw th;
                }
            }
            int i17 = i2;
            int i18 = -1;
            if (i5 != 0) {
                i18 = x5PRUel.ezDzCv6() ? i17 : -1;
                int size5 = arrayList2.size();
                int i19 = 0;
                while (i19 < size5) {
                    Object obj4 = arrayList2.get(i19);
                    i19++;
                    ((SupportEzdzcv6_66d031) obj4).f6rOkeW();
                }
                x5PRUel.ul9uLJUM();
                return i18;
            }
            if (!arrayList2.isEmpty()) {
                int size6 = arrayList2.size();
                int i20 = 0;
                do {
                    if (i20 < size6) {
                        obj = arrayList2.get(i20);
                        i20++;
                    }
                } while (((SupportEzdzcv6_66d031) obj).pCMOplmOO <= 0);
                size = arrayList2.size();
                i = 0;
                while (i < size) {
                    Object obj5 = arrayList2.get(i);
                    i++;
                    ((SupportEzdzcv6_66d031) obj5).f6rOkeW();
                }
                x5PRUel.ul9uLJUM();
                return i18;
            }
            i18 = 0;
            size = arrayList2.size();
            i = 0;
            while (i < size) {
                Object obj6 = arrayList2.get(i);
                i++;
                ((SupportEzdzcv6_66d031) obj6).f6rOkeW();
            }
            x5PRUel.ul9uLJUM();
            return i18;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void VjuiSz15(File file, File file2) throws IllegalAccessException, IOException, InvocationTargetException {
        byte[] bArr = new byte[16384];
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            while (true) {
                try {
                    int i = fileInputStream.read(bArr);
                    if (i == -1) {
                        fileOutputStream.close();
                        fileInputStream.close();
                        return;
                    }
                    fileOutputStream.write(bArr, 0, i);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        SupportCgcjahsiim_3c7454.c3kDDFvK3(fileOutputStream, th);
                        throw th2;
                    }
                }
                try {
                    throw th;
                } catch (Throwable th3) {
                    SupportCgcjahsiim_3c7454.c3kDDFvK3(fileInputStream, th);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    public static final void cleanupOldPreExports(File file, File file2) {
        if (file == null || !file.isDirectory()) {
            return;
        }
        String name = file2 != null ? file2.getName() : null;
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file3 : fileArrListFiles) {
            if (file3 != null && file3.isFile()) {
                String name2 = file3.getName();
                if (!SupportCgcjahsiim_3c7454.GNJJJSAf(name2, name) && ((SupportG6qht2s_f472d8.Zzys6L4(name2, "TsukiPreview_") && name2.endsWith(".mp4")) || ((SupportG6qht2s_f472d8.Zzys6L4(name2, "aud_pre_") && name2.endsWith(".m4a")) || (SupportG6qht2s_f472d8.Zzys6L4(name2, "mux_pre_") && name2.endsWith(".mp4"))))) {
                    file3.delete();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0166 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00de  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:69:0x0101  */
    /* JADX WARN: Code duplicated, block: B:72:0x011f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0131  */
    /* JADX WARN: Code duplicated, block: B:75:0x0133  */
    /* JADX WARN: Code duplicated, block: B:78:0x013a  */
    /* JADX WARN: Code duplicated, block: B:86:0x0159  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static LinkedHashMap gF9zmS4(Context context, ArrayList arrayList, long j) {
        Context context2;
        boolean z;
        boolean z2;
        long j2;
        LinkedHashMap linkedHashMap;
        Support_86d7ec b8ugugh7Ul9uLJUM;
        long j3;
        Support_86d7ec b8ugugh7;
        Support_86d7ec b8ugugh7Ul9uLJUM2;
        Long l;
        long jLongValue;
        boolean z3;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            SupportEquals_e51b68 kXPxCb4jI = (SupportEquals_e51b68) obj;
            String str = kXPxCb4jI.f6rOkeW;
            if (str != null) {
                Long l2 = (Long) map.get(str);
                long j4 = kXPxCb4jI.pCMOplmOO;
                if (l2 == null || j4 > l2.longValue()) {
                    map.put(str, Long.valueOf(j4));
                }
                if (kXPxCb4jI.HFMOOd6dn != null) {
                    map2.put(str, Boolean.TRUE);
                }
            }
        }
        long j5 = 0;
        if (Support_e7be89.UHRdfFZU > 1) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (Support_e7be89.c3kDDFvK3 <= 0 || jUptimeMillis - Support_e7be89.c3kDDFvK3 >= 500) {
                synchronized (Support_e7be89.VjuiSz15) {
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    if (Support_e7be89.c3kDDFvK3 <= 0 || jUptimeMillis2 - Support_e7be89.c3kDDFvK3 >= 500) {
                        context2 = context;
                        try {
                            Object systemService = context2.getSystemService("activity");
                            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                            if (activityManager != null) {
                                ActivityManager.MemoryInfo memoryInfo = Support_e7be89.GNJJJSAf;
                                activityManager.getMemoryInfo(memoryInfo);
                                long j6 = Support_e7be89.UHRdfFZU <= 1 ? 167772160L : 230686720L;
                                if (memoryInfo.lowMemory || memoryInfo.availMem - memoryInfo.threshold < j6) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else {
                                z = false;
                            }
                        } catch (Throwable unused) {
                        }
                        Support_e7be89.sJLpDVHI = z;
                        Support_e7be89.c3kDDFvK3 = jUptimeMillis2;
                        z2 = z;
                    } else {
                        context2 = context;
                        z2 = Support_e7be89.sJLpDVHI;
                    }
                }
            } else {
                z2 = Support_e7be89.sJLpDVHI;
                context2 = context;
            }
            if (!z2) {
                j2 = 33554432;
            }
            SupportUgssdblux_a627d9.ezDzCv6(context2);
            linkedHashMap = new LinkedHashMap();
            for (String str2 : map.keySet()) {
                if (!Thread.currentThread().isInterrupted()) {
                    throw new CancellationException("Pre-export audio cancelled");
                }
                b8ugugh7Ul9uLJUM = SupportUgssdblux_a627d9.ul9uLJUM(str2);
                if (b8ugugh7Ul9uLJUM == null) {
                    l = (Long) map.get(str2);
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = j5;
                    }
                    long j7 = (((((long) 48000) * jLongValue) / 1000) * 102) / 100;
                    if (SupportCgcjahsiim_3c7454.GNJJJSAf(map2.get(str2), Boolean.TRUE)) {
                        j3 = j5;
                        b8ugugh7 = b8ugugh7Ul9uLJUM;
                    } else {
                        j3 = j5;
                        b8ugugh7 = b8ugugh7Ul9uLJUM;
                        z3 = jLongValue > Math.max(30000L, j * 4);
                        if (z3 && jLongValue > j3 && j7 < j2) {
                            File fileWhjgU = SupportUgssdblux_a627d9.whjgU(str2);
                            if (fileWhjgU != null) {
                                SupportUgssdblux_a627d9.ul9uLJUM.remove(fileWhjgU.getName());
                            }
                            SupportUgssdblux_a627d9.l844Z(str2);
                            b8ugugh7Ul9uLJUM2 = SupportUgssdblux_a627d9.ul9uLJUM(str2);
                        }
                        linkedHashMap.put(str2, b8ugugh7Ul9uLJUM2);
                        j5 = j3;
                    }
                    if (z3) {
                    }
                    linkedHashMap.put(str2, b8ugugh7Ul9uLJUM2);
                    j5 = j3;
                } else {
                    j3 = j5;
                    b8ugugh7 = b8ugugh7Ul9uLJUM;
                }
                b8ugugh7Ul9uLJUM2 = b8ugugh7;
                linkedHashMap.put(str2, b8ugugh7Ul9uLJUM2);
                j5 = j3;
            }
            return linkedHashMap;
        }
        context2 = context;
        j2 = 8388608;
        SupportUgssdblux_a627d9.ezDzCv6(context2);
        linkedHashMap = new LinkedHashMap();
        while (r7.hasNext()) {
            if (!Thread.currentThread().isInterrupted()) {
                throw new CancellationException("Pre-export audio cancelled");
            }
            b8ugugh7Ul9uLJUM = SupportUgssdblux_a627d9.ul9uLJUM(str2);
            if (b8ugugh7Ul9uLJUM == null) {
                l = (Long) map.get(str2);
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = j5;
                }
                long j8 = (((((long) 48000) * jLongValue) / 1000) * 102) / 100;
                if (SupportCgcjahsiim_3c7454.GNJJJSAf(map2.get(str2), Boolean.TRUE)) {
                    j3 = j5;
                    b8ugugh7 = b8ugugh7Ul9uLJUM;
                    if (jLongValue > Math.max(30000L, j * 4)) {
                    }
                    if (z3) {
                    }
                    linkedHashMap.put(str2, b8ugugh7Ul9uLJUM2);
                    j5 = j3;
                } else {
                    j3 = j5;
                    b8ugugh7 = b8ugugh7Ul9uLJUM;
                }
                if (z3) {
                }
                linkedHashMap.put(str2, b8ugugh7Ul9uLJUM2);
                j5 = j3;
            } else {
                j3 = j5;
                b8ugugh7 = b8ugugh7Ul9uLJUM;
            }
            b8ugugh7Ul9uLJUM2 = b8ugugh7;
            linkedHashMap.put(str2, b8ugugh7Ul9uLJUM2);
            j5 = j3;
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x026c  */
    /* JADX WARN: Code duplicated, block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x01eb A[Catch: CancellationException -> 0x01e8, all -> 0x025e, TryCatch #6 {CancellationException -> 0x01e8, all -> 0x025e, blocks: (B:69:0x01d7, B:71:0x01dd, B:81:0x01fa, B:83:0x0200, B:86:0x020b, B:76:0x01eb, B:78:0x01f1, B:79:0x01f4), top: B:129:0x01d7 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01f1 A[Catch: CancellationException -> 0x01e8, all -> 0x025e, TryCatch #6 {CancellationException -> 0x01e8, all -> 0x025e, blocks: (B:69:0x01d7, B:71:0x01dd, B:81:0x01fa, B:83:0x0200, B:86:0x020b, B:76:0x01eb, B:78:0x01f1, B:79:0x01f4), top: B:129:0x01d7 }] */
    public static final void muxAudioForPreExport(Context context, SupportF6rokew_45c9ae cIEeezFy, long j, int i, int i2, int i3, File file) {
        File file2;
        String str;
        int i4;
        int i5;
        if (context == null || cIEeezFy == null || file == null || !file.isFile() || file.length() <= 0 || i2 <= 0 || i3 <= 0) {
            return;
        }
        String absolutePath = file.getAbsolutePath();
        ConcurrentHashMap concurrentHashMap = VjuiSz15;
        concurrentHashMap.remove(absolutePath);
        if (j <= 0) {
            concurrentHashMap.put(absolutePath, Boolean.FALSE);
            return;
        }
        ArrayList arrayListNypfFTf = SupportA05t2pmh_a7e81a.NypfFTf(cIEeezFy, j);
        if (arrayListNypfFTf == null || arrayListNypfFTf.isEmpty()) {
            concurrentHashMap.put(absolutePath, Boolean.FALSE);
            return;
        }
        long jMax = Math.max(0, i);
        long jMax2 = Math.max(1, i2);
        double dMax = Math.max(1, i3);
        long jMax3 = Math.max(0L, SupportCgcjahsiim_3c7454.KFWzVXZUa((jMax * 48000.0d) / dMax));
        long jMax4 = Math.max(1L, SupportCgcjahsiim_3c7454.KFWzVXZUa((jMax2 * 48000.0d) / dMax)) + jMax3;
        long[] jArr = {jMax3, jMax4, Math.max(SupportCgcjahsiim_3c7454.KFWzVXZUa((Math.max(0L, j) * 48000.0d) / 1000.0d), jMax4)};
        long j2 = jArr[0];
        long j3 = jArr[1];
        long j4 = jArr[2];
        ArrayList arrayList = new ArrayList(arrayListNypfFTf.size());
        int size = arrayListNypfFTf.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayListNypfFTf.get(i6);
            i6++;
            SupportEquals_e51b68 kXPxCb4jI = obj instanceof SupportEquals_e51b68 ? (SupportEquals_e51b68) obj : null;
            if (kXPxCb4jI != null) {
                String str2 = kXPxCb4jI.f6rOkeW;
                if (str2 == null || str2.length() == 0) {
                    i4 = size;
                    i5 = i6;
                } else {
                    long j5 = kXPxCb4jI.whjgU;
                    i4 = size;
                    i5 = i6;
                    long j6 = kXPxCb4jI.ezDzCv6;
                    long j7 = 48000;
                    long jMax5 = Math.max(0L, (j5 * j7) / 1000);
                    if (Math.min(j4, (j6 * j7) / 1000) > j2 && jMax5 < j3) {
                        arrayList.add(kXPxCb4jI);
                    }
                }
                size = i4;
                i6 = i5;
            }
        }
        if (arrayList.isEmpty()) {
            concurrentHashMap.put(absolutePath, Boolean.FALSE);
            return;
        }
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            parentFile = context.getCacheDir();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        File file3 = new File(parentFile, "aud_pre_" + jCurrentTimeMillis + ".m4a");
        File file4 = new File(parentFile, "mux_pre_" + jCurrentTimeMillis + ".mp4");
        double d = (double) i3;
        try {
            long jMax6 = Math.max(1L, SupportCgcjahsiim_3c7454.KFWzVXZUa((((double) i2) * 1000000.0d) / d));
            long jMax7 = Math.max(1L, jMax6 / 1000);
            long jMax8 = Math.max(1L, SupportCgcjahsiim_3c7454.KFWzVXZUa(1000000.0d / d));
            file2 = file3;
            try {
                int iUHRdfFZU = UHRdfFZU(arrayList, gF9zmS4(context, arrayList, jMax7), j4, j2, j3, file2);
                if (iUHRdfFZU == 0) {
                    concurrentHashMap.put(absolutePath, Boolean.FALSE);
                    file2.delete();
                    if (file4.exists()) {
                        file4.delete();
                        return;
                    }
                    return;
                }
                if (iUHRdfFZU != 1 || !file2.isFile() || file2.length() <= 0) {
                    concurrentHashMap.put(absolutePath, Boolean.TRUE);
                    file2.delete();
                    if (file4.exists()) {
                        file4.delete();
                        return;
                    }
                    return;
                }
                String absolutePath2 = file2.getAbsolutePath();
                String absolutePath3 = file4.getAbsolutePath();
                try {
                    boolean zCGCJaHsiIM = CGCJaHsiIM(absolutePath, absolutePath2, absolutePath3, jMax6, jMax8);
                    str = absolutePath;
                    if (zCGCJaHsiIM) {
                        try {
                            if (!file4.isFile() || file4.length() <= 0) {
                                if (file4.exists()) {
                                    file4.delete();
                                }
                                zCGCJaHsiIM = SupportAawjf6fh_461551.YjE2wtb2(str, absolutePath2, absolutePath3);
                            }
                        } catch (CancellationException e) {
                            e = e;
                        } catch (Throwable unused) {
                            concurrentHashMap.put(str, Boolean.TRUE);
                            file2.delete();
                            if (file4.exists()) {
                                file4.delete();
                                return;
                            }
                            return;
                        }
                    } else {
                        if (file4.exists()) {
                            file4.delete();
                        }
                        zCGCJaHsiIM = SupportAawjf6fh_461551.YjE2wtb2(str, absolutePath2, absolutePath3);
                    }
                    if (zCGCJaHsiIM && file4.isFile() && file4.length() > 0) {
                        concurrentHashMap.put(str, Boolean.valueOf(!GKq38MfC(file4, file)));
                        file2.delete();
                        if (file4.exists()) {
                            file4.delete();
                            return;
                        }
                        return;
                    }
                    concurrentHashMap.put(str, Boolean.TRUE);
                    file2.delete();
                    if (file4.exists()) {
                        file4.delete();
                        return;
                    }
                    return;
                } catch (CancellationException e2) {
                    e = e2;
                    str = absolutePath;
                } catch (Throwable unused2) {
                    str = absolutePath;
                }
            } catch (CancellationException e3) {
                e = e3;
                str = absolutePath;
            } catch (Throwable unused3) {
                str = absolutePath;
                concurrentHashMap.put(str, Boolean.TRUE);
                file2.delete();
                if (file4.exists()) {
                    file4.delete();
                    return;
                }
                return;
            }
        } catch (CancellationException e4) {
            e = e4;
            file2 = file3;
        } catch (Throwable unused4) {
            file2 = file3;
        }
        try {
            throw e;
        } catch (Throwable th) {
            concurrentHashMap.put(str, Boolean.TRUE);
            file2.delete();
            if (file4.exists()) {
                file4.delete();
            }
            throw th;
        }
    }

    public static final boolean resolveAudioDropped(String str, SupportF6rokew_45c9ae cIEeezFy, long j) {
        Boolean bool;
        if (str == null || (bool = (Boolean) VjuiSz15.remove(str)) == null) {
            return cIEeezFy != null && j > 0 && SupportA05t2pmh_a7e81a.wG8XtF(cIEeezFy, j);
        }
        return bool.booleanValue();
    }
}
