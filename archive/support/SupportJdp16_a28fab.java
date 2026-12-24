package support;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import org.json.JSONObject;
import org.mozilla.javascript.Token;

/* JADX INFO: loaded from: classes.dex */
public class SupportJdp16_a28fab implements e7PLrfMc0, TLzcRwqY, Lavgh, INDktqpx, TTD2x, eDfWaj, RqQtPn, InterfaceC0909qq, InterfaceC0098cj, RWbbh8Tkq {
    public static SupportJdp16_a28fab AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public static final /* synthetic */ SupportJdp16_a28fab QVd7WzeM = new SupportJdp16_a28fab(26);
    public static final /* synthetic */ SupportJdp16_a28fab ETXmI = new SupportJdp16_a28fab(27);

    public /* synthetic */ SupportJdp16_a28fab(int i) {
        this.ADIKda = i;
    }

    public static final boolean JDp16(Context context, C0101cm c0101cm, PoFOmwxb poFOmwxb, yJuho yjuho, da0 da0Var, String str) {
        int i = 0;
        if (c0101cm == null) {
            int i2 = s90.whjgU;
            s90.HFMOOd6dn("No intent data for launcher overlay.");
            return false;
        }
        AbstractC1006tc.f6rOkeW(context);
        Intent intent = c0101cm.K9OlLG;
        if (intent != null) {
            return YjE2wtb2(context, intent, poFOmwxb, yjuho, c0101cm.qLct9R1Ik, da0Var, str, c0101cm.rj2oTU);
        }
        Intent intent2 = new Intent();
        String str2 = c0101cm.AAWjF6fH;
        if (TextUtils.isEmpty(str2)) {
            int i3 = s90.whjgU;
            s90.HFMOOd6dn("Open GMSG did not contain a URL.");
            return false;
        }
        String str3 = c0101cm.QVd7WzeM;
        if (TextUtils.isEmpty(str3)) {
            intent2.setData(Uri.parse(str2));
        } else {
            intent2.setDataAndType(Uri.parse(str2), str3);
        }
        intent2.setAction("android.intent.action.VIEW");
        String str4 = c0101cm.ETXmI;
        if (!TextUtils.isEmpty(str4)) {
            intent2.setPackage(str4);
        }
        String str5 = c0101cm.yzolvGg;
        if (!TextUtils.isEmpty(str5)) {
            String[] strArrSplit = str5.split("/", 2);
            if (strArrSplit.length < 2) {
                int i4 = s90.whjgU;
                s90.HFMOOd6dn("Could not parse component name from open GMSG: ".concat(str5));
                return false;
            }
            intent2.setClassName(strArrSplit[0], strArrSplit[1]);
        }
        String str6 = c0101cm.LyrUgTu;
        if (!TextUtils.isEmpty(str6)) {
            try {
                i = Integer.parseInt(str6);
            } catch (NumberFormatException unused) {
                int i5 = s90.whjgU;
                s90.HFMOOd6dn("Could not parse intent flags.");
            }
            intent2.addFlags(i);
        }
        C0895qc c0895qc = AbstractC1006tc.ROry8QFPC;
        C0459g5 c0459g5 = C0459g5.l844Z;
        if (((Boolean) c0459g5.ezDzCv6.f6rOkeW(c0895qc)).booleanValue()) {
            intent2.addFlags(268435456);
            intent2.putExtra("android.support.customtabs.extra.user_opt_out", true);
        } else {
            if (((Boolean) c0459g5.ezDzCv6.f6rOkeW(AbstractC1006tc.xfPz6xtJ)).booleanValue()) {
                d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                d22.BeCsUfuE(context, intent2);
            }
        }
        return YjE2wtb2(context, intent2, poFOmwxb, yjuho, c0101cm.qLct9R1Ik, da0Var, str, c0101cm.rj2oTU);
    }

    public static Typeface O6GpiiET(String str, SupportEquals_1a8804 zSYDwg6, int i) {
        if (i == 0 && NetworkCallback_011370.efpUr(zSYDwg6, SupportEquals_1a8804.yzolvGg) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int iRj2oTU = q6Jrxn.rj2oTU(zSYDwg6, i);
        return (str == null || str.length() == 0) ? Typeface.defaultFromStyle(iRj2oTU) : Typeface.create(str, iRj2oTU);
    }

    public static final boolean YjE2wtb2(Context context, Intent intent, PoFOmwxb poFOmwxb, yJuho yjuho, boolean z, da0 da0Var, String str, Bundle bundle) {
        int iNz1TwXGk;
        if (z) {
            try {
                iNz1TwXGk = h32.YjE2wtb2.ezDzCv6.Nz1TwXGk(context, intent.getData(), bundle);
                if (poFOmwxb != null) {
                    poFOmwxb.QVd7WzeM();
                }
            } catch (ActivityNotFoundException e) {
                String message = e.getMessage();
                int i = s90.whjgU;
                s90.HFMOOd6dn(message);
                iNz1TwXGk = 6;
            }
            if (yjuho != null) {
                yjuho.kYyJL6z(iNz1TwXGk);
            }
            return iNz1TwXGk == 5;
        }
        try {
            String uri = intent.toURI();
            StringBuilder sb = new StringBuilder(String.valueOf(uri).length() + 21);
            sb.append("Launching an intent: ");
            sb.append(uri);
            s90.f6rOkeW(sb.toString());
            if (((Boolean) C0459g5.l844Z.ezDzCv6.f6rOkeW(AbstractC1006tc.v2bbm)).booleanValue()) {
                d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                d22.v1apS(context, intent, da0Var, str);
            } else {
                d22 d22Var2 = h32.YjE2wtb2.ezDzCv6;
                d22.rj2oTU(context, intent);
            }
            if (poFOmwxb != null) {
                poFOmwxb.QVd7WzeM();
            }
            if (yjuho != null) {
                yjuho.rinpGNjq6(true);
            }
            return true;
        } catch (ActivityNotFoundException e2) {
            String message2 = e2.getMessage();
            int i2 = s90.whjgU;
            s90.HFMOOd6dn(message2);
            if (yjuho != null) {
                yjuho.rinpGNjq6(false);
            }
            return false;
        }
    }

    public static C1107w2 efpUr(final long j) {
        return C1107w2.UgSSdblux(new InterfaceC0885q2() { // from class: y1
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                try {
                    ((C0959s2) obj).f6rOkeW.ul9uLJUM(C1107w2.whjgU(j));
                    return Optional.empty();
                } catch (C0639l2 unused) {
                    return Optional.of(EnumC0675m1.AAWjF6fH);
                }
            }
        });
    }

    public static SupportF6rokew_2b18f4 kYyJL6z(SupportF6rokew_2b18f4 ynf4kkn) {
        return SupportF6rokew_2b18f4.f6rOkeW(ynf4kkn.whjgU(), null, 0.0f, 0L, 0L, 0.0f, null, null, 0.0f, 0.0f, null, 0.0f, 0.0f, null, iSrlW8ZYG.ADIKda, null, null, null, null, null, null, null, 2039779);
    }

    /* JADX WARN: Code duplicated, block: B:137:0x044f  */
    /* JADX WARN: Code duplicated, block: B:138:0x0452  */
    /* JADX WARN: Code duplicated, block: B:140:0x0456  */
    /* JADX WARN: Code duplicated, block: B:141:0x045f A[Catch: OutOfMemoryError -> 0x03e4, Exception -> 0x03eb, TryCatch #0 {OutOfMemoryError -> 0x03e4, blocks: (B:112:0x03be, B:114:0x03da, B:116:0x03de, B:121:0x03ef, B:123:0x0412, B:125:0x0420, B:128:0x0432, B:130:0x043a, B:135:0x0449, B:149:0x0493, B:151:0x049a, B:153:0x04ce, B:173:0x0529, B:156:0x04d5, B:158:0x04d9, B:161:0x04ea, B:163:0x04f1, B:165:0x04f5, B:169:0x0503, B:171:0x0507, B:172:0x050d, B:144:0x0478, B:141:0x045f, B:176:0x0548, B:177:0x054d), top: B:232:0x03be }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0473  */
    /* JADX WARN: Code duplicated, block: B:144:0x0478 A[Catch: OutOfMemoryError -> 0x03e4, Exception -> 0x03eb, TryCatch #0 {OutOfMemoryError -> 0x03e4, blocks: (B:112:0x03be, B:114:0x03da, B:116:0x03de, B:121:0x03ef, B:123:0x0412, B:125:0x0420, B:128:0x0432, B:130:0x043a, B:135:0x0449, B:149:0x0493, B:151:0x049a, B:153:0x04ce, B:173:0x0529, B:156:0x04d5, B:158:0x04d9, B:161:0x04ea, B:163:0x04f1, B:165:0x04f5, B:169:0x0503, B:171:0x0507, B:172:0x050d, B:144:0x0478, B:141:0x045f, B:176:0x0548, B:177:0x054d), top: B:232:0x03be }] */
    /* JADX WARN: Code duplicated, block: B:146:0x048c  */
    /* JADX WARN: Code duplicated, block: B:147:0x048f  */
    /* JADX WARN: Code duplicated, block: B:149:0x0493 A[Catch: OutOfMemoryError -> 0x03e4, Exception -> 0x03eb, TryCatch #0 {OutOfMemoryError -> 0x03e4, blocks: (B:112:0x03be, B:114:0x03da, B:116:0x03de, B:121:0x03ef, B:123:0x0412, B:125:0x0420, B:128:0x0432, B:130:0x043a, B:135:0x0449, B:149:0x0493, B:151:0x049a, B:153:0x04ce, B:173:0x0529, B:156:0x04d5, B:158:0x04d9, B:161:0x04ea, B:163:0x04f1, B:165:0x04f5, B:169:0x0503, B:171:0x0507, B:172:0x050d, B:144:0x0478, B:141:0x045f, B:176:0x0548, B:177:0x054d), top: B:232:0x03be }] */
    /* JADX WARN: Code duplicated, block: B:150:0x0498  */
    /* JADX WARN: Code duplicated, block: B:153:0x04ce A[Catch: OutOfMemoryError -> 0x03e4, Exception -> 0x03eb, TryCatch #0 {OutOfMemoryError -> 0x03e4, blocks: (B:112:0x03be, B:114:0x03da, B:116:0x03de, B:121:0x03ef, B:123:0x0412, B:125:0x0420, B:128:0x0432, B:130:0x043a, B:135:0x0449, B:149:0x0493, B:151:0x049a, B:153:0x04ce, B:173:0x0529, B:156:0x04d5, B:158:0x04d9, B:161:0x04ea, B:163:0x04f1, B:165:0x04f5, B:169:0x0503, B:171:0x0507, B:172:0x050d, B:144:0x0478, B:141:0x045f, B:176:0x0548, B:177:0x054d), top: B:232:0x03be }] */
    /* JADX WARN: Code duplicated, block: B:155:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:156:0x04d5 A[Catch: OutOfMemoryError -> 0x03e4, Exception -> 0x03eb, TryCatch #0 {OutOfMemoryError -> 0x03e4, blocks: (B:112:0x03be, B:114:0x03da, B:116:0x03de, B:121:0x03ef, B:123:0x0412, B:125:0x0420, B:128:0x0432, B:130:0x043a, B:135:0x0449, B:149:0x0493, B:151:0x049a, B:153:0x04ce, B:173:0x0529, B:156:0x04d5, B:158:0x04d9, B:161:0x04ea, B:163:0x04f1, B:165:0x04f5, B:169:0x0503, B:171:0x0507, B:172:0x050d, B:144:0x0478, B:141:0x045f, B:176:0x0548, B:177:0x054d), top: B:232:0x03be }] */
    /* JADX WARN: Code duplicated, block: B:158:0x04d9 A[Catch: OutOfMemoryError -> 0x03e4, Exception -> 0x03eb, TryCatch #0 {OutOfMemoryError -> 0x03e4, blocks: (B:112:0x03be, B:114:0x03da, B:116:0x03de, B:121:0x03ef, B:123:0x0412, B:125:0x0420, B:128:0x0432, B:130:0x043a, B:135:0x0449, B:149:0x0493, B:151:0x049a, B:153:0x04ce, B:173:0x0529, B:156:0x04d5, B:158:0x04d9, B:161:0x04ea, B:163:0x04f1, B:165:0x04f5, B:169:0x0503, B:171:0x0507, B:172:0x050d, B:144:0x0478, B:141:0x045f, B:176:0x0548, B:177:0x054d), top: B:232:0x03be }] */
    /* JADX WARN: Code duplicated, block: B:160:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:167:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:169:0x0503 A[Catch: OutOfMemoryError -> 0x03e4, Exception -> 0x03eb, TryCatch #0 {OutOfMemoryError -> 0x03e4, blocks: (B:112:0x03be, B:114:0x03da, B:116:0x03de, B:121:0x03ef, B:123:0x0412, B:125:0x0420, B:128:0x0432, B:130:0x043a, B:135:0x0449, B:149:0x0493, B:151:0x049a, B:153:0x04ce, B:173:0x0529, B:156:0x04d5, B:158:0x04d9, B:161:0x04ea, B:163:0x04f1, B:165:0x04f5, B:169:0x0503, B:171:0x0507, B:172:0x050d, B:144:0x0478, B:141:0x045f, B:176:0x0548, B:177:0x054d), top: B:232:0x03be }] */
    /* JADX WARN: Code duplicated, block: B:171:0x0507 A[Catch: OutOfMemoryError -> 0x03e4, Exception -> 0x03eb, TryCatch #0 {OutOfMemoryError -> 0x03e4, blocks: (B:112:0x03be, B:114:0x03da, B:116:0x03de, B:121:0x03ef, B:123:0x0412, B:125:0x0420, B:128:0x0432, B:130:0x043a, B:135:0x0449, B:149:0x0493, B:151:0x049a, B:153:0x04ce, B:173:0x0529, B:156:0x04d5, B:158:0x04d9, B:161:0x04ea, B:163:0x04f1, B:165:0x04f5, B:169:0x0503, B:171:0x0507, B:172:0x050d, B:144:0x0478, B:141:0x045f, B:176:0x0548, B:177:0x054d), top: B:232:0x03be }] */
    /* JADX WARN: Code duplicated, block: B:172:0x050d A[Catch: OutOfMemoryError -> 0x03e4, Exception -> 0x03eb, TryCatch #0 {OutOfMemoryError -> 0x03e4, blocks: (B:112:0x03be, B:114:0x03da, B:116:0x03de, B:121:0x03ef, B:123:0x0412, B:125:0x0420, B:128:0x0432, B:130:0x043a, B:135:0x0449, B:149:0x0493, B:151:0x049a, B:153:0x04ce, B:173:0x0529, B:156:0x04d5, B:158:0x04d9, B:161:0x04ea, B:163:0x04f1, B:165:0x04f5, B:169:0x0503, B:171:0x0507, B:172:0x050d, B:144:0x0478, B:141:0x045f, B:176:0x0548, B:177:0x054d), top: B:232:0x03be }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r33v0 */
    /* JADX WARN: Type inference failed for: r33v1, types: [IEu2ot] */
    /* JADX WARN: Type inference failed for: r33v12 */
    /* JADX WARN: Type inference failed for: r33v9 */
    /* JADX WARN: Type inference failed for: r45v0 */
    /* JADX WARN: Type inference failed for: r45v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r45v2 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v75 */
    public static IEu2ot qLct9R1Ik(SupportF6rokew_2b18f4 ynf4kkn, SupportF6rokew_c7bf0d vflyhM, QM13DLl5f qM13DLl5f, float f, boolean z, U3IbN2i u3IbN2i) throws Throwable {
        float f2;
        ?? r33;
        String strRB9Whqf;
        float[] fArr;
        float f3;
        float f4;
        aqA7R aqa7r;
        Bitmap bitmap;
        Throwable th;
        float f5;
        Map map;
        int i;
        boolean z2;
        boolean z3;
        int i2;
        QM13DLl5f qM13DLl5f2;
        String strValueOf;
        int i3;
        int i4;
        final int iUl9uLJUM;
        final QM13DLl5f qM13DLl5f3;
        final int i5;
        Canvas canvas;
        final Canvas canvas2;
        Canvas canvas3;
        Paint paint;
        Paint paint2;
        Paint paint3;
        Jga6Kqg4 jga6Kqg4;
        Paint paint4;
        G47j96X g47j96XF6rOkeW;
        long j = qM13DLl5f.ezDzCv6;
        DCw78 dCw78 = AbstractC0664lr.HFMOOd6dn;
        String str = ynf4kkn.f6rOkeW;
        long j2 = ynf4kkn.ul9uLJUM;
        long j3 = ynf4kkn.ezDzCv6;
        kYvkGUN kyvkgun = new kYvkGUN(str);
        int[] iArr = (int[]) kyvkgun.ETXmI;
        float fRB9Whqf = dCw78.RB9Whqf(SupportBecsufue_41d3a8.kYyJL6z(1));
        float fJ8bBm6Bc = p54LN8d.j8bBm6Bc(f, 0.05f, 8.0f);
        boolean zWhjgU = toCbuPNa.whjgU(ynf4kkn);
        List list = XVlhE5l1x.f6rOkeW;
        float f6 = ynf4kkn.whjgU;
        float fCeil = ((float) Math.ceil((AbstractC0664lr.NypfFTf(ynf4kkn, fRB9Whqf) + (zWhjgU ? p54LN8d.j8bBm6Bc((f6 * fRB9Whqf) * 0.5f, 1.0f, 512.0f) : p54LN8d.j8bBm6Bc((f6 * fRB9Whqf) * 0.25f, 1.0f, 256.0f))) * fJ8bBm6Bc)) / fJ8bBm6Bc;
        yLL1s yll1sVm8bbaTX = SupportA05t2pmh_43dce3.vm8bbaTX(str);
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(yll1sVm8bbaTX, 10));
        Iterator it = yll1sVm8bbaTX.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            f2 = fJ8bBm6Bc;
            r33 = 0;
            th = null;
            th = null;
            r33 = 0;
            if (!vga4y9fVar.QVd7WzeM) {
                break;
            }
            int iNextInt = vga4y9fVar.nextInt();
            if (kyvkgun.ul9uLJUM(iNextInt)) {
                try {
                    g47j96XF6rOkeW = wycap.f6rOkeW(qM13DLl5f, iNextInt, iArr[iNextInt]);
                } catch (Exception unused) {
                    g47j96XF6rOkeW = null;
                }
            } else {
                g47j96XF6rOkeW = null;
            }
            arrayList.add(new Jga6Kqg4(g47j96XF6rOkeW != null ? g47j96XF6rOkeW.f6rOkeW : 0.0f, g47j96XF6rOkeW != null ? g47j96XF6rOkeW.whjgU : 0.0f, g47j96XF6rOkeW != null ? g47j96XF6rOkeW.ezDzCv6 - g47j96XF6rOkeW.f6rOkeW : 0.0f, g47j96XF6rOkeW != null ? g47j96XF6rOkeW.ul9uLJUM - g47j96XF6rOkeW.whjgU : 0.0f, (g47j96XF6rOkeW == null || ViewClickListener_5f63a4.nxY6Wnl(str.charAt(iNextInt)) || g47j96XF6rOkeW.ezDzCv6 - g47j96XF6rOkeW.f6rOkeW < 0.1f) ? false : true, fCeil, fCeil, fCeil, fCeil, g47j96XF6rOkeW != null ? XVlhE5l1x.f6rOkeW(qM13DLl5f, qM13DLl5f.whjgU.ul9uLJUM(iNextInt)) : 0.0f));
            fJ8bBm6Bc = f2;
            fRB9Whqf = fRB9Whqf;
        }
        float f7 = fRB9Whqf;
        if (u3IbN2i != null) {
            nAWvZYE nawvzye = W76vKx.f6rOkeW;
            strRB9Whqf = u3IbN2i == U3IbN2i.FULL_UNICODE ? BVWVeKmIb.RB9Whqf(new nAWvZYE('!', '~'), "", null, null, null, 62) : "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
            for (int i6 = 0; i6 < str.length(); i6++) {
                char cCharAt = str.charAt(i6);
                nAWvZYE nawvzye2 = W76vKx.f6rOkeW;
                char c = nawvzye2.ADIKda;
                if (cCharAt > nawvzye2.AAWjF6fH || c > cCharAt) {
                    nAWvZYE nawvzye3 = W76vKx.whjgU;
                    char c2 = nawvzye3.ADIKda;
                    if (cCharAt > nawvzye3.AAWjF6fH || c2 > cCharAt) {
                    }
                }
                strRB9Whqf = SupportAawjf6fh_94613f.ETXmI(strRB9Whqf, BVWVeKmIb.RB9Whqf(nawvzye2, "", null, null, null, 62), BVWVeKmIb.RB9Whqf(W76vKx.whjgU, "", null, null, null, 62));
            }
        } else {
            strRB9Whqf = "";
        }
        String str2 = strRB9Whqf;
        k9aSAXlAz k9asaxlazJdqpC = yhKfRoIU.jdqpC(ynf4kkn, SupportA05t2pmh_da8547.ezDzCv6(j3), true);
        ArrayList arrayList2 = new ArrayList(str2.length());
        for (int i7 = 0; i7 < str2.length(); i7++) {
            arrayList2.add(SupportF6rokew_c7bf0d.f6rOkeW(vflyhM, String.valueOf(str2.charAt(i7)), k9asaxlazJdqpC, 0L, 1020));
        }
        ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
        int size = arrayList2.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList2.get(i8);
            i8++;
            QM13DLl5f qM13DLl5f4 = (QM13DLl5f) obj;
            G47j96X g47j96XWhjgU = qM13DLl5f4.whjgU(0);
            float f8 = g47j96XWhjgU.f6rOkeW;
            ArrayList arrayList4 = arrayList2;
            float f9 = g47j96XWhjgU.whjgU;
            arrayList3.add(new Jga6Kqg4(f8, f9, g47j96XWhjgU.ezDzCv6 - f8, g47j96XWhjgU.ul9uLJUM - f9, true, fCeil, fCeil, fCeil, fCeil, XVlhE5l1x.f6rOkeW(qM13DLl5f4, 0)));
            arrayList2 = arrayList4;
        }
        ArrayList arrayList5 = arrayList2;
        ArrayList arrayListUwABhz = BVWVeKmIb.UwABhz(arrayList3, arrayList);
        ArrayList arrayListUwABhz2 = z ? BVWVeKmIb.UwABhz(arrayListUwABhz, arrayListUwABhz) : arrayListUwABhz;
        ArrayList arrayList6 = new ArrayList(vughN.nRQYckxJL(arrayListUwABhz2, 10));
        int size2 = arrayListUwABhz2.size();
        int i9 = 0;
        while (i9 < size2) {
            Object obj2 = arrayListUwABhz2.get(i9);
            i9++;
            arrayList6.add(Float.valueOf(((Jga6Kqg4) obj2).whjgU()));
        }
        float[] fArrYAWRFT8N = BVWVeKmIb.yAWRFT8N(arrayList6);
        ArrayList arrayList7 = new ArrayList(vughN.nRQYckxJL(arrayListUwABhz2, 10));
        int size3 = arrayListUwABhz2.size();
        int i10 = 0;
        while (i10 < size3) {
            Object obj3 = arrayListUwABhz2.get(i10);
            i10++;
            arrayList7.add(Float.valueOf(((Jga6Kqg4) obj3).f6rOkeW()));
        }
        float[] fArrYAWRFT8N2 = BVWVeKmIb.yAWRFT8N(arrayList7);
        ArrayList arrayList8 = new ArrayList(vughN.nRQYckxJL(arrayListUwABhz2, 10));
        int size4 = arrayListUwABhz2.size();
        int i11 = 0;
        while (i11 < size4) {
            Object obj4 = arrayListUwABhz2.get(i11);
            i11++;
            arrayList8.add(Boolean.valueOf(((Jga6Kqg4) obj4).l844Z));
        }
        boolean[] zArr = new boolean[arrayList8.size()];
        int size5 = arrayList8.size();
        int i12 = 0;
        int i13 = 0;
        while (i12 < size5) {
            Object obj5 = arrayList8.get(i12);
            i12++;
            zArr[i13] = ((Boolean) obj5).booleanValue();
            i13++;
        }
        aqA7R aqa7rNxY6Wnl = SupportA05t2pmh_8603db.nxY6Wnl(fArrYAWRFT8N, fArrYAWRFT8N2, zArr, 2.0f / f2, 4096.0f / f2);
        float f10 = f2;
        int i14 = 0;
        while (true) {
            fArr = (float[]) aqa7rNxY6Wnl.f6rOkeW;
            f3 = aqa7rNxY6Wnl.whjgU;
            f4 = aqa7rNxY6Wnl.ezDzCv6;
            aqa7r = aqa7rNxY6Wnl;
            if (i14 >= 4) {
                break;
            }
            float fMin = Math.min(1.0f, Math.min(4096.0f / (f3 * f10), 4096.0f / (f4 * f10)));
            if (fMin < 1.0f) {
                float f11 = fMin * 0.98f * f10;
                f10 = f11;
                aqa7rNxY6Wnl = SupportA05t2pmh_8603db.nxY6Wnl(fArrYAWRFT8N, fArrYAWRFT8N2, zArr, 2.0f / f11, 4096.0f / f11);
            } else {
                aqa7rNxY6Wnl = aqa7r;
            }
            i14++;
        }
        float f12 = f3 * f10;
        if (f12 <= 4096.0f) {
            float f13 = f4 * f10;
            if (f13 <= 4096.0f) {
                ArrayList arrayList9 = new ArrayList(vughN.nRQYckxJL(arrayListUwABhz2, 10));
                int i15 = 0;
                int i16 = 0;
                for (int size6 = arrayListUwABhz2.size(); i16 < size6; size6 = size6) {
                    Object obj6 = arrayListUwABhz2.get(i16);
                    i16++;
                    int i17 = i15 + 1;
                    if (i15 < 0) {
                        oq9Xze3p.Je7HgT();
                        throw null;
                    }
                    ArrayList arrayList10 = arrayListUwABhz2;
                    Jga6Kqg4 jga6Kqg5 = (Jga6Kqg4) obj6;
                    int i18 = i15 * 2;
                    arrayList9.add(new Jga6Kqg4(jga6Kqg5.f6rOkeW, jga6Kqg5.whjgU, jga6Kqg5.ezDzCv6, jga6Kqg5.ul9uLJUM, jga6Kqg5.l844Z, fCeil, fCeil, fCeil, fCeil, ((float) Math.rint(fArr[i18] * f10)) / f10, ((float) Math.rint(fArr[i18 + 1] * f10)) / f10, jga6Kqg5.ETXmI));
                    arrayListUwABhz2 = arrayList10;
                    i15 = i17;
                }
                int iCeil = (int) Math.ceil(f12);
                if (iCeil < 1) {
                    iCeil = 1;
                }
                int iCeil2 = (int) Math.ceil(f13);
                if (iCeil2 < 1) {
                    iCeil2 = 1;
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.getClass();
                try {
                    Canvas canvas4 = new Canvas(bitmapCreateBitmap);
                    canvas4.scale(f10, f10);
                    bitmap = bitmapCreateBitmap;
                    Canvas canvas5 = canvas4;
                    try {
                        ArrayList arrayList11 = arrayList5;
                        ArrayList arrayList12 = arrayList9;
                        Throwable th2 = null;
                        try {
                            try {
                                nqDRk nqdrkEfpUr = t78RT.efpUr(ynf4kkn, SupportA05t2pmh_da8547.ezDzCv6(j3), SupportA05t2pmh_da8547.ezDzCv6(j2), f7, null, 48);
                                char c3 = ' ';
                                long j4 = 4294967295L;
                                nqdrkEfpUr.ezDzCv6((int) (j >> 32), (int) (j & 4294967295L));
                                Paint paint5 = nqdrkEfpUr.whjgU;
                                if (paint5 == null && (paint5 = nqdrkEfpUr.f6rOkeW) == null) {
                                    paint5 = new Paint();
                                }
                                Paint paint6 = new Paint(paint5);
                                paint6.setShader(null);
                                paint6.setStyle(Paint.Style.FILL);
                                paint6.setColor(-16777216);
                                paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                                int size7 = arrayList12.size();
                                int i19 = 0;
                                int i20 = 0;
                                th2 = th2;
                                while (i20 < size7) {
                                    char c4 = c3;
                                    ArrayList arrayList13 = arrayList12;
                                    Object obj7 = arrayList13.get(i20);
                                    int i21 = i20 + 1;
                                    int i22 = i19 + 1;
                                    if (i19 < 0) {
                                        th = th2;
                                        oq9Xze3p.Je7HgT();
                                        throw th;
                                    }
                                    long j5 = j4;
                                    final Jga6Kqg4 jga6Kqg6 = (Jga6Kqg4) obj7;
                                    boolean z4 = jga6Kqg6.l844Z;
                                    th = th2;
                                    float f14 = jga6Kqg6.AAWjF6fH;
                                    int i23 = size7;
                                    float f15 = jga6Kqg6.QVd7WzeM;
                                    if (z4) {
                                        try {
                                            int size8 = i19 % arrayListUwABhz.size();
                                            if (z) {
                                                i = i21;
                                                z2 = i19 >= arrayListUwABhz.size();
                                                if (size8 < str.length()) {
                                                    z3 = true;
                                                } else {
                                                    z3 = false;
                                                }
                                                if (z3) {
                                                    i2 = size8;
                                                    arrayList11 = arrayList11;
                                                    qM13DLl5f2 = qM13DLl5f;
                                                } else {
                                                    i2 = size8;
                                                    arrayList11 = arrayList11;
                                                    qM13DLl5f2 = (QM13DLl5f) arrayList11.get(i2 - str.length());
                                                }
                                                if (z3) {
                                                    strValueOf = str;
                                                } else {
                                                    strValueOf = String.valueOf(str2.charAt(i2 - str.length()));
                                                }
                                                if (z3) {
                                                    i3 = i2;
                                                } else {
                                                    i3 = 0;
                                                }
                                                if (z3) {
                                                    i4 = iArr[i3];
                                                } else {
                                                    i4 = 1;
                                                }
                                                iUl9uLJUM = qM13DLl5f2.whjgU.ul9uLJUM(i3);
                                                int iSave = canvas5.save();
                                                qM13DLl5f3 = qM13DLl5f2;
                                                i5 = i3;
                                                canvas = canvas5;
                                                canvas.clipRect(f14, f15, f14 + jga6Kqg6.whjgU(), f15 + jga6Kqg6.f6rOkeW());
                                                canvas.translate((f14 + fCeil) - jga6Kqg6.f6rOkeW, (f15 + fCeil) - jga6Kqg6.whjgU);
                                                nqdrkEfpUr.whjgU(0.0f, 0.0f);
                                                if (z2) {
                                                    paint2 = nqdrkEfpUr.f6rOkeW;
                                                    if (paint2 == null) {
                                                        canvas2 = canvas;
                                                    } else {
                                                        paint3 = nqdrkEfpUr.pCMOplmOO;
                                                        if (paint3 != null) {
                                                            jga6Kqg4 = jga6Kqg6;
                                                            canvas2 = canvas;
                                                            rj2oTU(canvas2, strValueOf, i5, i4, qM13DLl5f3, iUl9uLJUM, jga6Kqg4, paint3);
                                                        } else {
                                                            jga6Kqg4 = jga6Kqg6;
                                                            canvas2 = canvas;
                                                        }
                                                        rj2oTU(canvas2, strValueOf, i5, i4, qM13DLl5f3, iUl9uLJUM, jga6Kqg4, paint2);
                                                        if (nqdrkEfpUr.whjgU == null && (paint4 = nqdrkEfpUr.ezDzCv6) != null) {
                                                            rj2oTU(canvas2, strValueOf, i5, i4, qM13DLl5f3, iUl9uLJUM, jga6Kqg4, paint4);
                                                        }
                                                    }
                                                } else {
                                                    canvas2 = canvas;
                                                    if (z) {
                                                        paint = nqdrkEfpUr.whjgU;
                                                        if (paint != null) {
                                                            rj2oTU(canvas2, strValueOf, i5, i4, qM13DLl5f3, iUl9uLJUM, jga6Kqg6, paint);
                                                        }
                                                    } else {
                                                        final int i24 = i4;
                                                        final String str3 = strValueOf;
                                                        canvas3 = canvas2;
                                                        nqdrkEfpUr.f6rOkeW(new Support_c5689e() { // from class: QenC3R
                                                            @Override // support.Support_c5689e
                                                            public final Object invoke(Object obj8) {
                                                                Paint paint7 = (Paint) obj8;
                                                                paint7.getClass();
                                                                SupportJdp16_a28fab.rj2oTU(canvas2, str3, i5, i24, qM13DLl5f3, iUl9uLJUM, jga6Kqg6, paint7);
                                                                return SupportTostring_a86e5b.f6rOkeW;
                                                            }
                                                        });
                                                    }
                                                    canvas3.restoreToCount(iSave);
                                                }
                                                canvas3 = canvas2;
                                                canvas3.restoreToCount(iSave);
                                            } else {
                                                i = i21;
                                            }
                                            if (size8 < str.length()) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            if (z3) {
                                                i2 = size8;
                                                arrayList11 = arrayList11;
                                                qM13DLl5f2 = qM13DLl5f;
                                            } else {
                                                i2 = size8;
                                                arrayList11 = arrayList11;
                                                qM13DLl5f2 = (QM13DLl5f) arrayList11.get(i2 - str.length());
                                            }
                                            if (z3) {
                                                strValueOf = str;
                                            } else {
                                                strValueOf = String.valueOf(str2.charAt(i2 - str.length()));
                                            }
                                            if (z3) {
                                                i3 = i2;
                                            } else {
                                                i3 = 0;
                                            }
                                            if (z3) {
                                                i4 = iArr[i3];
                                            } else {
                                                i4 = 1;
                                            }
                                            iUl9uLJUM = qM13DLl5f2.whjgU.ul9uLJUM(i3);
                                            int iSave2 = canvas5.save();
                                            qM13DLl5f3 = qM13DLl5f2;
                                            i5 = i3;
                                            canvas = canvas5;
                                            canvas.clipRect(f14, f15, f14 + jga6Kqg6.whjgU(), f15 + jga6Kqg6.f6rOkeW());
                                            canvas.translate((f14 + fCeil) - jga6Kqg6.f6rOkeW, (f15 + fCeil) - jga6Kqg6.whjgU);
                                            nqdrkEfpUr.whjgU(0.0f, 0.0f);
                                            if (z2) {
                                                paint2 = nqdrkEfpUr.f6rOkeW;
                                                if (paint2 == null) {
                                                    canvas2 = canvas;
                                                } else {
                                                    paint3 = nqdrkEfpUr.pCMOplmOO;
                                                    if (paint3 != null) {
                                                        jga6Kqg4 = jga6Kqg6;
                                                        canvas2 = canvas;
                                                        rj2oTU(canvas2, strValueOf, i5, i4, qM13DLl5f3, iUl9uLJUM, jga6Kqg4, paint3);
                                                    } else {
                                                        jga6Kqg4 = jga6Kqg6;
                                                        canvas2 = canvas;
                                                    }
                                                    rj2oTU(canvas2, strValueOf, i5, i4, qM13DLl5f3, iUl9uLJUM, jga6Kqg4, paint2);
                                                    if (nqdrkEfpUr.whjgU == null) {
                                                        rj2oTU(canvas2, strValueOf, i5, i4, qM13DLl5f3, iUl9uLJUM, jga6Kqg4, paint4);
                                                    }
                                                }
                                            } else {
                                                canvas2 = canvas;
                                                if (z) {
                                                    paint = nqdrkEfpUr.whjgU;
                                                    if (paint != null) {
                                                        rj2oTU(canvas2, strValueOf, i5, i4, qM13DLl5f3, iUl9uLJUM, jga6Kqg6, paint);
                                                    }
                                                } else {
                                                    final int i25 = i4;
                                                    final String str4 = strValueOf;
                                                    canvas3 = canvas2;
                                                    nqdrkEfpUr.f6rOkeW(new Support_c5689e() { // from class: QenC3R
                                                        @Override // support.Support_c5689e
                                                        public final Object invoke(Object obj8) {
                                                            Paint paint7 = (Paint) obj8;
                                                            paint7.getClass();
                                                            SupportJdp16_a28fab.rj2oTU(canvas2, str4, i5, i25, qM13DLl5f3, iUl9uLJUM, jga6Kqg6, paint7);
                                                            return SupportTostring_a86e5b.f6rOkeW;
                                                        }
                                                    });
                                                }
                                                canvas3.restoreToCount(iSave2);
                                            }
                                            canvas3 = canvas2;
                                            canvas3.restoreToCount(iSave2);
                                        } catch (Exception unused2) {
                                        }
                                    } else {
                                        i = i21;
                                        canvas3 = canvas5;
                                    }
                                    size7 = i23;
                                    i20 = i;
                                    arrayList12 = arrayList13;
                                    canvas5 = canvas3;
                                    i19 = i22;
                                    j4 = j5;
                                    j = j;
                                    th2 = th;
                                    c3 = c4;
                                    bitmap = bitmap;
                                    bitmap.recycle();
                                    r33 = th;
                                }
                                char c5 = c3;
                                long j6 = j4;
                                Throwable th3 = th2;
                                long j7 = j;
                                float f16 = 0.0f;
                                ArrayList arrayList14 = arrayList12;
                                List listTDwmhV29 = BVWVeKmIb.tDwmhV29(arrayList14, arrayListUwABhz.size());
                                ?? ICM9sxe = z ? BVWVeKmIb.ICM9sxe(arrayList14, arrayListUwABhz.size()) : th3;
                                float f17 = (int) (j7 >> c5);
                                float f18 = (int) (j7 & j6);
                                List listTDwmhV210 = BVWVeKmIb.tDwmhV29(listTDwmhV29, str.length());
                                float f19 = aqa7r.whjgU;
                                float f20 = aqa7r.ezDzCv6;
                                ?? TDwmhV29 = ICM9sxe != 0 ? BVWVeKmIb.tDwmhV29(ICM9sxe, str.length()) : th3;
                                yLL1s yll1sVm8bbaTX2 = SupportA05t2pmh_43dce3.vm8bbaTX(str2);
                                int iABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(yll1sVm8bbaTX2, 10));
                                if (iABtCvv < 16) {
                                    iABtCvv = 16;
                                }
                                LinkedHashMap linkedHashMap = new LinkedHashMap(iABtCvv);
                                Iterator it2 = yll1sVm8bbaTX2.iterator();
                                while (true) {
                                    vga4y9f vga4y9fVar2 = (vga4y9f) it2;
                                    f5 = f16;
                                    if (!vga4y9fVar2.QVd7WzeM) {
                                        break;
                                    }
                                    int iNextInt2 = vga4y9fVar2.nextInt();
                                    linkedHashMap.put(Character.valueOf(str2.charAt(iNextInt2)), listTDwmhV29.get(str.length() + iNextInt2));
                                    f16 = f5;
                                }
                                if (ICM9sxe == 0) {
                                    map = LQieKsISC.ADIKda;
                                } else {
                                    yLL1s yll1sVm8bbaTX3 = SupportA05t2pmh_43dce3.vm8bbaTX(str2);
                                    int iABtCvv2 = P70L5.ABtCvv(vughN.nRQYckxJL(yll1sVm8bbaTX3, 10));
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(iABtCvv2 >= 16 ? iABtCvv2 : 16);
                                    Iterator it3 = yll1sVm8bbaTX3.iterator();
                                    while (true) {
                                        vga4y9f vga4y9fVar3 = (vga4y9f) it3;
                                        if (!vga4y9fVar3.QVd7WzeM) {
                                            break;
                                        }
                                        int iNextInt3 = vga4y9fVar3.nextInt();
                                        linkedHashMap2.put(Character.valueOf(str2.charAt(iNextInt3)), ICM9sxe.get(str.length() + iNextInt3));
                                    }
                                    map = linkedHashMap2;
                                }
                                return new IEu2ot(bitmap, f17, f18, listTDwmhV210, f19, f20, (List) TDwmhV29, linkedHashMap, map, ICM9sxe != 0 && XVlhE5l1x.whjgU(ynf4kkn) && ynf4kkn.l844Z > f5 && (j2 >>> 24) != 0, (ICM9sxe == 0 || ynf4kkn.rj2oTU == Zp39t.OUTSIDE) ? false : true, 2048);
                            } catch (OutOfMemoryError e) {
                                e = e;
                                bitmap = bitmap;
                                bitmap.recycle();
                                throw e;
                            }
                        } catch (Exception unused3) {
                            th = th2;
                        }
                    } catch (Exception unused4) {
                    } catch (OutOfMemoryError e2) {
                        e = e2;
                    }
                } catch (Exception unused5) {
                    bitmap = bitmapCreateBitmap;
                } catch (OutOfMemoryError e3) {
                    e = e3;
                    bitmap = bitmapCreateBitmap;
                }
            }
        }
        return r33;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x00b4  */
    public static IEu2ot rGxYDgGQl(SupportF6rokew_2b18f4 ynf4kkn, QM13DLl5f qM13DLl5f, float f) {
        float f2;
        float fF6rOkeW;
        DCw78 dCw78 = AbstractC0664lr.HFMOOd6dn;
        long jEzDzCv6 = SupportA05t2pmh_da8547.ezDzCv6(ynf4kkn.ezDzCv6);
        long jEzDzCv7 = SupportA05t2pmh_da8547.ezDzCv6(ynf4kkn.ul9uLJUM);
        long j = qM13DLl5f.ezDzCv6;
        float f3 = (int) (j >> 32);
        float f4 = (int) (j & 4294967295L);
        float fJ8bBm6Bc = p54LN8d.j8bBm6Bc(f, 0.05f, 8.0f);
        float fRB9Whqf = dCw78.RB9Whqf(SupportBecsufue_41d3a8.kYyJL6z(1));
        boolean zWhjgU = toCbuPNa.whjgU(ynf4kkn);
        List list = XVlhE5l1x.f6rOkeW;
        float f5 = ynf4kkn.whjgU;
        float fCeil = ((float) Math.ceil((AbstractC0664lr.NypfFTf(ynf4kkn, fRB9Whqf) + (zWhjgU ? p54LN8d.j8bBm6Bc((f5 * fRB9Whqf) * 0.5f, 1.0f, 512.0f) : p54LN8d.j8bBm6Bc((f5 * fRB9Whqf) * 0.25f, 1.0f, 256.0f))) * fJ8bBm6Bc)) / fJ8bBm6Bc;
        String str = ynf4kkn.f6rOkeW;
        int length = str.length();
        kYvkGUN kyvkgun = new kYvkGUN(str);
        float[] fArr = new float[length];
        float[] fArr2 = new float[length];
        float[] fArr3 = new float[length];
        float[] fArr4 = new float[length];
        boolean[] zArr = new boolean[length];
        float[] fArr5 = new float[length];
        float[] fArr6 = new float[length];
        float[] fArr7 = new float[length];
        int i = 0;
        int i2 = 0;
        while (true) {
            f2 = fRB9Whqf;
            G47j96X g47j96XF6rOkeW = null;
            if (i >= str.length()) {
                break;
            }
            char cCharAt = str.charAt(i);
            int i3 = i2 + 1;
            if (kyvkgun.ul9uLJUM(i2)) {
                try {
                    g47j96XF6rOkeW = wycap.f6rOkeW(qM13DLl5f, i2, ((int[]) kyvkgun.ETXmI)[i2]);
                } catch (Exception unused) {
                }
                G47j96X g47j96X = g47j96XF6rOkeW;
                if (g47j96X != null) {
                    float f6 = g47j96X.whjgU;
                    float f7 = g47j96X.ul9uLJUM;
                    float f8 = g47j96X.ezDzCv6;
                    float f9 = g47j96X.f6rOkeW;
                    fArr[i2] = f9;
                    fArr2[i2] = f6;
                    fArr3[i2] = f8;
                    fArr4[i2] = f7;
                    try {
                        fF6rOkeW = XVlhE5l1x.f6rOkeW(qM13DLl5f, qM13DLl5f.whjgU.ul9uLJUM(i2));
                    } catch (Exception unused2) {
                        fF6rOkeW = f7;
                    }
                    fArr5[i2] = fF6rOkeW;
                    zArr[i2] = (ViewClickListener_5f63a4.nxY6Wnl(cCharAt) || cCharAt == '\n' || cCharAt == '\r' || f8 - f9 < 0.1f) ? false : true;
                    float f10 = 2.0f * fCeil;
                    fArr6[i2] = (f8 - f9) + f10;
                    fArr7[i2] = (f7 - f6) + f10;
                }
            }
            i++;
            fRB9Whqf = f2;
            i2 = i3;
            str = str;
        }
        String str2 = str;
        aqA7R aqa7rNxY6Wnl = SupportA05t2pmh_8603db.nxY6Wnl(fArr6, fArr7, zArr, 2.0f / fJ8bBm6Bc, 4096.0f / fJ8bBm6Bc);
        float f11 = aqa7rNxY6Wnl.ezDzCv6;
        if (f11 * fJ8bBm6Bc > 4096.0f) {
            fJ8bBm6Bc = p54LN8d.j8bBm6Bc(4096.0f / f11, 0.02f, fJ8bBm6Bc);
            aqa7rNxY6Wnl = SupportA05t2pmh_8603db.nxY6Wnl(fArr6, fArr7, zArr, 2.0f / fJ8bBm6Bc, 4096.0f / fJ8bBm6Bc);
        }
        float[] fArr8 = (float[]) aqa7rNxY6Wnl.f6rOkeW;
        int length2 = fArr8.length;
        for (int i4 = 0; i4 < length2; i4++) {
            fArr8[i4] = Math.round(fArr8[i4] * fJ8bBm6Bc) / fJ8bBm6Bc;
        }
        float f12 = aqa7rNxY6Wnl.whjgU;
        float f13 = aqa7rNxY6Wnl.ezDzCv6;
        int iNz1TwXGk = p54LN8d.Nz1TwXGk((int) Math.ceil(f12 * fJ8bBm6Bc), 1, 4096);
        int iNz1TwXGk2 = p54LN8d.Nz1TwXGk((int) Math.ceil(f13 * fJ8bBm6Bc), 1, 4096);
        yLL1s yll1sRinpGNjq6 = p54LN8d.rinpGNjq6(0, length);
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(yll1sRinpGNjq6, 10));
        Iterator it = yll1sRinpGNjq6.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (vga4y9fVar.QVd7WzeM) {
                int iNextInt = vga4y9fVar.nextInt();
                float f14 = fArr[iNextInt];
                float f15 = fArr2[iNextInt];
                float f16 = fArr3[iNextInt] - f14;
                float f17 = fArr4[iNextInt] - f15;
                boolean z = zArr[iNextInt];
                int i5 = iNextInt * 2;
                arrayList.add(new Jga6Kqg4(f14, f15, f16, f17, z, z ? fCeil : 0.0f, z ? fCeil : 0.0f, z ? fCeil : 0.0f, z ? fCeil : 0.0f, fArr8[i5], fArr8[i5 + 1], fArr5[iNextInt]));
            } else {
                try {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iNz1TwXGk, iNz1TwXGk2, Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap.getClass();
                    try {
                        v1apS(bitmapCreateBitmap, str2, qM13DLl5f, arrayList, ynf4kkn, jEzDzCv6, jEzDzCv7, f2, fCeil, fJ8bBm6Bc);
                        return new IEu2ot(bitmapCreateBitmap, f3, f4, (List) arrayList, f12, f13, (List) null, (LinkedHashMap) null, (Map) null, false, false, 4032);
                    } catch (Exception unused3) {
                        bitmapCreateBitmap.recycle();
                        return null;
                    }
                } catch (Exception unused4) {
                }
            }
        }
    }

    public static final void rj2oTU(Canvas canvas, String str, int i, int i2, QM13DLl5f qM13DLl5f, int i3, Jga6Kqg4 jga6Kqg4, Paint paint) {
        canvas.drawTextRun((CharSequence) str, i, i2, qM13DLl5f.HFMOOd6dn(i3), qM13DLl5f.whjgU.ezDzCv6(i3, false), jga6Kqg4.f6rOkeW, jga6Kqg4.ETXmI, false, paint);
    }

    public static void v1apS(Bitmap bitmap, final String str, QM13DLl5f qM13DLl5f, ArrayList arrayList, SupportF6rokew_2b18f4 ynf4kkn, long j, long j2, float f, float f2, float f3) {
        QM13DLl5f qM13DLl5f2 = qM13DLl5f;
        final Canvas canvas = new Canvas(bitmap);
        final kYvkGUN kyvkgun = new kYvkGUN(str);
        canvas.scale(f3, f3);
        nqDRk nqdrkEfpUr = t78RT.efpUr(ynf4kkn, j, j2, f, null, 48);
        if (nqdrkEfpUr.f6rOkeW == null && nqdrkEfpUr.whjgU == null && nqdrkEfpUr.ezDzCv6 == null) {
            return;
        }
        long j3 = qM13DLl5f2.ezDzCv6;
        k7lr2I k7lr2i = qM13DLl5f2.whjgU;
        nqdrkEfpUr.ezDzCv6((int) (j3 >> 32), (int) (j3 & 4294967295L));
        nqdrkEfpUr.whjgU(0.0f, 0.0f);
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        final int i2 = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            int i3 = i + 1;
            int i4 = i2 + 1;
            if (i2 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            final Jga6Kqg4 jga6Kqg4 = (Jga6Kqg4) obj;
            boolean z2 = jga6Kqg4.l844Z;
            float f4 = jga6Kqg4.AAWjF6fH;
            float f5 = jga6Kqg4.QVd7WzeM;
            if (z2) {
                try {
                    int iUl9uLJUM = k7lr2i.ul9uLJUM(i2);
                    final int iHFMOOd6dn = qM13DLl5f2.HFMOOd6dn(iUl9uLJUM);
                    final int iEzDzCv6 = k7lr2i.ezDzCv6(iUl9uLJUM, z);
                    if (i2 >= iHFMOOd6dn && i2 < iEzDzCv6) {
                        float fUgSSdblux = k7lr2i.UgSSdblux(iUl9uLJUM);
                        final float fF6rOkeW = XVlhE5l1x.f6rOkeW(qM13DLl5f2, iUl9uLJUM);
                        int iSave = canvas.save();
                        canvas.clipRect(f4, f5, jga6Kqg4.whjgU() + f4, jga6Kqg4.f6rOkeW() + f5);
                        canvas.translate((f4 + f2) - jga6Kqg4.f6rOkeW, (f5 + f2) - fUgSSdblux);
                        nqdrkEfpUr.f6rOkeW(new Support_c5689e() { // from class: NDbR8Mg
                            @Override // support.Support_c5689e
                            public final Object invoke(Object obj2) {
                                Paint paint = (Paint) obj2;
                                paint.getClass();
                                int[] iArr = (int[]) kyvkgun.ETXmI;
                                int i5 = i2;
                                canvas.drawTextRun((CharSequence) str, i5, iArr[i5], iHFMOOd6dn, iEzDzCv6, jga6Kqg4.f6rOkeW, fF6rOkeW, false, paint);
                                return SupportTostring_a86e5b.f6rOkeW;
                            }
                        });
                        canvas.restoreToCount(iSave);
                    }
                } catch (Exception unused) {
                }
            }
            qM13DLl5f2 = qM13DLl5f;
            i = i3;
            i2 = i4;
            z = false;
        }
    }

    public static void wDcZsq(long j, NetworkCallback_2ac33d gugbw1my, boolean z) throws IOException {
        long[] jArr = {2000490107, 1476547902, 1834034217, 268849430, 1839467528, 4368198174L, 449620248, 1652701270, 1629190168};
        long j2 = jArr[0];
        long j3 = jArr[1];
        long j4 = jArr[2];
        long j5 = jArr[3];
        long j6 = jArr[4];
        long j7 = jArr[5];
        long j8 = jArr[6];
        long j9 = jArr[7];
        long j10 = (((((~j2) & j3) | j4) + ((j2 & j5) | j6)) - j7) + j8;
        long j11 = j9 % 1629190168;
        long j12 = z ? (j + j) ^ (j >> 63) : j;
        int i = 1;
        while (true) {
            long j13 = j10 ^ j11;
            long j14 = j12 >>> 7;
            boolean z2 = j14 != 0 || i < 0;
            int i2 = (int) (j12 & j13);
            if (z2) {
                i2 = ((i2 | Token.CATCH) << 24) >> 24;
            }
            ((ByteArrayOutputStream) gugbw1my.AAWjF6fH).write((byte) i2);
            if (!z2) {
                return;
            }
            i++;
            j12 = j14;
        }
    }

    public static final C0427fa wG8XtF(Context context, C0354da c0354da) {
        SupportL844z_588ee1 jFQRMx = new SupportL844z_588ee1(context, 8);
        C0427fa c0427fa = new C0427fa(jFQRMx);
        M1A8Hm7 m1A8Hm7 = new M1A8Hm7(4, jFQRMx, c0354da, c0427fa);
        v01 v01Var = new v01(jFQRMx, c0427fa, false, 17);
        synchronized (jFQRMx.ETXmI) {
            C0089ca c0089ca = new C0089ca(context, h32.YjE2wtb2.rGxYDgGQl.l844Z(), m1A8Hm7, v01Var, 0);
            jFQRMx.QVd7WzeM = c0089ca;
            c0089ca.yzolvGg();
        }
        return c0427fa;
    }

    /* JADX WARN: Can't wrap try/catch for region: Suki_e1e1d3(3:31|17|34) */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        r1 = r0.getMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
    
        if (r1 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
    
        r12.ADIKda = r11;
        r12.AAWjF6fH = r3;
        r12.ETXmI = 1;
        r0 = support.SupportA05t2pmh_a6ff8b.nccOKIk2y(r3, r12);
        r1 = p000.cHVQD.ADIKda;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006e, code lost:
    
        if (r0 == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0076, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x006e -> B:27:0x0072). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object yzolvGg(FileOutputStream fileOutputStream, ZoQjxgQI zoQjxgQI) throws IOException {
        qYzaL6 qyzal6;
        long j;
        qYzaL6 qyzal7;
        if (zoQjxgQI instanceof qYzaL6) {
            qyzal6 = (qYzaL6) zoQjxgQI;
            int i = qyzal6.ETXmI;
            if ((i & Integer.MIN_VALUE) != 0) {
                qyzal6.ETXmI = i - Integer.MIN_VALUE;
            } else {
                qyzal6 = new qYzaL6(zoQjxgQI);
            }
        } else {
            qyzal6 = new qYzaL6(zoQjxgQI);
        }
        Object obj = qyzal6.QVd7WzeM;
        int i2 = qyzal6.ETXmI;
        if (i2 == 0) {
            SupportAawjf6fh_730b25.rGxYDgGQl(obj);
            j = 10;
            qyzal7 = qyzal6;
        } else {
            if (i2 != 1) {
                xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = qyzal6.AAWjF6fH;
            fileOutputStream = qyzal6.ADIKda;
            SupportAawjf6fh_730b25.rGxYDgGQl(obj);
            qyzal7 = qyzal6;
            j *= 2;
        }
        if (j <= 60000) {
            FileLock fileLockLock = fileOutputStream.getChannel().lock(0L, Long.MAX_VALUE, false);
            fileLockLock.getClass();
            return fileLockLock;
        }
        FileLock fileLockLock2 = fileOutputStream.getChannel().lock(0L, Long.MAX_VALUE, false);
        fileLockLock2.getClass();
        return fileLockLock2;
    }

    @Override // p000.RqQtPn
    public WfVAZebBs AAWjF6fH(i42 i42Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override // p000.e7PLrfMc0
    public int ADIKda() {
        return 16;
    }

    @Override // p000.e7PLrfMc0
    public void ETXmI(MKA2OqNGg mKA2OqNGg, long j, G0TDE g0tde, int i, boolean z) {
        mKA2OqNGg.efpUr(j, g0tde, i, z);
    }

    @Override // p000.eDfWaj
    public void EdgpIq(q9tsaq q9tsaqVar) {
    }

    @Override // p000.TTD2x
    public long HFMOOd6dn(long j) {
        return j;
    }

    @Override // p000.e7PLrfMc0
    public boolean K9OlLG(MKA2OqNGg mKA2OqNGg) {
        return true;
    }

    public boolean LjzdkTaiR(CharSequence charSequence) {
        return charSequence instanceof irLrcqJwv;
    }

    @Override // p000.RqQtPn
    public boolean LyrUgTu(i42 i42Var) {
        return false;
    }

    @Override // p000.Lavgh
    public long QVd7WzeM() {
        return System.currentTimeMillis();
    }

    @Override // p000.TLzcRwqY
    public Typeface UgSSdblux(SupportEquals_1a8804 zSYDwg6, int i) {
        return O6GpiiET(null, zSYDwg6, i);
    }

    @Override // p000.eDfWaj
    public void UhKhm3qDn() {
    }

    public IEu2ot VqSO4Lt(SupportWhjgu_4e0584 wrzndvw, SupportF6rokew_c7bf0d vflyhM, float f) {
        boolean z;
        IEu2ot iEu2otQLct9R1Ik;
        IEu2ot iEu2otRGxYDgGQl;
        U3IbN2i u3IbN2i;
        U3IbN2i u3IbN2i2;
        U3IbN2i u3IbN2i3;
        wrzndvw.getClass();
        vflyhM.getClass();
        Support_dd467b bR5hKZl9 = wrzndvw.ul9uLJUM;
        SupportF6rokew_2b18f4 ynf4kkn = bR5hKZl9 instanceof SupportF6rokew_2b18f4 ? (SupportF6rokew_2b18f4) bR5hKZl9 : null;
        if (ynf4kkn == null) {
            return null;
        }
        SupportF6rokew_2b18f4 ynf4kknWhjgU = ynf4kkn.whjgU();
        if (ynf4kknWhjgU.f6rOkeW.length() == 0) {
            return null;
        }
        try {
            QM13DLl5f qM13DLl5fRinpGNjq6 = yhKfRoIU.rinpGNjq6(vflyhM, ynf4kknWhjgU, SupportA05t2pmh_da8547.ezDzCv6(ynf4kknWhjgU.ezDzCv6), true, null, 16);
            long j = qM13DLl5fRinpGNjq6.ezDzCv6;
            float f2 = (int) (j >> 32);
            float f3 = (int) (j & 4294967295L);
            nccOKIk2y(ynf4kknWhjgU, f2, f3);
            if (f2 < 1.0f || f3 < 1.0f) {
                return null;
            }
            int[] iArrF8UnRI8 = yhKfRoIU.f8UnRI8(qM13DLl5fRinpGNjq6);
            List list = ynf4kknWhjgU.LyrUgTu;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                xsf5Ve8AE xsf5ve8ae = (xsf5Ve8AE) obj;
                if (xsf5ve8ae.ul9uLJUM && xsf5ve8ae.l844Z()) {
                    Set<WelpCxzvB> set = xsf5ve8ae.HFMOOd6dn.f6rOkeW;
                    if (!(set instanceof Collection) || !set.isEmpty()) {
                        for (WelpCxzvB welpCxzvB : set) {
                            WelpCxzvB.Companion.getClass();
                            if (WelpCxzvB.GLYPH_FX_GROUPS.contains(welpCxzvB)) {
                                arrayList.add(obj);
                                break;
                            }
                        }
                    }
                }
            }
            int i = 0;
            if (arrayList.isEmpty()) {
                z = false;
            } else {
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        Set set2 = ((xsf5Ve8AE) obj2).HFMOOd6dn.f6rOkeW;
                        if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                            Iterator it = set2.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    WelpCxzvB welpCxzvB2 = (WelpCxzvB) it.next();
                                    if (welpCxzvB2 == WelpCxzvB.FILL_COLOR || welpCxzvB2 == WelpCxzvB.FILL_HSB || welpCxzvB2 == WelpCxzvB.STROKE_COLOR || welpCxzvB2 == WelpCxzvB.STROKE_HSB) {
                                        z = true;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    } else {
                        z = false;
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj3 = arrayList.get(i3);
                i3++;
                if (((xsf5Ve8AE) obj3).HFMOOd6dn.f6rOkeW.contains(WelpCxzvB.CHARACTER_OFFSET)) {
                    arrayList2.add(obj3);
                }
            }
            boolean z2 = XVlhE5l1x.whjgU(ynf4kknWhjgU) && ynf4kknWhjgU.l844Z > 0.0f && (ynf4kknWhjgU.ul9uLJUM >>> 24) != 0;
            if (z || z2 || !arrayList2.isEmpty()) {
                try {
                    SupportJdp16_a28fab gyozq72ao = IEu2ot.yzolvGg;
                    boolean z3 = z || z2;
                    if (arrayList2.isEmpty()) {
                        u3IbN2i3 = null;
                    } else {
                        if (!arrayList2.isEmpty()) {
                            int size3 = arrayList2.size();
                            do {
                                if (i < size3) {
                                    Object obj4 = arrayList2.get(i);
                                    i++;
                                    u3IbN2i = ((xsf5Ve8AE) obj4).HFMOOd6dn.ul9uLJUM;
                                    u3IbN2i2 = U3IbN2i.FULL_UNICODE;
                                }
                            } while (u3IbN2i != u3IbN2i2);
                            u3IbN2i3 = u3IbN2i2;
                        }
                        u3IbN2i2 = U3IbN2i.PRESERVE_CASE_AND_DIGITS;
                        u3IbN2i3 = u3IbN2i2;
                    }
                    iEu2otQLct9R1Ik = qLct9R1Ik(ynf4kknWhjgU, vflyhM, qM13DLl5fRinpGNjq6, f, z3, u3IbN2i3);
                } catch (Exception | OutOfMemoryError unused) {
                    iEu2otQLct9R1Ik = null;
                }
                if (iEu2otQLct9R1Ik == null) {
                    SupportJdp16_a28fab gyozq72ao2 = IEu2ot.yzolvGg;
                    iEu2otRGxYDgGQl = rGxYDgGQl(ynf4kknWhjgU, qM13DLl5fRinpGNjq6, f);
                } else {
                    iEu2otRGxYDgGQl = iEu2otQLct9R1Ik;
                }
            } else {
                iEu2otRGxYDgGQl = rGxYDgGQl(ynf4kknWhjgU, qM13DLl5fRinpGNjq6, f);
            }
            if (iEu2otRGxYDgGQl != null) {
                return iArrF8UnRI8 == null ? iEu2otRGxYDgGQl : new IEu2ot(iEu2otRGxYDgGQl.f6rOkeW, iEu2otRGxYDgGQl.whjgU, iEu2otRGxYDgGQl.ezDzCv6, iEu2otRGxYDgGQl.ul9uLJUM, iEu2otRGxYDgGQl.l844Z, iEu2otRGxYDgGQl.UgSSdblux, iEu2otRGxYDgGQl.HFMOOd6dn, iEu2otRGxYDgGQl.pCMOplmOO, iEu2otRGxYDgGQl.ADIKda, iEu2otRGxYDgGQl.AAWjF6fH, iEu2otRGxYDgGQl.QVd7WzeM, iArrF8UnRI8);
            }
            return null;
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // p000.INDktqpx
    public /* synthetic */ Object ezDzCv6() {
        switch (this.ADIKda) {
            case 16:
                return new yNOWUvCA();
            default:
                return new SKWcI1I();
        }
    }

    @Override // p000.InterfaceC0909qq
    /* JADX INFO: renamed from: f6rOkeW */
    public /* synthetic */ void mo94f6rOkeW() {
    }

    @Override // p000.eDfWaj
    public Y9v3dfF5 l844Z(int i, int i2) {
        return new pq0Rv();
    }

    public synchronized void nccOKIk2y(SupportF6rokew_2b18f4 ynf4kkn, float f, float f2) {
        if (ynf4kkn.K9OlLG == null) {
            return;
        }
        SupportF6rokew_2b18f4 ynf4kknKYyJL6z = kYyJL6z(ynf4kkn);
        LinkedHashMap linkedHashMap = IEu2ot.LyrUgTu;
        linkedHashMap.remove(ynf4kknKYyJL6z);
        linkedHashMap.put(ynf4kknKYyJL6z, new SupportEquals_80e020(Float.valueOf(f), Float.valueOf(f2)));
        while (true) {
            LinkedHashMap linkedHashMap2 = IEu2ot.LyrUgTu;
            if (linkedHashMap2.size() <= 64) {
                return;
            }
            Set setKeySet = linkedHashMap2.keySet();
            setKeySet.getClass();
            linkedHashMap2.remove(BVWVeKmIb.vMWSEP5G(setKeySet));
        }
    }

    @Override // p000.RqQtPn
    public int pCMOplmOO(i42 i42Var) {
        return 1;
    }

    public String toString() {
        switch (this.ADIKda) {
            case 10:
                return "ReusedSlotId";
            default:
                return super.toString();
        }
    }

    public synchronized SupportEquals_80e020 u7AVZt5(SupportF6rokew_2b18f4 ynf4kkn) {
        return (SupportEquals_80e020) IEu2ot.LyrUgTu.get(kYyJL6z(ynf4kkn));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r7v0, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r7v1, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // p000.e7PLrfMc0
    public boolean ul9uLJUM(WPeoRG wPeoRG) {
        ?? vu2eyto = 0;
        while (true) {
            int i = 0;
            if (wPeoRG == 0) {
                return false;
            }
            if (wPeoRG instanceof S75vzb) {
                ((S75vzb) wPeoRG).w1oFEcp8();
            } else if ((wPeoRG.QVd7WzeM & 16) != 0 && (wPeoRG instanceof QHaOL)) {
                WPeoRG wPeoRG2 = ((QHaOL) wPeoRG).kYyJL6z;
                vu2eyto = vu2eyto;
                wPeoRG = wPeoRG;
                while (wPeoRG2 != null) {
                    if ((wPeoRG2.QVd7WzeM & 16) != 0) {
                        i++;
                        vu2eyto = vu2eyto;
                        if (i == 1) {
                            wPeoRG = wPeoRG2;
                        } else {
                            if (vu2eyto == 0) {
                                vu2eyto = new vu2EyTO(new WPeoRG[16]);
                            }
                            if (wPeoRG != 0) {
                                vu2eyto.ezDzCv6(wPeoRG);
                                wPeoRG = 0;
                            }
                            vu2eyto.ezDzCv6(wPeoRG2);
                        }
                    }
                    wPeoRG2 = wPeoRG2.LyrUgTu;
                    vu2eyto = vu2eyto;
                    wPeoRG = wPeoRG;
                }
                if (i == 1) {
                }
            }
            wPeoRG = SupportA05t2pmh_bd99de.j8bBm6Bc(vu2eyto);
        }
    }

    @Override // p000.TLzcRwqY
    public Typeface wZgCypW(r5AKkNX r5akknx, SupportEquals_1a8804 zSYDwg6, int i) {
        String strConcat = r5akknx.LyrUgTu;
        int i2 = zSYDwg6.ADIKda / 100;
        if (i2 >= 0 && i2 < 2) {
            strConcat = strConcat.concat("-thin");
        } else if (2 <= i2 && i2 < 4) {
            strConcat = strConcat.concat("-light");
        } else if (i2 != 4) {
            if (i2 == 5) {
                strConcat = strConcat.concat("-medium");
            } else if ((6 > i2 || i2 >= 8) && 8 <= i2 && i2 < 11) {
                strConcat = strConcat.concat("-black");
            }
        }
        Typeface typeface = null;
        if (strConcat.length() != 0) {
            Typeface typefaceO6GpiiET = O6GpiiET(strConcat, zSYDwg6, i);
            if (!NetworkCallback_011370.efpUr(typefaceO6GpiiET, Typeface.create(Typeface.DEFAULT, q6Jrxn.rj2oTU(zSYDwg6, i))) && !NetworkCallback_011370.efpUr(typefaceO6GpiiET, O6GpiiET(null, zSYDwg6, i))) {
                typeface = typefaceO6GpiiET;
            }
        }
        return typeface == null ? O6GpiiET(r5akknx.LyrUgTu, zSYDwg6, i) : typeface;
    }

    @Override // p000.InterfaceC0098cj
    public /* synthetic */ Object whjgU(JSONObject jSONObject) {
        return new ByteArrayInputStream(jSONObject.toString().getBytes(StandardCharsets.UTF_8));
    }
}
