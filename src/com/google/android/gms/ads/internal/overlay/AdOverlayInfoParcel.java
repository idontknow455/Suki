package com.google.android.gms.ads.internal.overlay;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import p000.AbstractC0626kq;
import p000.AbstractC1006tc;
import p000.C0101cm;
import p000.C0446ft;
import p000.C0459g5;
import p000.C0666lt;
import p000.C0895qc;
import p000.HgJy4y4c;
import p000.InterfaceC0764og;
import p000.InterfaceC0862pg;
import p000.InterfaceC0904ql;
import p000.InterfaceC1244zs;
import p000.Pb4JcqXq;
import p000.PoFOmwxb;
import p000.bu1;
import p000.c02;
import p000.c40;
import p000.d12;
import support.SupportAawjf6fh_8b5e3d;
import p000.h32;
import support.NetworkCallback_dd8298;
import p000.he0;
import p000.n10;
import p000.o40;
import p000.ov1;
import p000.oz1;
import p000.tb0;
import p000.vQk05GH;
import p000.vxl0oNhg;
import p000.xZmG3;

/* JADX INFO: loaded from: classes2.dex */
public final class AdOverlayInfoParcel extends vxl0oNhg implements ReflectedParcelable {
    public final HgJy4y4c AAWjF6fH;
    public final C0101cm ADIKda;
    public final InterfaceC1244zs ETXmI;
    public final boolean JDp16;
    public final String K9OlLG;
    public final ov1 LjzdkTaiR;
    public final String LyrUgTu;
    public final vQk05GH O6GpiiET;
    public final d12 QVd7WzeM;
    public final PoFOmwxb VqSO4Lt;
    public final c40 YjE2wtb2;
    public final String efpUr;
    public final InterfaceC0764og kYyJL6z;
    public final String nccOKIk2y;
    public final int qLct9R1Ik;
    public final long rDKpR1;
    public final String rGxYDgGQl;
    public final int rj2oTU;
    public final String u7AVZt5;
    public final String v1apS;
    public final InterfaceC0904ql wDcZsq;
    public final n10 wG8XtF;
    public final boolean wZgCypW;
    public final InterfaceC0862pg yzolvGg;
    public static final Parcelable.Creator<AdOverlayInfoParcel> CREATOR = new bu1(7);
    public static final AtomicLong lfEweIeJ = new AtomicLong(0);
    public static final ConcurrentHashMap j8bBm6Bc = new ConcurrentHashMap();

    public AdOverlayInfoParcel(C0101cm c0101cm, IBinder iBinder, IBinder iBinder2, IBinder iBinder3, IBinder iBinder4, String str, boolean z, String str2, IBinder iBinder5, int i, int i2, String str3, vQk05GH vqk05gh, String str4, ov1 ov1Var, IBinder iBinder6, String str5, String str6, String str7, IBinder iBinder7, IBinder iBinder8, IBinder iBinder9, boolean z2, long j) {
        this.ADIKda = c0101cm;
        this.LyrUgTu = str;
        this.wZgCypW = z;
        this.K9OlLG = str2;
        this.qLct9R1Ik = i;
        this.rj2oTU = i2;
        this.rGxYDgGQl = str3;
        this.O6GpiiET = vqk05gh;
        this.v1apS = str4;
        this.LjzdkTaiR = ov1Var;
        this.u7AVZt5 = str5;
        this.nccOKIk2y = str6;
        this.efpUr = str7;
        this.JDp16 = z2;
        this.rDKpR1 = j;
        if (!((Boolean) C0459g5.l844Z.ezDzCv6.f6rOkeW(AbstractC1006tc.bAEcY)).booleanValue()) {
            this.AAWjF6fH = (HgJy4y4c) Pb4JcqXq.VyNX2(Pb4JcqXq.MknLd6D(iBinder));
            this.QVd7WzeM = (d12) Pb4JcqXq.VyNX2(Pb4JcqXq.MknLd6D(iBinder2));
            this.ETXmI = (InterfaceC1244zs) Pb4JcqXq.VyNX2(Pb4JcqXq.MknLd6D(iBinder3));
            this.kYyJL6z = (InterfaceC0764og) Pb4JcqXq.VyNX2(Pb4JcqXq.MknLd6D(iBinder6));
            this.yzolvGg = (InterfaceC0862pg) Pb4JcqXq.VyNX2(Pb4JcqXq.MknLd6D(iBinder4));
            this.VqSO4Lt = (PoFOmwxb) Pb4JcqXq.VyNX2(Pb4JcqXq.MknLd6D(iBinder5));
            this.wG8XtF = (n10) Pb4JcqXq.VyNX2(Pb4JcqXq.MknLd6D(iBinder7));
            this.YjE2wtb2 = (c40) Pb4JcqXq.VyNX2(Pb4JcqXq.MknLd6D(iBinder8));
            this.wDcZsq = (InterfaceC0904ql) Pb4JcqXq.VyNX2(Pb4JcqXq.MknLd6D(iBinder9));
            return;
        }
        oz1 oz1Var = (oz1) j8bBm6Bc.remove(Long.valueOf(j));
        if (oz1Var == null) {
            NetworkCallback_dd8298.HFMOOd6dn("AdOverlayObjects is null");
            throw null;
        }
        this.AAWjF6fH = oz1Var.f6rOkeW;
        this.QVd7WzeM = oz1Var.whjgU;
        this.ETXmI = oz1Var.ezDzCv6;
        this.kYyJL6z = oz1Var.ul9uLJUM;
        this.yzolvGg = oz1Var.l844Z;
        this.wG8XtF = oz1Var.HFMOOd6dn;
        this.YjE2wtb2 = oz1Var.pCMOplmOO;
        this.wDcZsq = oz1Var.ADIKda;
        this.VqSO4Lt = oz1Var.UgSSdblux;
        oz1Var.AAWjF6fH.cancel(false);
    }

    public static AdOverlayInfoParcel f6rOkeW(Intent intent) {
        Object parcelable;
        try {
            Bundle bundleExtra = intent.getBundleExtra("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo");
            bundleExtra.setClassLoader(AdOverlayInfoParcel.class.getClassLoader());
            if (Build.VERSION.SDK_INT >= 34) {
                parcelable = xZmG3.whjgU(bundleExtra);
            } else {
                parcelable = bundleExtra.getParcelable("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo");
                if (!AdOverlayInfoParcel.class.isInstance(parcelable)) {
                    parcelable = null;
                }
            }
            return (AdOverlayInfoParcel) parcelable;
        } catch (Exception e) {
            if (((Boolean) C0459g5.l844Z.ezDzCv6.f6rOkeW(AbstractC1006tc.bAEcY)).booleanValue()) {
                h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdOverlayInfoParcel.getFromIntent", e);
            }
            return null;
        }
    }

    public static final Pb4JcqXq whjgU(Object obj) {
        if (((Boolean) C0459g5.l844Z.ezDzCv6.f6rOkeW(AbstractC1006tc.bAEcY)).booleanValue()) {
            return null;
        }
        return new Pb4JcqXq(obj);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iRDKpR1 = SupportAawjf6fh_8b5e3d.rDKpR1(parcel, 20293);
        SupportAawjf6fh_8b5e3d.rGxYDgGQl(parcel, 2, this.ADIKda, i);
        HgJy4y4c hgJy4y4c = this.AAWjF6fH;
        SupportAawjf6fh_8b5e3d.rj2oTU(parcel, 3, whjgU(hgJy4y4c));
        d12 d12Var = this.QVd7WzeM;
        SupportAawjf6fh_8b5e3d.rj2oTU(parcel, 4, whjgU(d12Var));
        InterfaceC1244zs interfaceC1244zs = this.ETXmI;
        SupportAawjf6fh_8b5e3d.rj2oTU(parcel, 5, whjgU(interfaceC1244zs));
        InterfaceC0862pg interfaceC0862pg = this.yzolvGg;
        SupportAawjf6fh_8b5e3d.rj2oTU(parcel, 6, whjgU(interfaceC0862pg));
        SupportAawjf6fh_8b5e3d.O6GpiiET(parcel, 7, this.LyrUgTu);
        SupportAawjf6fh_8b5e3d.wDcZsq(parcel, 8, 4);
        parcel.writeInt(this.wZgCypW ? 1 : 0);
        SupportAawjf6fh_8b5e3d.O6GpiiET(parcel, 9, this.K9OlLG);
        PoFOmwxb poFOmwxb = this.VqSO4Lt;
        SupportAawjf6fh_8b5e3d.rj2oTU(parcel, 10, whjgU(poFOmwxb));
        SupportAawjf6fh_8b5e3d.wDcZsq(parcel, 11, 4);
        parcel.writeInt(this.qLct9R1Ik);
        SupportAawjf6fh_8b5e3d.wDcZsq(parcel, 12, 4);
        parcel.writeInt(this.rj2oTU);
        SupportAawjf6fh_8b5e3d.O6GpiiET(parcel, 13, this.rGxYDgGQl);
        SupportAawjf6fh_8b5e3d.rGxYDgGQl(parcel, 14, this.O6GpiiET, i);
        SupportAawjf6fh_8b5e3d.O6GpiiET(parcel, 16, this.v1apS);
        SupportAawjf6fh_8b5e3d.rGxYDgGQl(parcel, 17, this.LjzdkTaiR, i);
        InterfaceC0764og interfaceC0764og = this.kYyJL6z;
        SupportAawjf6fh_8b5e3d.rj2oTU(parcel, 18, whjgU(interfaceC0764og));
        SupportAawjf6fh_8b5e3d.O6GpiiET(parcel, 19, this.u7AVZt5);
        SupportAawjf6fh_8b5e3d.O6GpiiET(parcel, 24, this.nccOKIk2y);
        SupportAawjf6fh_8b5e3d.O6GpiiET(parcel, 25, this.efpUr);
        n10 n10Var = this.wG8XtF;
        SupportAawjf6fh_8b5e3d.rj2oTU(parcel, 26, whjgU(n10Var));
        c40 c40Var = this.YjE2wtb2;
        SupportAawjf6fh_8b5e3d.rj2oTU(parcel, 27, whjgU(c40Var));
        InterfaceC0904ql interfaceC0904ql = this.wDcZsq;
        SupportAawjf6fh_8b5e3d.rj2oTU(parcel, 28, whjgU(interfaceC0904ql));
        SupportAawjf6fh_8b5e3d.wDcZsq(parcel, 29, 4);
        parcel.writeInt(this.JDp16 ? 1 : 0);
        SupportAawjf6fh_8b5e3d.wDcZsq(parcel, 30, 8);
        long j = this.rDKpR1;
        parcel.writeLong(j);
        SupportAawjf6fh_8b5e3d.Nz1TwXGk(parcel, iRDKpR1);
        C0895qc c0895qc = AbstractC1006tc.bAEcY;
        C0459g5 c0459g5 = C0459g5.l844Z;
        if (((Boolean) c0459g5.ezDzCv6.f6rOkeW(c0895qc)).booleanValue()) {
            j8bBm6Bc.put(Long.valueOf(j), new oz1(hgJy4y4c, d12Var, interfaceC1244zs, interfaceC0764og, interfaceC0862pg, poFOmwxb, n10Var, c40Var, interfaceC0904ql, AbstractC0626kq.ul9uLJUM.schedule(new c02(j), ((Integer) c0459g5.ezDzCv6.f6rOkeW(AbstractC1006tc.JPg2Z1L)).intValue(), TimeUnit.SECONDS)));
        }
    }

    public AdOverlayInfoParcel(HgJy4y4c hgJy4y4c, C0446ft c0446ft, InterfaceC0764og interfaceC0764og, InterfaceC0862pg interfaceC0862pg, PoFOmwxb poFOmwxb, C0666lt c0666lt, boolean z, int i, String str, String str2, vQk05GH vqk05gh, c40 c40Var, he0 he0Var) {
        this.ADIKda = null;
        this.AAWjF6fH = hgJy4y4c;
        this.QVd7WzeM = c0446ft;
        this.ETXmI = c0666lt;
        this.kYyJL6z = interfaceC0764og;
        this.yzolvGg = interfaceC0862pg;
        this.LyrUgTu = str2;
        this.wZgCypW = z;
        this.K9OlLG = str;
        this.VqSO4Lt = poFOmwxb;
        this.qLct9R1Ik = i;
        this.rj2oTU = 3;
        this.rGxYDgGQl = null;
        this.O6GpiiET = vqk05gh;
        this.v1apS = null;
        this.LjzdkTaiR = null;
        this.u7AVZt5 = null;
        this.nccOKIk2y = null;
        this.efpUr = null;
        this.wG8XtF = null;
        this.YjE2wtb2 = c40Var;
        this.wDcZsq = he0Var;
        this.JDp16 = false;
        this.rDKpR1 = lfEweIeJ.getAndIncrement();
    }

    public AdOverlayInfoParcel(HgJy4y4c hgJy4y4c, d12 d12Var, PoFOmwxb poFOmwxb, C0666lt c0666lt, boolean z, int i, vQk05GH vqk05gh, c40 c40Var, he0 he0Var) {
        this.ADIKda = null;
        this.AAWjF6fH = hgJy4y4c;
        this.QVd7WzeM = d12Var;
        this.ETXmI = c0666lt;
        this.kYyJL6z = null;
        this.yzolvGg = null;
        this.LyrUgTu = null;
        this.wZgCypW = z;
        this.K9OlLG = null;
        this.VqSO4Lt = poFOmwxb;
        this.qLct9R1Ik = i;
        this.rj2oTU = 2;
        this.rGxYDgGQl = null;
        this.O6GpiiET = vqk05gh;
        this.v1apS = null;
        this.LjzdkTaiR = null;
        this.u7AVZt5 = null;
        this.nccOKIk2y = null;
        this.efpUr = null;
        this.wG8XtF = null;
        this.YjE2wtb2 = c40Var;
        this.wDcZsq = he0Var;
        this.JDp16 = false;
        this.rDKpR1 = lfEweIeJ.getAndIncrement();
    }

    public AdOverlayInfoParcel(HgJy4y4c hgJy4y4c, C0446ft c0446ft, InterfaceC0764og interfaceC0764og, InterfaceC0862pg interfaceC0862pg, PoFOmwxb poFOmwxb, C0666lt c0666lt, boolean z, int i, String str, vQk05GH vqk05gh, c40 c40Var, he0 he0Var, boolean z2) {
        this.ADIKda = null;
        this.AAWjF6fH = hgJy4y4c;
        this.QVd7WzeM = c0446ft;
        this.ETXmI = c0666lt;
        this.kYyJL6z = interfaceC0764og;
        this.yzolvGg = interfaceC0862pg;
        this.LyrUgTu = null;
        this.wZgCypW = z;
        this.K9OlLG = null;
        this.VqSO4Lt = poFOmwxb;
        this.qLct9R1Ik = i;
        this.rj2oTU = 3;
        this.rGxYDgGQl = str;
        this.O6GpiiET = vqk05gh;
        this.v1apS = null;
        this.LjzdkTaiR = null;
        this.u7AVZt5 = null;
        this.nccOKIk2y = null;
        this.efpUr = null;
        this.wG8XtF = null;
        this.YjE2wtb2 = c40Var;
        this.wDcZsq = he0Var;
        this.JDp16 = z2;
        this.rDKpR1 = lfEweIeJ.getAndIncrement();
    }

    public AdOverlayInfoParcel(C0101cm c0101cm, HgJy4y4c hgJy4y4c, d12 d12Var, PoFOmwxb poFOmwxb, vQk05GH vqk05gh, C0666lt c0666lt, c40 c40Var, String str) {
        this.ADIKda = c0101cm;
        this.AAWjF6fH = hgJy4y4c;
        this.QVd7WzeM = d12Var;
        this.ETXmI = c0666lt;
        this.kYyJL6z = null;
        this.yzolvGg = null;
        this.LyrUgTu = null;
        this.wZgCypW = false;
        this.K9OlLG = null;
        this.VqSO4Lt = poFOmwxb;
        this.qLct9R1Ik = -1;
        this.rj2oTU = 4;
        this.rGxYDgGQl = null;
        this.O6GpiiET = vqk05gh;
        this.v1apS = null;
        this.LjzdkTaiR = null;
        this.u7AVZt5 = str;
        this.nccOKIk2y = null;
        this.efpUr = null;
        this.wG8XtF = null;
        this.YjE2wtb2 = c40Var;
        this.wDcZsq = null;
        this.JDp16 = false;
        this.rDKpR1 = lfEweIeJ.getAndIncrement();
    }

    public AdOverlayInfoParcel(C0666lt c0666lt, vQk05GH vqk05gh, String str, String str2, InterfaceC0904ql interfaceC0904ql) {
        this.ADIKda = null;
        this.AAWjF6fH = null;
        this.QVd7WzeM = null;
        this.ETXmI = c0666lt;
        this.kYyJL6z = null;
        this.yzolvGg = null;
        this.LyrUgTu = null;
        this.wZgCypW = false;
        this.K9OlLG = null;
        this.VqSO4Lt = null;
        this.qLct9R1Ik = 14;
        this.rj2oTU = 5;
        this.rGxYDgGQl = null;
        this.O6GpiiET = vqk05gh;
        this.v1apS = null;
        this.LjzdkTaiR = null;
        this.u7AVZt5 = str;
        this.nccOKIk2y = str2;
        this.efpUr = null;
        this.wG8XtF = null;
        this.YjE2wtb2 = null;
        this.wDcZsq = interfaceC0904ql;
        this.JDp16 = false;
        this.rDKpR1 = lfEweIeJ.getAndIncrement();
    }

    public AdOverlayInfoParcel(o40 o40Var, InterfaceC1244zs interfaceC1244zs, int i, vQk05GH vqk05gh, String str, ov1 ov1Var, String str2, String str3, String str4, n10 n10Var, he0 he0Var, String str5) {
        this.ADIKda = null;
        this.AAWjF6fH = null;
        this.QVd7WzeM = o40Var;
        this.ETXmI = interfaceC1244zs;
        this.kYyJL6z = null;
        this.yzolvGg = null;
        this.wZgCypW = false;
        if (((Boolean) C0459g5.l844Z.ezDzCv6.f6rOkeW(AbstractC1006tc.iOwM6EM)).booleanValue()) {
            this.LyrUgTu = null;
            this.K9OlLG = null;
        } else {
            this.LyrUgTu = str2;
            this.K9OlLG = str3;
        }
        this.VqSO4Lt = null;
        this.qLct9R1Ik = i;
        this.rj2oTU = 1;
        this.rGxYDgGQl = null;
        this.O6GpiiET = vqk05gh;
        this.v1apS = str;
        this.LjzdkTaiR = ov1Var;
        this.u7AVZt5 = str5;
        this.nccOKIk2y = null;
        this.efpUr = str4;
        this.wG8XtF = n10Var;
        this.YjE2wtb2 = null;
        this.wDcZsq = he0Var;
        this.JDp16 = false;
        this.rDKpR1 = lfEweIeJ.getAndIncrement();
    }

    public AdOverlayInfoParcel(tb0 tb0Var, InterfaceC1244zs interfaceC1244zs, vQk05GH vqk05gh) {
        this.QVd7WzeM = tb0Var;
        this.ETXmI = interfaceC1244zs;
        this.qLct9R1Ik = 1;
        this.O6GpiiET = vqk05gh;
        this.ADIKda = null;
        this.AAWjF6fH = null;
        this.kYyJL6z = null;
        this.yzolvGg = null;
        this.LyrUgTu = null;
        this.wZgCypW = false;
        this.K9OlLG = null;
        this.VqSO4Lt = null;
        this.rj2oTU = 1;
        this.rGxYDgGQl = null;
        this.v1apS = null;
        this.LjzdkTaiR = null;
        this.u7AVZt5 = null;
        this.nccOKIk2y = null;
        this.efpUr = null;
        this.wG8XtF = null;
        this.YjE2wtb2 = null;
        this.wDcZsq = null;
        this.JDp16 = false;
        this.rDKpR1 = lfEweIeJ.getAndIncrement();
    }
}
