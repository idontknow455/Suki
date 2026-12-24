package support;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.text.Editable;
import android.text.Selection;
import com.google.mediapipe.framework.AssetCacheDbHelper;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class SupportLjzdktair_ea712e implements cIa0MIvb, LZfHUBot, uv2HvE, pb3dsSK, VNma8S, qrBxFI, XGjaVQZv {
    public final /* synthetic */ int ADIKda;
    public static final SupportLjzdktair_ea712e AAWjF6fH = new SupportLjzdktair_ea712e(0);
    public static final SupportLjzdktair_ea712e QVd7WzeM = new SupportLjzdktair_ea712e(1);
    public static final SupportLjzdktair_ea712e ETXmI = new SupportLjzdktair_ea712e(2);
    public static final SupportLjzdktair_ea712e yzolvGg = new SupportLjzdktair_ea712e(3);
    public static final SupportLjzdktair_ea712e LyrUgTu = new SupportLjzdktair_ea712e(4);
    public static final SupportLjzdktair_ea712e wZgCypW = new SupportLjzdktair_ea712e(5);
    public static final SupportLjzdktair_ea712e K9OlLG = new SupportLjzdktair_ea712e(6);
    public static final SupportLjzdktair_ea712e VqSO4Lt = new SupportLjzdktair_ea712e(7);
    public static final SupportLjzdktair_ea712e qLct9R1Ik = new SupportLjzdktair_ea712e(8);
    public static final SupportLjzdktair_ea712e rj2oTU = new SupportLjzdktair_ea712e(9);

    public /* synthetic */ SupportLjzdktair_ea712e(int i) {
        this.ADIKda = i;
    }

    public static boolean LjzdkTaiR(mw99yA1 mw99ya1, Editable editable, int i, int i2, boolean z) {
        int iMin;
        if (editable != null && i >= 0 && i2 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z) {
                    int iMax = Math.max(i, 0);
                    int length = editable.length();
                    if (selectionStart >= 0 && length >= selectionStart && iMax >= 0) {
                        loop0: while (true) {
                            boolean z2 = false;
                            while (true) {
                                if (iMax == 0) {
                                    break loop0;
                                }
                                selectionStart--;
                                if (selectionStart < 0) {
                                    if (!z2) {
                                        selectionStart = 0;
                                        break loop0;
                                    }
                                    break loop0;
                                }
                                char cCharAt = editable.charAt(selectionStart);
                                if (z2) {
                                    if (Character.isHighSurrogate(cCharAt)) {
                                        iMax--;
                                    }
                                } else if (!Character.isSurrogate(cCharAt)) {
                                    iMax--;
                                } else if (!Character.isHighSurrogate(cCharAt)) {
                                    z2 = true;
                                }
                                selectionStart = -1;
                                break loop0;
                            }
                        }
                    }
                    selectionStart = -1;
                    break loop0;
                    int iMax2 = Math.max(i2, 0);
                    iMin = editable.length();
                    if (selectionEnd >= 0 && iMin >= selectionEnd && iMax2 >= 0) {
                        loop2: while (true) {
                            boolean z3 = false;
                            while (true) {
                                if (iMax2 != 0) {
                                    if (selectionEnd >= iMin) {
                                        if (!z3) {
                                            break loop2;
                                        }
                                        break loop2;
                                    }
                                    char cCharAt2 = editable.charAt(selectionEnd);
                                    if (z3) {
                                        if (Character.isLowSurrogate(cCharAt2)) {
                                            iMax2--;
                                            selectionEnd++;
                                        }
                                    } else if (!Character.isSurrogate(cCharAt2)) {
                                        iMax2--;
                                        selectionEnd++;
                                    } else if (!Character.isLowSurrogate(cCharAt2)) {
                                        selectionEnd++;
                                        z3 = true;
                                    }
                                    iMin = -1;
                                    break loop2;
                                }
                                iMin = selectionEnd;
                                break loop2;
                            }
                        }
                    }
                    iMin = -1;
                    break loop2;
                    if (selectionStart != -1 && iMin != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i, 0);
                    iMin = Math.min(selectionEnd + i2, editable.length());
                }
                eneUEb2z9[] eneueb2z9Arr = (eneUEb2z9[]) editable.getSpans(selectionStart, iMin, eneUEb2z9.class);
                if (eneueb2z9Arr != null && eneueb2z9Arr.length > 0) {
                    for (eneUEb2z9 eneueb2z9 : eneueb2z9Arr) {
                        int spanStart = editable.getSpanStart(eneueb2z9);
                        int spanEnd = editable.getSpanEnd(eneueb2z9);
                        selectionStart = Math.min(spanStart, selectionStart);
                        iMin = Math.max(spanEnd, iMin);
                    }
                    int iMax3 = Math.max(selectionStart, 0);
                    int iMin2 = Math.min(iMin, editable.length());
                    mw99ya1.beginBatchEdit();
                    editable.delete(iMax3, iMin2);
                    mw99ya1.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public static SupportValueof_0921ec LyrUgTu(String str) {
        Object next;
        str.getClass();
        OymPr oymPr = SupportValueof_0921ec.wZgCypW;
        oymPr.getClass();
        BKDHLJ bkdhlj = new BKDHLJ(oymPr);
        do {
            if (!bkdhlj.hasNext()) {
                next = null;
                break;
            }
            next = bkdhlj.next();
        } while (!((SupportValueof_0921ec) next).ADIKda.equals(str));
        SupportValueof_0921ec grZwg = (SupportValueof_0921ec) next;
        return grZwg == null ? SupportValueof_0921ec.yzolvGg : grZwg;
    }

    public static void Nz1TwXGk(File file, oc864eBag oc864ebag, qojzka qojzkaVar, Hgara hgara, Support_7dc2da oeH2scV0n) throws NoSuchAlgorithmException {
        byte[] bArrRDKpR1 = rDKpR1(oc864ebag, oeH2scV0n);
        File file2 = new File(file.getParentFile(), file.getName() + "." + UUID.randomUUID() + ".tmp");
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file2), 8192));
            try {
                dataOutputStream.writeInt(1262899799);
                dataOutputStream.writeInt(1);
                dataOutputStream.writeInt(hgara.f6rOkeW());
                dataOutputStream.writeInt(qojzkaVar.f6rOkeW.size());
                dataOutputStream.write(bArrRDKpR1);
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                byte[] bytes = qojzkaVar.f6rOkeW().getBytes(ePEtAg9.f6rOkeW);
                bytes.getClass();
                dataOutputStream.write(messageDigest.digest(bytes));
                int iF6rOkeW = hgara.f6rOkeW();
                for (int i = 0; i < iF6rOkeW; i++) {
                    if (i % 4096 == 0) {
                        oeH2scV0n.f6rOkeW();
                    }
                    int i2 = i * 4;
                    dataOutputStream.write(hgara.f6rOkeW, i2, 4);
                    for (int i3 = 0; i3 < 4; i3++) {
                        dataOutputStream.writeFloat(hgara.whjgU[i2 + i3]);
                    }
                }
                dataOutputStream.close();
                oeH2scV0n.f6rOkeW();
                try {
                    Files.move(file2.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
                } catch (AtomicMoveNotSupportedException unused) {
                    Files.move(file2.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING);
                }
                file2.delete();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    SupportA05t2pmh_bd99de.DeqBrqJkz(dataOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            file2.delete();
            throw th3;
        }
    }

    public static String O6GpiiET(hdYbi hdybi) {
        if (hdYbi.yzolvGg.contains(hdybi)) {
            return "kfPos*";
        }
        if (hdYbi.LyrUgTu.contains(hdybi)) {
            return "kfRot*";
        }
        return null;
    }

    public static final float QVd7WzeM(float f, float[] fArr, float[] fArr2) {
        float f2;
        float f3;
        float f4;
        float f5;
        float fAbs = Math.abs(f);
        float fSignum = Math.signum(f);
        int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
        if (iBinarySearch >= 0) {
            return fSignum * fArr2[iBinarySearch];
        }
        int i = -(iBinarySearch + 1);
        int i2 = i - 1;
        if (i2 >= fArr.length - 1) {
            float f6 = fArr[fArr.length - 1];
            float f7 = fArr2[fArr.length - 1];
            if (f6 == 0.0f) {
                return 0.0f;
            }
            return (f7 / f6) * f;
        }
        if (i2 == -1) {
            float f8 = fArr[0];
            f4 = fArr2[0];
            f5 = f8;
            f3 = 0.0f;
            f2 = 0.0f;
        } else {
            float f9 = fArr[i2];
            float f10 = fArr[i];
            f2 = fArr2[i2];
            f3 = f9;
            f4 = fArr2[i];
            f5 = f10;
        }
        return (((f4 - f2) * Math.max(0.0f, Math.min(1.0f, f3 == f5 ? 0.0f : (fAbs - f3) / (f5 - f3)))) + f2) * fSignum;
    }

    public static long VqSO4Lt() {
        return SupportAawjf6fh_e30dd9.ETXmI;
    }

    public static qojzka YjE2wtb2(String str) {
        str.getClass();
        File file = new File(str);
        long length = file.length();
        Integer num = null;
        if (1 > length || length >= 131073) {
            NetworkCallback_dd8298.wZgCypW("Failed requirement.");
            return null;
        }
        SupportAawjf6fh_b1c1dc gs0LuPN = new SupportAawjf6fh_b1c1dc(GQ54eJClC.RB9Whqf(file));
        int i = 1;
        if (gs0LuPN.ul9uLJUM(AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION) != 1) {
            NetworkCallback_dd8298.wZgCypW("Failed requirement.");
            return null;
        }
        owCtUf owctufL844Z = gs0LuPN.l844Z("bones");
        ArrayList arrayList = owctufL844Z.f6rOkeW;
        if (arrayList.size() > 128) {
            NetworkCallback_dd8298.wZgCypW("Failed requirement.");
            return null;
        }
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            SupportAawjf6fh_b1c1dc gs0LuPNUl9uLJUM = owctufL844Z.ul9uLJUM(i3);
            owCtUf owctufL844Z2 = gs0LuPNUl9uLJUM.l844Z("head");
            if (owctufL844Z2.f6rOkeW.size() != 3) {
                NetworkCallback_dd8298.wZgCypW("Failed requirement.");
                return null;
            }
            String strPCMOplmOO = gs0LuPNUl9uLJUM.pCMOplmOO("key");
            String strPCMOplmOO2 = gs0LuPNUl9uLJUM.pCMOplmOO("name");
            String strRj2oTU = gs0LuPNUl9uLJUM.rj2oTU("parent", "");
            if (strRj2oTU.length() == 0) {
                strRj2oTU = null;
            }
            arrayList2.add(new nQ7HfUn(strPCMOplmOO, strPCMOplmOO2, strRj2oTU, new H2ruV((float) owctufL844Z2.whjgU(i2), (float) owctufL844Z2.whjgU(i), (float) owctufL844Z2.whjgU(2))));
            i3++;
            i = i;
            size = size;
            i2 = 0;
        }
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(Integer.parseInt(((nQ7HfUn) it.next()).f6rOkeW));
            loop1: while (true) {
                num = numValueOf;
                do {
                    if (!it.hasNext()) {
                        break loop1;
                    }
                    numValueOf = Integer.valueOf(Integer.parseInt(((nQ7HfUn) it.next()).f6rOkeW));
                } while (num.compareTo(numValueOf) >= 0);
            }
        }
        return new qojzka(arrayList2, gs0LuPN.yzolvGg((num != null ? num.intValue() : -1) + 1, "nextKey"));
    }

    public static a2pIG8rM efpUr(String str) {
        ArrayList arrayList = new ArrayList(3);
        for (int i = 0; i < 3; i++) {
            String strAAWjF6fH = x81uH1X.AAWjF6fH("color.", "rgb".charAt(i));
            if (SupportA05t2pmh_43dce3.M2b6zB(str) || SupportA05t2pmh_43dce3.EdgpIq(str, ':') || SupportA05t2pmh_43dce3.M2b6zB(strAAWjF6fH) || SupportA05t2pmh_43dce3.EdgpIq(strAAWjF6fH, ':')) {
                NetworkCallback_dd8298.wZgCypW("Failed requirement.");
                return null;
            }
            arrayList.add("light:" + str + ":" + strAAWjF6fH);
        }
        return new a2pIG8rM(arrayList);
    }

    public static final void lfEweIeJ(ByteBuffer byteBuffer, MessageDigest messageDigest, int i) {
        if (byteBuffer.remaining() < 4) {
            messageDigest.update(byteBuffer.array(), 0, byteBuffer.position());
            byteBuffer.clear();
        }
        byteBuffer.putInt(i);
    }

    public static float nccOKIk2y(float f, float f2, int i) {
        float f3 = ((f / 60.0f) + i) % 6.0f;
        return 1.0f - (Math.max(0.0f, Math.min(f3, Math.min(4.0f - f3, 1.0f))) * (f2 * 1.0f));
    }

    public static long qLct9R1Ik() {
        return SupportAawjf6fh_e30dd9.l844Z;
    }

    public static byte[] rDKpR1(oc864eBag oc864ebag, Support_7dc2da oeH2scV0n) throws NoSuchAlgorithmException {
        oc864ebag.getClass();
        oeH2scV0n.getClass();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(12288).order(ByteOrder.LITTLE_ENDIAN);
        ArrayList arrayList = oc864ebag.f6rOkeW;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            int i3 = i + 1;
            if (i < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            bLo1z0 blo1z0 = (bLo1z0) obj;
            if (i % 4096 == 0) {
                oeH2scV0n.f6rOkeW();
            }
            H2ruV h2ruV = blo1z0.f6rOkeW;
            lfEweIeJ(byteBufferOrder, messageDigest, Float.floatToIntBits(h2ruV.f6rOkeW));
            lfEweIeJ(byteBufferOrder, messageDigest, Float.floatToIntBits(h2ruV.whjgU));
            lfEweIeJ(byteBufferOrder, messageDigest, Float.floatToIntBits(h2ruV.ezDzCv6));
            i = i3;
        }
        int[] iArr = oc864ebag.whjgU;
        int length = iArr.length;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            int i6 = iArr[i4];
            int i7 = i5 + 1;
            if (i5 % 12288 == 0) {
                oeH2scV0n.f6rOkeW();
            }
            lfEweIeJ(byteBufferOrder, messageDigest, i6);
            i4++;
            i5 = i7;
        }
        messageDigest.update(byteBufferOrder.array(), 0, byteBufferOrder.position());
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        return bArrDigest;
    }

    public static List rGxYDgGQl(String str) {
        str.getClass();
        if (str.equals("kfPos*")) {
            return hdYbi.yzolvGg;
        }
        if (str.equals("kfRot*")) {
            return hdYbi.LyrUgTu;
        }
        return null;
    }

    public static List rj2oTU(String str) {
        str.getClass();
        List listRGxYDgGQl = rGxYDgGQl(str);
        if (listRGxYDgGQl == null) {
            ArrayList arrayListEdgpIq = QJYaQJypl.EdgpIq(str);
            return arrayListEdgpIq == null ? SupportA05t2pmh_8603db.IexGxNR(str) : arrayListEdgpIq;
        }
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(listRGxYDgGQl, 10));
        Iterator it = listRGxYDgGQl.iterator();
        while (it.hasNext()) {
            arrayList.add(((hdYbi) it.next()).ADIKda);
        }
        return arrayList;
    }

    public static long u7AVZt5(float f, float f2) {
        int i = SupportAawjf6fh_e30dd9.LyrUgTu;
        w6CpRf w6cprf = JUCKfGo.l844Z;
        if (0.0f > f || f > 360.0f || 0.0f > f2 || f2 > 1.0f) {
            Wk35dzA.f6rOkeW("HSV (" + f + ", " + f2 + ", 1.0) must be in range (0..360, 0..1, 0..1)");
        }
        return SupportA05t2pmh_da8547.f6rOkeW(nccOKIk2y(f, f2, 5), nccOKIk2y(f, f2, 3), nccOKIk2y(f, f2, 1), 1.0f, w6cprf);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000c  */
    public static String v1apS(String str) {
        String strSubstring;
        int iRinpGNjq6;
        String strVqSO4Lt;
        Object next;
        str.getClass();
        if (str.startsWith("pin:") && (T2AXuk0.BeCsUfuE(str, ":pos.x", false) || T2AXuk0.BeCsUfuE(str, ":pos.y", false))) {
            String strSubstring2 = (str.startsWith("pin:") && (iRinpGNjq6 = SupportA05t2pmh_43dce3.rinpGNjq6((strSubstring = str.substring(4)), ':', 0, false, 6)) > 0) ? strSubstring.substring(0, iRinpGNjq6) : null;
            if (strSubstring2 == null) {
                strVqSO4Lt = null;
            } else {
                strVqSO4Lt = H6OWkXZ5h.VqSO4Lt("pin:", strSubstring2, ":pos");
            }
        } else {
            strVqSO4Lt = null;
        }
        if (strVqSO4Lt != null) {
            return strVqSO4Lt;
        }
        String strNrZbcH = SupportA05t2pmh_43dce3.NrZbcH(str, '.', "");
        List listEdgpIq = QJYaQJypl.EdgpIq(strNrZbcH);
        if (listEdgpIq == null) {
            listEdgpIq = iSrlW8ZYG.ADIKda;
        }
        if (!listEdgpIq.contains(str)) {
            strNrZbcH = null;
        }
        if (strNrZbcH != null) {
            return strNrZbcH;
        }
        OymPr oymPr = hdYbi.wG8XtF;
        oymPr.getClass();
        BKDHLJ bkdhlj = new BKDHLJ(oymPr);
        do {
            if (!bkdhlj.hasNext()) {
                next = null;
                break;
            }
            next = bkdhlj.next();
        } while (!((hdYbi) next).ADIKda.equals(str));
        hdYbi hdybi = (hdYbi) next;
        if (hdybi == null) {
            return null;
        }
        return O6GpiiET(hdybi);
    }

    public static Hgara wDcZsq(File file, oc864eBag oc864ebag, qojzka qojzkaVar, Support_7dc2da oeH2scV0n) {
        oc864ebag.getClass();
        List list = qojzkaVar.f6rOkeW;
        oeH2scV0n.getClass();
        long length = file.length();
        ArrayList arrayList = oc864ebag.f6rOkeW;
        if (length == (((long) arrayList.size()) * 20) + 80) {
            try {
                DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(file), 8192));
                try {
                    if (dataInputStream.readInt() == 1262899799 && dataInputStream.readInt() == 1 && dataInputStream.readInt() == arrayList.size() && dataInputStream.readInt() == list.size()) {
                        byte[] bArr = new byte[32];
                        dataInputStream.readFully(bArr);
                        byte[] bArr2 = new byte[32];
                        dataInputStream.readFully(bArr2);
                        if (Arrays.equals(bArr, rDKpR1(oc864ebag, oeH2scV0n))) {
                            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                            byte[] bytes = qojzkaVar.f6rOkeW().getBytes(ePEtAg9.f6rOkeW);
                            bytes.getClass();
                            if (Arrays.equals(bArr2, messageDigest.digest(bytes))) {
                                Hgara hgara = new Hgara(new byte[arrayList.size() * 4], new float[arrayList.size() * 4]);
                                int iF6rOkeW = hgara.f6rOkeW();
                                for (int i = 0; i < iF6rOkeW; i++) {
                                    if (i % 4096 == 0) {
                                        oeH2scV0n.f6rOkeW();
                                    }
                                    for (int i2 = 0; i2 < 4; i2++) {
                                        int unsignedByte = dataInputStream.readUnsignedByte();
                                        if (unsignedByte >= list.size()) {
                                            dataInputStream.close();
                                            return null;
                                        }
                                        hgara.f6rOkeW[(i * 4) + i2] = (byte) unsignedByte;
                                    }
                                    float f = 0.0f;
                                    for (int i3 = 0; i3 < 4; i3++) {
                                        float f2 = dataInputStream.readFloat();
                                        if (Math.abs(f2) <= Float.MAX_VALUE && f2 >= 0.0f && f2 <= 1.0f) {
                                            hgara.whjgU[(i * 4) + i3] = f2;
                                            f += f2;
                                        }
                                        dataInputStream.close();
                                        return null;
                                    }
                                    if (Math.abs(f - 1.0f) > 1.0E-4f) {
                                        dataInputStream.close();
                                        return null;
                                    }
                                }
                                dataInputStream.close();
                                return hgara;
                            }
                        }
                        dataInputStream.close();
                        return null;
                    }
                    dataInputStream.close();
                    return null;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        SupportA05t2pmh_bd99de.DeqBrqJkz(dataInputStream, th);
                        throw th2;
                    }
                }
            } catch (IOException unused) {
            }
        }
        return null;
    }

    public static a2pIG8rM wG8XtF(String str, boolean z) {
        str.getClass();
        String str2 = z ? "rgb" : "rgba";
        ArrayList arrayList = new ArrayList(str2.length());
        for (int i = 0; i < str2.length(); i++) {
            char cCharAt = str2.charAt(i);
            String str3 = (z ? "emissiveFactor" : "baseColorFactor") + "." + cCharAt;
            if (SupportA05t2pmh_43dce3.M2b6zB(str) || SupportA05t2pmh_43dce3.EdgpIq(str, ':') || SupportA05t2pmh_43dce3.M2b6zB(str3) || SupportA05t2pmh_43dce3.EdgpIq(str3, ':')) {
                NetworkCallback_dd8298.wZgCypW("Failed requirement.");
                return null;
            }
            arrayList.add("mat:" + str + ":" + str3);
        }
        return new a2pIG8rM(arrayList);
    }

    public static long wZgCypW() {
        return SupportAawjf6fh_e30dd9.whjgU;
    }

    public static hdYbi yzolvGg(PiPCnBQ piPCnBQ) {
        piPCnBQ.getClass();
        switch (R7E2hdCn.f6rOkeW[piPCnBQ.ordinal()]) {
            case 1:
                return hdYbi.POS_X;
            case 2:
                return hdYbi.POS_Y;
            case 3:
                return hdYbi.POS_Z;
            case 4:
                return hdYbi.ROTATION_X;
            case 5:
                return hdYbi.ROTATION_Y;
            case 6:
                return hdYbi.SCALE;
            case 7:
                return hdYbi.SCALE_Y;
            case 8:
                return hdYbi.ROTATION;
            case 9:
                return hdYbi.OPACITY;
            case 10:
                return hdYbi.ANCHOR_X;
            case 11:
                return hdYbi.ANCHOR_Y;
            default:
                NetworkCallback_dd8298.ADIKda();
                return null;
        }
    }

    @Override // p000.qrBxFI
    public void AAWjF6fH(Object obj, String str) {
    }

    @Override // p000.cIa0MIvb
    public void ADIKda() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0079, code lost:
    
        if (r6 == r4) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r7v0, types: [oPISZ] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object ETXmI(oPISZ opisz, ZoQjxgQI zoQjxgQI) {
        I5G0Y i5g0y;
        ?? r6;
        String str;
        if (zoQjxgQI instanceof I5G0Y) {
            i5g0y = (I5G0Y) zoQjxgQI;
            int i = i5g0y.ETXmI;
            if ((i & Integer.MIN_VALUE) != 0) {
                i5g0y.ETXmI = i - Integer.MIN_VALUE;
            } else {
                i5g0y = new I5G0Y(this, zoQjxgQI);
            }
        } else {
            i5g0y = new I5G0Y(this, zoQjxgQI);
        }
        Object objAAWjF6fH = i5g0y.AAWjF6fH;
        int i2 = i5g0y.ETXmI;
        String str2 = "";
        cHVQD chvqd = cHVQD.ADIKda;
        try {
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        oPISZ opisz2 = (oPISZ) i5g0y.ADIKda;
                        SupportAawjf6fh_730b25.rGxYDgGQl(objAAWjF6fH);
                        opisz = opisz2;
                    } else {
                        if (i2 != 2) {
                            xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        String str3 = (String) i5g0y.ADIKda;
                        SupportAawjf6fh_730b25.rGxYDgGQl(objAAWjF6fH);
                        opisz = str3;
                    }
                    String str4 = (String) objAAWjF6fH;
                    if (str4 != null) {
                        str2 = str4;
                    }
                    return new Olqqe(str2, opisz);
                }
                SupportAawjf6fh_730b25.rGxYDgGQl(objAAWjF6fH);
                H9416mMY h9416mMY = (H9416mMY) opisz;
                w42 w42VarUl9uLJUM = h9416mMY.ul9uLJUM();
                try {
                    w42VarUl9uLJUM.getClass();
                    i5g0y.ADIKda = h9416mMY;
                    i5g0y.ETXmI = 1;
                    Object objAAWjF6fH2 = WFQv2VwP.AAWjF6fH(w42VarUl9uLJUM, i5g0y);
                    if (objAAWjF6fH2 != chvqd) {
                        opisz = h9416mMY;
                        objAAWjF6fH = objAAWjF6fH2;
                    }
                } catch (Exception unused) {
                    opisz = h9416mMY;
                    r6 = opisz;
                    str = "";
                }
                return chvqd;
                String str5 = ((UHTL4) objAAWjF6fH).f6rOkeW;
                str5.getClass();
                ?? r5 = opisz;
                str = str5;
                r6 = r5;
            } catch (Exception unused2) {
            }
            w42 w42VarEzDzCv6 = ((H9416mMY) r6).ezDzCv6();
            w42VarEzDzCv6.getClass();
            i5g0y.ADIKda = str;
            i5g0y.ETXmI = 2;
            objAAWjF6fH = WFQv2VwP.AAWjF6fH(w42VarEzDzCv6, i5g0y);
            opisz = str;
        } catch (Exception unused3) {
        }
    }

    @Override // p000.qrBxFI
    public void HFMOOd6dn(int i) {
    }

    public zCcrOzCJ3 JDp16(gUo9vfan guo9vfan, oc864eBag oc864ebag, Support_7dc2da oeH2scV0n) {
        guo9vfan.getClass();
        oeH2scV0n.getClass();
        String str = guo9vfan.O6GpiiET;
        if (str == null) {
            NetworkCallback_dd8298.wZgCypW("Required value was null.");
            return null;
        }
        qojzka qojzkaVarYjE2wtb2 = YjE2wtb2(str);
        Hgara hgaraJ8bBm6Bc = j8bBm6Bc(str, oc864ebag, qojzkaVarYjE2wtb2, oeH2scV0n);
        ArrayList arrayList = oc864ebag.f6rOkeW;
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            int i3 = i + 1;
            if (i < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            bLo1z0 blo1z0 = (bLo1z0) obj;
            if (i % 4096 == 0) {
                oeH2scV0n.f6rOkeW();
            }
            arrayList2.add(bLo1z0.f6rOkeW(blo1z0, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, hgaraJ8bBm6Bc.whjgU(i), null, 12287));
            i = i3;
        }
        return new zCcrOzCJ3(new oc864eBag(arrayList2, oc864ebag.whjgU, oc864ebag.ezDzCv6), qojzkaVarYjE2wtb2.ezDzCv6(), null);
    }

    public Signature[] K9OlLG(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override // p000.XGjaVQZv
    public w6bMYA UgSSdblux(ss89Nh ss89nh) {
        return new SNmDGsX((Context) ss89nh.yzolvGg, (String) ss89nh.AAWjF6fH, (C1105w0) ss89nh.LyrUgTu, ss89nh.QVd7WzeM, ss89nh.ETXmI);
    }

    @Override // p000.qrBxFI
    public void ezDzCv6(String str, Object obj) {
    }

    @Override // p000.LZfHUBot
    public byte[] f6rOkeW(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    public synchronized Hgara j8bBm6Bc(String str, oc864eBag oc864ebag, qojzka qojzkaVar, Support_7dc2da oeH2scV0n) {
        Hgara hgaraWDcZsq;
        str.getClass();
        oeH2scV0n.getClass();
        File file = new File(b22.ABtCvv(str));
        hgaraWDcZsq = wDcZsq(file, oc864ebag, qojzkaVar, oeH2scV0n);
        if (hgaraWDcZsq == null) {
            hgaraWDcZsq = ss1.pCMOplmOO(oc864ebag, qojzkaVar, oeH2scV0n, null, null, 52);
            try {
                Nz1TwXGk(file, oc864ebag, qojzkaVar, hgaraWDcZsq, oeH2scV0n);
            } catch (IOException unused) {
            }
        }
        return hgaraWDcZsq;
    }

    public synchronized boolean kYyJL6z(gUo9vfan guo9vfan) {
        int iWfEYtijf;
        guo9vfan.getClass();
        boolean z = false;
        if (!NetworkCallback_011370.efpUr(guo9vfan.ezDzCv6, "glb")) {
            return false;
        }
        enhMgvW enhmgvw = enhMgvW.f6rOkeW;
        iE1Yf3yp ie1yf3ypUgSSdblux = enhMgvW.UgSSdblux(guo9vfan.whjgU);
        LinkedHashMap linkedHashMap = QKMLIJF3.O6GpiiET;
        Boolean bool = (Boolean) linkedHashMap.get(ie1yf3ypUgSSdblux);
        if (bool != null) {
            return bool.booleanValue();
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(ie1yf3ypUgSSdblux.f6rOkeW, "r");
        try {
            if (randomAccessFile.length() >= 20) {
                byte[] bArr = new byte[20];
                randomAccessFile.readFully(bArr);
                Integer numValueOf = null;
                if (AbstractC0961s4.WfEYtijf(0, bArr) == 1179937895 && AbstractC0961s4.WfEYtijf(16, bArr) == 1313821514 && (iWfEYtijf = AbstractC0961s4.WfEYtijf(12, bArr)) > 0 && iWfEYtijf <= 67108864) {
                    numValueOf = Integer.valueOf(iWfEYtijf + 20);
                }
                if (numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    if (iIntValue <= randomAccessFile.length()) {
                        byte[] bArrCopyOf = Arrays.copyOf(bArr, iIntValue);
                        randomAccessFile.readFully(bArrCopyOf, 20, iIntValue - 20);
                        if (AbstractC0664lr.rGxYDgGQl(bArrCopyOf) != null) {
                            z = true;
                        }
                    }
                }
            }
            randomAccessFile.close();
            linkedHashMap.put(ie1yf3ypUgSSdblux, Boolean.valueOf(z));
            while (true) {
                LinkedHashMap linkedHashMap2 = QKMLIJF3.O6GpiiET;
                if (linkedHashMap2.size() <= 8) {
                    return z;
                }
                Set setKeySet = linkedHashMap2.keySet();
                setKeySet.getClass();
                linkedHashMap2.remove(BVWVeKmIb.vMWSEP5G(setKeySet));
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                SupportA05t2pmh_bd99de.DeqBrqJkz(randomAccessFile, th);
                throw th2;
            }
        }
    }

    @Override // p000.cIa0MIvb
    public void l844Z(BemFWjc bemFWjc) {
        bemFWjc.getClass();
        int i = bemFWjc.f6rOkeW;
        Support_205ba0 skjdi = null;
        if (i == 0) {
            NetworkCallback_011370.udFZ2CUi(SupportUgssdblux_0a7f2d.whjgU, null, null, new SupportCreate_72158d(2, skjdi, 0), 3);
            return;
        }
        SupportAawjf6fh_69b418 bw8tfpp = SupportUgssdblux_0a7f2d.ul9uLJUM;
        bw8tfpp.getClass();
        bw8tfpp.AAWjF6fH(null, SupportValueof_ac2982.QVd7WzeM);
        SupportAawjf6fh_69b418 bw8tfpp2 = SupportEzdzcv6_b7adf3.f6rOkeW;
        SupportEzdzcv6_b7adf3.whjgU();
    }

    @Override // p000.qrBxFI
    public void pCMOplmOO(String str) {
    }

    public String toString() {
        switch (this.ADIKda) {
            case 15:
                return "CompositionErrorContext";
            default:
                return super.toString();
        }
    }

    @Override // p000.pb3dsSK
    public long ul9uLJUM(long j, long j2) {
        float fL844Z = SupportAawjf6fh_c3b515.l844Z(j, j2);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fL844Z)) << 32) | (((long) Float.floatToRawIntBits(fL844Z)) & 4294967295L);
        int i = DYAS1.f6rOkeW;
        return jFloatToRawIntBits;
    }

    @Override // p000.qrBxFI
    public qrBxFI whjgU(IOException iOException) {
        return this;
    }
}
