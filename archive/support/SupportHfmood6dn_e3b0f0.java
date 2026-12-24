package support;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.SystemClock;
import java.io.File;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class SupportHfmood6dn_e3b0f0 {
    public static final ConcurrentHashMap ADIKda;
    public static final AtomicInteger HFMOOd6dn;
    public static final SupportF6rokew_9139f4 UgSSdblux;
    public static volatile File f6rOkeW;
    public static final SupportAawjf6fh_69b418 l844Z;
    public static final AtomicBoolean pCMOplmOO;
    public static final ConcurrentHashMap whjgU = new ConcurrentHashMap();
    public static final ConcurrentHashMap.KeySetView ezDzCv6 = ConcurrentHashMap.newKeySet();
    public static final ExecutorService ul9uLJUM = Executors.newSingleThreadExecutor(new sQ0XsBTfx(8));

    static {
        SupportAawjf6fh_69b418 bw8tfppL844Z = Nah0nt.l844Z(null);
        l844Z = bw8tfppL844Z;
        UgSSdblux = new SupportF6rokew_9139f4(bw8tfppL844Z);
        HFMOOd6dn = new AtomicInteger(0);
        pCMOplmOO = new AtomicBoolean(false);
        ADIKda = new ConcurrentHashMap();
    }

    public static void HFMOOd6dn(File file) {
        Collection collectionValues = whjgU.values();
        collectionValues.getClass();
        HashSet hashSetI7GiwZz = BVWVeKmIb.i7GiwZz(collectionValues);
        File[] fileArrListFiles = file.listFiles(new VfysDNL(1));
        if (fileArrListFiles == null) {
            return;
        }
        long length = 0;
        for (File file2 : fileArrListFiles) {
            length += file2.length();
        }
        if (length <= 2147483648L) {
            return;
        }
        for (File file3 : vgE25n5N.vw9q9qHLp(fileArrListFiles, new H6eEapd(9))) {
            if (length <= 2147483648L) {
                return;
            }
            if (!hashSetI7GiwZz.contains(file3.getPath())) {
                length -= file3.length();
                file3.delete();
            }
        }
    }

    public static void UgSSdblux(int i, String str) {
        str.getClass();
        if (f6rOkeW == null || SupportA05t2pmh_43dce3.M2b6zB(str)) {
            return;
        }
        ConcurrentHashMap.KeySetView keySetView = ezDzCv6;
        if (keySetView.contains(str)) {
            return;
        }
        if (HFMOOd6dn.get() > 0) {
            ADIKda.put(str, Integer.valueOf(i));
        } else if (keySetView.add(str)) {
            ul9uLJUM.execute(new QBrEF(str, i, 1));
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 13681. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static int ezDzCv6(java.lang.String r46, p000.bUEUb2 r47, int r48, int r49, java.io.File r50) {
        /*
            Method dump skipped, instruction units count: 1368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: support.SupportHfmood6dn_e3b0f0.ezDzCv6(java.lang.String, bUEUb2, int, int, java.io.File):int");
    }

    public static void f6rOkeW(int i, String str) {
        Integer num;
        ezDzCv6.remove(str);
        Integer numValueOf = Integer.valueOf(i);
        ConcurrentHashMap concurrentHashMap = ADIKda;
        concurrentHashMap.put(str, numValueOf);
        if (HFMOOd6dn.get() != 0 || (num = (Integer) concurrentHashMap.remove(str)) == null) {
            return;
        }
        UgSSdblux(num.intValue(), str);
    }

    public static void l844Z(int i, boolean z) {
        YXHoPRu yXHoPRu = new YXHoPRu(i, z);
        SupportAawjf6fh_69b418 bw8tfpp = l844Z;
        if (NetworkCallback_011370.efpUr(bw8tfpp.getValue(), yXHoPRu)) {
            return;
        }
        bw8tfpp.AAWjF6fH(null, yXHoPRu);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x01ea A[Catch: all -> 0x00e2, TryCatch #2 {all -> 0x00e2, blocks: (B:22:0x00aa, B:23:0x00ba, B:26:0x00c4, B:28:0x00d9, B:34:0x00e6, B:36:0x00ea, B:41:0x0105, B:43:0x010b, B:72:0x0187, B:75:0x018d, B:77:0x0191, B:82:0x019d, B:83:0x01a1, B:85:0x01a9, B:97:0x01d1, B:104:0x01e1, B:113:0x0202, B:115:0x020a, B:117:0x0216, B:119:0x0222, B:121:0x0228, B:123:0x0230, B:147:0x029d, B:129:0x0247, B:133:0x0253, B:137:0x025c, B:139:0x0267, B:140:0x027b, B:142:0x0280, B:144:0x028e, B:145:0x0295, B:132:0x024b, B:107:0x01ea, B:111:0x01f8, B:91:0x01c3, B:94:0x01c9, B:90:0x01bd, B:71:0x0181, B:44:0x011b, B:46:0x0124, B:47:0x012f, B:49:0x0137, B:51:0x013f, B:53:0x014b, B:56:0x0153, B:64:0x0165, B:87:0x01b3, B:67:0x0171), top: B:273:0x00aa, inners: #7, #11 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:110:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:112:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:155:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:157:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:260:0x0489 A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:312:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:4:0x0009  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10, types: [int] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v9 */
    public static void ul9uLJUM(int i, String str) throws Throwable {
        File file;
        Object next;
        boolean z;
        long j;
        bUEUb2 bueub2;
        long j2;
        File parentFile;
        SupportEquals_80e020 yluyeVar;
        Object qTFpCLH;
        Object qTFpCLH2;
        String strAAWjF6fH;
        boolean z2;
        long j3;
        int i2;
        long jLongValue;
        long[] jArrEV98xC0;
        Object qTFpCLH3;
        Object qTFpCLH4;
        Float fValueOf;
        float fJ8bBm6Bc;
        long j4;
        int i3;
        long jMax;
        File file2 = f6rOkeW;
        int i4 = 6;
        if (file2 == null) {
            file = null;
        } else {
            File file3 = new File(str);
            if (file3.isFile()) {
                String str2 = str + "|" + file3.length() + "|" + file3.lastModified() + "|" + i;
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                byte[] bytes = str2.getBytes(ePEtAg9.f6rOkeW);
                bytes.getClass();
                byte[] bArrDigest = messageDigest.digest(bytes);
                bArrDigest.getClass();
                file = new File(file2, vgE25n5N.qKXwb9(bArrDigest, "", new rr7SV(i4), 30).concat(".mp4"));
            } else {
                file = null;
            }
        }
        if (file == null) {
            return;
        }
        SupportA05t2pmh_43dce3.qKXwb9(str, '/', str);
        if (file.isFile() && file.length() > 0) {
            file.setLastModified(System.currentTimeMillis());
            whjgU.put(str, file.getPath());
            return;
        }
        if (HFMOOd6dn.get() > 0) {
            f6rOkeW(i, str);
            return;
        }
        MediaExtractor mediaExtractor = new MediaExtractor();
        try {
            mediaExtractor.setDataSource(str);
            Iterator it = p54LN8d.rinpGNjq6(0, mediaExtractor.getTrackCount()).iterator();
            while (true) {
                vga4y9f vga4y9fVar = (vga4y9f) it;
                if (!vga4y9fVar.QVd7WzeM) {
                    next = null;
                    break;
                }
                next = vga4y9fVar.next();
                String string = mediaExtractor.getTrackFormat(((Number) next).intValue()).getString("mime");
                if (string != null && string.startsWith("video/")) {
                    break;
                }
            }
            Integer num = (Integer) next;
            try {
                if (num != null) {
                    int iIntValue = num.intValue();
                    MediaFormat trackFormat = mediaExtractor.getTrackFormat(iIntValue);
                    trackFormat.getClass();
                    String string2 = trackFormat.getString("mime");
                    if (string2 == null) {
                        try {
                            mediaExtractor.release();
                        } catch (Throwable unused) {
                        }
                        z = true;
                    } else {
                        DF1fcU dF1fcUL844Z = JdticLK5.l844Z(str);
                        if (dF1fcUL844Z != null) {
                            long[] jArr = dF1fcUL844Z.whjgU;
                            j3 = 0;
                            i2 = dF1fcUL844Z.f6rOkeW;
                            jLongValue = dF1fcUL844Z.ezDzCv6;
                            z = true;
                            jArrEV98xC0 = jArr;
                        } else {
                            j3 = 0;
                            z = true;
                            if (DL0F56nYJ.f6rOkeW(string2)) {
                                mediaExtractor.selectTrack(iIntValue);
                                ArrayList arrayList = new ArrayList();
                                i2 = 0;
                                jLongValue = 0;
                                while (true) {
                                    long sampleTime = mediaExtractor.getSampleTime();
                                    if (sampleTime < 0) {
                                        z = z;
                                        break;
                                    }
                                    if ((mediaExtractor.getSampleFlags() & 1) != 0) {
                                        arrayList.add(Long.valueOf(sampleTime));
                                    }
                                    i2++;
                                    if (sampleTime > jLongValue) {
                                        jLongValue = sampleTime;
                                    }
                                    if (!mediaExtractor.advance()) {
                                        break;
                                    } else {
                                        z = z;
                                    }
                                }
                                if (i2 == 0) {
                                    try {
                                        mediaExtractor.release();
                                    } catch (Throwable unused2) {
                                    }
                                } else {
                                    jArrEV98xC0 = BVWVeKmIb.eV98xC0(arrayList);
                                }
                            } else {
                                z = true;
                                i2 = 0;
                                jLongValue = 0;
                                jArrEV98xC0 = null;
                            }
                        }
                        try {
                            qTFpCLH3 = Long.valueOf(trackFormat.getLong("durationUs"));
                            j = 1;
                        } catch (Throwable th) {
                            j = 1;
                            qTFpCLH3 = new SupportEquals_de7c31(th);
                        }
                        if (qTFpCLH3 instanceof SupportEquals_de7c31) {
                            qTFpCLH3 = null;
                        }
                        Long l = (Long) qTFpCLH3;
                        if (l != null) {
                            if (l.longValue() <= j3) {
                                l = null;
                            }
                            if (l != null) {
                                jLongValue = l.longValue();
                            }
                        }
                        long j5 = jLongValue;
                        Integer numJ8bBm6Bc = lEaEuxc.j8bBm6Bc(trackFormat, "frame-rate");
                        if (numJ8bBm6Bc != null) {
                            fValueOf = Float.valueOf(numJ8bBm6Bc.intValue());
                        } else {
                            try {
                                qTFpCLH4 = Float.valueOf(trackFormat.getFloat("frame-rate"));
                            } catch (Throwable th2) {
                                qTFpCLH4 = new SupportEquals_de7c31(th2);
                            }
                            if (qTFpCLH4 instanceof SupportEquals_de7c31) {
                                qTFpCLH4 = null;
                            }
                            fValueOf = (Float) qTFpCLH4;
                        }
                        if (fValueOf != null) {
                            float fFloatValue = fValueOf.floatValue();
                            if (1.0f > fFloatValue || fFloatValue > 240.0f) {
                                fValueOf = null;
                            }
                            if (fValueOf != null) {
                                fJ8bBm6Bc = fValueOf.floatValue();
                            } else if (i2 > 0) {
                                float f = i2 * 1000000.0f;
                                if (j5 < j) {
                                    j4 = j;
                                } else {
                                    j4 = j5;
                                }
                                fJ8bBm6Bc = p54LN8d.j8bBm6Bc(f / j4, 1.0f, 240.0f);
                            } else {
                                fJ8bBm6Bc = 30.0f;
                            }
                        } else if (i2 > 0) {
                            float f2 = i2 * 1000000.0f;
                            if (j5 < j) {
                                j4 = j;
                            } else {
                                j4 = j5;
                            }
                            fJ8bBm6Bc = p54LN8d.j8bBm6Bc(f2 / j4, 1.0f, 240.0f);
                        } else {
                            fJ8bBm6Bc = 30.0f;
                        }
                        float f3 = fJ8bBm6Bc;
                        Integer numJ8bBm6Bc2 = lEaEuxc.j8bBm6Bc(trackFormat, "width");
                        if (numJ8bBm6Bc2 != null) {
                            int iIntValue2 = numJ8bBm6Bc2.intValue();
                            Integer numJ8bBm6Bc3 = lEaEuxc.j8bBm6Bc(trackFormat, "height");
                            if (numJ8bBm6Bc3 != null) {
                                int iIntValue3 = numJ8bBm6Bc3.intValue();
                                Integer numJ8bBm6Bc4 = lEaEuxc.j8bBm6Bc(trackFormat, "rotation-degrees");
                                int iIntValue4 = (((numJ8bBm6Bc4 != null ? numJ8bBm6Bc4.intValue() : 0) % 360) + 360) % 360;
                                if (jArrEV98xC0 == null) {
                                    i3 = iIntValue;
                                    jMax = -1;
                                } else if (jArrEV98xC0.length != 0) {
                                    if (jArrEV98xC0.length != 0) {
                                        jArrEV98xC0 = Arrays.copyOf(jArrEV98xC0, jArrEV98xC0.length);
                                        vgE25n5N.ZcicS(jArrEV98xC0);
                                    }
                                    long j6 = jArrEV98xC0[0];
                                    if (j6 >= j3) {
                                        j3 = j6;
                                    }
                                    int length = jArrEV98xC0.length;
                                    long jMax2 = j3;
                                    for (?? r14 = z; r14 < length; r14++) {
                                        jMax2 = Math.max(jMax2, jArrEV98xC0[r14] - jArrEV98xC0[r14 - 1]);
                                        iIntValue = iIntValue;
                                    }
                                    i3 = iIntValue;
                                    if (jArrEV98xC0.length == 0) {
                                        throw new NoSuchElementException("Array is empty.");
                                    }
                                    jMax = Math.max(jMax2, j5 - jArrEV98xC0[jArrEV98xC0.length - 1]);
                                } else if (j5 < j3) {
                                    jMax = j3;
                                    i3 = iIntValue;
                                } else {
                                    i3 = iIntValue;
                                    jMax = j5;
                                }
                                bUEUb2 bueub3 = new bUEUb2(string2, iIntValue2, iIntValue3, f3, j5, iIntValue4, trackFormat, i3, jMax);
                                try {
                                    mediaExtractor.release();
                                } catch (Throwable unused3) {
                                }
                                bueub2 = bueub3;
                            }
                        }
                        if (bueub2 == null) {
                            return;
                        }
                        List list = DL0F56nYJ.f6rOkeW;
                        boolean zF6rOkeW = DL0F56nYJ.f6rOkeW(bueub2.f6rOkeW);
                        long j7 = bueub2.ADIKda;
                        j2 = bueub2.l844Z;
                        if (j <= j2 || j2 >= 300000001) {
                        }
                        if ((zF6rOkeW && j7 <= 2000000) || (parentFile = file.getParentFile()) == null) {
                            return;
                        }
                        int i5 = bueub2.whjgU;
                        int i6 = bueub2.ezDzCv6;
                        int iMax = Math.max(i5, i6);
                        if (i <= 0 || iMax <= i) {
                            int i7 = i5 & (-2);
                            if (i7 < 2) {
                                i7 = 2;
                            }
                            int i8 = i6 & (-2);
                            yluyeVar = new SupportEquals_80e020(Integer.valueOf(i7), Integer.valueOf(i8 >= 2 ? i8 : 2));
                        } else {
                            double d = ((double) i) / ((double) iMax);
                            int iRound = ((int) Math.round(((double) i5) * d)) & (-2);
                            if (iRound < 2) {
                                iRound = 2;
                            }
                            Integer numValueOf = Integer.valueOf(iRound);
                            int iRound2 = ((int) Math.round(((double) i6) * d)) & (-2);
                            yluyeVar = new SupportEquals_80e020(numValueOf, Integer.valueOf(iRound2 >= 2 ? iRound2 : 2));
                        }
                        int iIntValue5 = ((Number) yluyeVar.ADIKda).intValue();
                        int iIntValue6 = ((Number) yluyeVar.AAWjF6fH).intValue();
                        String str3 = bueub2.f6rOkeW;
                        try {
                            qTFpCLH = Integer.valueOf(bueub2.HFMOOd6dn.getInteger("color-transfer"));
                        } catch (Throwable th3) {
                            qTFpCLH = new SupportEquals_de7c31(th3);
                        }
                        if (qTFpCLH instanceof SupportEquals_de7c31) {
                            qTFpCLH = null;
                        }
                        Integer num2 = (Integer) qTFpCLH;
                        if ((num2 != null && num2.intValue() == 6) || (num2 != null && num2.intValue() == 7)) {
                            strAAWjF6fH = "HDR source";
                        } else {
                            int i9 = bueub2.UgSSdblux;
                            if (i9 % 90 != 0) {
                                strAAWjF6fH = lwH0w.pCMOplmOO(i9, "rotation ");
                            } else {
                                try {
                                    MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
                                    codecInfos.getClass();
                                    int length2 = codecInfos.length;
                                    int i10 = 0;
                                    loop1: while (true) {
                                        if (i10 >= length2) {
                                            z2 = false;
                                            break;
                                        }
                                        MediaCodecInfo mediaCodecInfo = codecInfos[i10];
                                        if (!mediaCodecInfo.isEncoder()) {
                                            String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                                            supportedTypes.getClass();
                                            int length3 = supportedTypes.length;
                                            int i11 = 0;
                                            while (i11 < length3) {
                                                if (T2AXuk0.HyZdy(supportedTypes[i11], str3, z)) {
                                                    z2 = true;
                                                    break loop1;
                                                } else {
                                                    i11++;
                                                    z = true;
                                                }
                                            }
                                        }
                                        i10++;
                                        z = true;
                                    }
                                    qTFpCLH2 = Boolean.valueOf(z2);
                                } catch (Throwable th4) {
                                    qTFpCLH2 = new SupportEquals_de7c31(th4);
                                }
                                Object obj = Boolean.FALSE;
                                if (qTFpCLH2 instanceof SupportEquals_de7c31) {
                                    qTFpCLH2 = obj;
                                }
                                if (((Boolean) qTFpCLH2).booleanValue()) {
                                    SPynTFN sPynTFNRGxYDgGQl = lEaEuxc.rGxYDgGQl(bueub2, iIntValue5, iIntValue6);
                                    if (sPynTFNRGxYDgGQl == null) {
                                        strAAWjF6fH = lwH0w.AAWjF6fH("no hardware encoder for ", iIntValue5, "x", iIntValue6);
                                    } else {
                                        long j8 = (((long) sPynTFNRGxYDgGQl.ezDzCv6) * bueub2.l844Z) / 8000000;
                                        parentFile.mkdirs();
                                        strAAWjF6fH = parentFile.getUsableSpace() < (j8 * 2) + 209715200 ? "not enough free space" : null;
                                    }
                                } else {
                                    strAAWjF6fH = "no decoder for ".concat(str3);
                                }
                            }
                        }
                        if (strAAWjF6fH != null) {
                            return;
                        }
                        String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(bueub2.ul9uLJUM)}, 1));
                        SystemClock.uptimeMillis();
                        AtomicBoolean atomicBoolean = pCMOplmOO;
                        atomicBoolean.set(true);
                        try {
                            AtomicInteger atomicInteger = HFMOOd6dn;
                            if (atomicInteger.get() > 0) {
                                try {
                                    f6rOkeW(i, str);
                                    atomicBoolean.set(false);
                                    l844Z.ADIKda(null);
                                    return;
                                } catch (Throwable th5) {
                                    th = th5;
                                    pCMOplmOO.set(false);
                                    l844Z.ADIKda(null);
                                    throw th;
                                }
                            }
                            SupportUgssdblux_cdbc66 gybog = SupportUgssdblux_cdbc66.f6rOkeW;
                            l844Z(0, SupportUgssdblux_cdbc66.ul9uLJUM);
                            int iEzDzCv6 = ezDzCv6(str, bueub2, iIntValue5, iIntValue6, file);
                            atomicBoolean.set(false);
                            l844Z.ADIKda(null);
                            if (iEzDzCv6 <= 0) {
                                if (atomicInteger.get() > 0) {
                                    f6rOkeW(i, str);
                                    return;
                                }
                                return;
                            } else {
                                file.length();
                                SystemClock.uptimeMillis();
                                try {
                                    HFMOOd6dn(parentFile);
                                    return;
                                } catch (Throwable unused4) {
                                    return;
                                }
                            }
                        } catch (Throwable th6) {
                            th = th6;
                        }
                    }
                    bueub2 = null;
                    j = 1;
                    if (bueub2 == null) {
                        return;
                    }
                    List list2 = DL0F56nYJ.f6rOkeW;
                    boolean zF6rOkeW2 = DL0F56nYJ.f6rOkeW(bueub2.f6rOkeW);
                    long j9 = bueub2.ADIKda;
                    j2 = bueub2.l844Z;
                    if (j <= j2) {
                    }
                }
                z = true;
                j = 1;
                mediaExtractor.release();
            } catch (Throwable unused5) {
            }
            bueub2 = null;
            if (bueub2 == null) {
                return;
            }
            List list3 = DL0F56nYJ.f6rOkeW;
            boolean zF6rOkeW3 = DL0F56nYJ.f6rOkeW(bueub2.f6rOkeW);
            long j10 = bueub2.ADIKda;
            j2 = bueub2.l844Z;
            if (j <= j2) {
            }
        } catch (Throwable th7) {
            try {
                mediaExtractor.release();
            } catch (Throwable unused6) {
            }
            throw th7;
        }
    }

    public static GQLkfXa whjgU() {
        HFMOOd6dn.incrementAndGet();
        long jUptimeMillis = SystemClock.uptimeMillis() + 2000;
        while (pCMOplmOO.get() && SystemClock.uptimeMillis() < jUptimeMillis) {
            try {
                Thread.sleep(10L);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        return new GQLkfXa();
    }
}
