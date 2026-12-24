package com.google.android.gms.ads.internal;

import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.util.HashMap;
import p000.AbstractBinderC0719n8;
import p000.AbstractC0756o8;
import p000.BinderC0730nj;
import p000.BinderC1099vv;
import p000.C0038aw;
import p000.C0338cv;
import p000.C0557iv;
import p000.C0668lv;
import p000.C0691mh;
import p000.C1026tw;
import p000.C1135wu;
import p000.InterfaceC0337cu;
import p000.InterfaceC0587jo;
import p000.InterfaceC0671ly;
import p000.InterfaceC0692mi;
import p000.InterfaceC0726nf;
import p000.InterfaceC0774oq;
import p000.InterfaceC0865pj;
import p000.InterfaceC0868pm;
import p000.InterfaceC0904ql;
import p000.InterfaceC1010tg;
import p000.InterfaceC1019tp;
import p000.PXDHu;
import p000.Pb4JcqXq;
import p000.a60;
import p000.b60;
import p000.c12;
import p000.cr0;
import p000.da0;
import p000.dh0;
import p000.fh0;
import p000.g22;
import p000.gFtJR2g0;
import p000.gRs0vE;
import p000.he0;
import p000.hh0;
import p000.im0;
import p000.kh0;
import p000.kj0;
import p000.l00;
import p000.o60;
import p000.or1;
import p000.pkIr2G;
import p000.qPOQV9uC;
import p000.qr1;
import p000.tl0;
import p000.ua0;
import p000.ucfY3hUbt;
import p000.vQk05GH;
import support.SupportA05t2pmh_a6ff8b;
import p000.vl0;
import p000.wm0;
import p000.xm0;
import p000.y40;
import p000.zb0;

/* JADX INFO: loaded from: classes2.dex */
public class ClientApi extends AbstractBinderC0719n8 implements InterfaceC0337cu {
    public ClientApi() {
        super("com.google.android.gms.ads.internal.client.IClientApi");
    }

    @Override // p000.InterfaceC0337cu
    public final InterfaceC0671ly E9Jdjt(PXDHu pXDHu, int i) {
        return (BinderC1099vv) C0338cv.f6rOkeW((Context) Pb4JcqXq.VyNX2(pXDHu), null, i).j8bBm6Bc.ul9uLJUM();
    }

    @Override // p000.AbstractBinderC0719n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        C0691mh c0691mh = null;
        switch (i) {
            case 1:
                PXDHu pXDHuMknLd6D = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                c12 c12Var = (c12) AbstractC0756o8.whjgU(parcel, c12.CREATOR);
                String string = parcel.readString();
                InterfaceC0865pj interfaceC0865pjKwUGX = BinderC0730nj.kwUGX(parcel.readStrongBinder());
                int i2 = parcel.readInt();
                AbstractC0756o8.UgSSdblux(parcel);
                InterfaceC0692mi interfaceC0692miU1FG3qB = u1FG3qB(pXDHuMknLd6D, c12Var, string, interfaceC0865pjKwUGX, i2);
                parcel2.writeNoException();
                AbstractC0756o8.l844Z(parcel2, interfaceC0692miU1FG3qB);
                return true;
            case 2:
                PXDHu pXDHuMknLd6D2 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                c12 c12Var2 = (c12) AbstractC0756o8.whjgU(parcel, c12.CREATOR);
                String string2 = parcel.readString();
                InterfaceC0865pj interfaceC0865pjKwUGX2 = BinderC0730nj.kwUGX(parcel.readStrongBinder());
                int i3 = parcel.readInt();
                AbstractC0756o8.UgSSdblux(parcel);
                InterfaceC0692mi interfaceC0692miHlInMcT9v = hlInMcT9v(pXDHuMknLd6D2, c12Var2, string2, interfaceC0865pjKwUGX2, i3);
                parcel2.writeNoException();
                AbstractC0756o8.l844Z(parcel2, interfaceC0692miHlInMcT9v);
                return true;
            case 3:
                PXDHu pXDHuMknLd6D3 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                String string3 = parcel.readString();
                InterfaceC0865pj interfaceC0865pjKwUGX3 = BinderC0730nj.kwUGX(parcel.readStrongBinder());
                int i4 = parcel.readInt();
                AbstractC0756o8.UgSSdblux(parcel);
                InterfaceC1010tg interfaceC1010tgJYMJURE = JYMJURE(pXDHuMknLd6D3, string3, interfaceC0865pjKwUGX3, i4);
                parcel2.writeNoException();
                AbstractC0756o8.l844Z(parcel2, interfaceC1010tgJYMJURE);
                return true;
            case 4:
                Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                AbstractC0756o8.UgSSdblux(parcel);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(null);
                return true;
            case 5:
                PXDHu pXDHuMknLd6D4 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                PXDHu pXDHuMknLd6D5 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                AbstractC0756o8.UgSSdblux(parcel);
                InterfaceC0726nf interfaceC0726nfK54fJgGL = K54fJgGL(pXDHuMknLd6D4, pXDHuMknLd6D5);
                parcel2.writeNoException();
                AbstractC0756o8.l844Z(parcel2, interfaceC0726nfK54fJgGL);
                return true;
            case 6:
                PXDHu pXDHuMknLd6D6 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                InterfaceC0865pj interfaceC0865pjKwUGX4 = BinderC0730nj.kwUGX(parcel.readStrongBinder());
                int i5 = parcel.readInt();
                AbstractC0756o8.UgSSdblux(parcel);
                Context context = (Context) Pb4JcqXq.VyNX2(pXDHuMknLd6D6);
                C0338cv c0338cv = C0338cv.f6rOkeW(context, interfaceC0865pjKwUGX4, i5).whjgU;
                context.getClass();
                xm0 xm0Var = (xm0) ((or1) new y40(c0338cv, context, (String) null).AAWjF6fH).ul9uLJUM();
                parcel2.writeNoException();
                AbstractC0756o8.l844Z(parcel2, xm0Var);
                return true;
            case 7:
                Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                AbstractC0756o8.UgSSdblux(parcel);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(null);
                return true;
            case 8:
                PXDHu pXDHuMknLd6D7 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                AbstractC0756o8.UgSSdblux(parcel);
                InterfaceC0868pm interfaceC0868pmZzf = zzf(pXDHuMknLd6D7);
                parcel2.writeNoException();
                AbstractC0756o8.l844Z(parcel2, interfaceC0868pmZzf);
                return true;
            case 9:
                PXDHu pXDHuMknLd6D8 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                int i6 = parcel.readInt();
                AbstractC0756o8.UgSSdblux(parcel);
                InterfaceC0671ly interfaceC0671lyE9Jdjt = E9Jdjt(pXDHuMknLd6D8, i6);
                parcel2.writeNoException();
                AbstractC0756o8.l844Z(parcel2, interfaceC0671lyE9Jdjt);
                return true;
            case 10:
                PXDHu pXDHuMknLd6D9 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                c12 c12Var3 = (c12) AbstractC0756o8.whjgU(parcel, c12.CREATOR);
                String string4 = parcel.readString();
                int i7 = parcel.readInt();
                AbstractC0756o8.UgSSdblux(parcel);
                g22 g22Var = new g22((Context) Pb4JcqXq.VyNX2(pXDHuMknLd6D9), c12Var3, string4, new vQk05GH(ModuleDescriptor.MODULE_VERSION, i7, 0, true, false));
                parcel2.writeNoException();
                AbstractC0756o8.l844Z(parcel2, g22Var);
                return true;
            case 11:
                PXDHu pXDHuMknLd6D10 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                PXDHu pXDHuMknLd6D11 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                PXDHu pXDHuMknLd6D12 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                AbstractC0756o8.UgSSdblux(parcel);
                a60 a60Var = new a60((View) Pb4JcqXq.VyNX2(pXDHuMknLd6D10), (HashMap) Pb4JcqXq.VyNX2(pXDHuMknLd6D11), (HashMap) Pb4JcqXq.VyNX2(pXDHuMknLd6D12));
                parcel2.writeNoException();
                AbstractC0756o8.l844Z(parcel2, a60Var);
                return true;
            case 12:
                PXDHu pXDHuMknLd6D13 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                String string5 = parcel.readString();
                InterfaceC0865pj interfaceC0865pjKwUGX5 = BinderC0730nj.kwUGX(parcel.readStrongBinder());
                int i8 = parcel.readInt();
                AbstractC0756o8.UgSSdblux(parcel);
                InterfaceC0587jo interfaceC0587joOpqCGLpaz = OpqCGLpaz(pXDHuMknLd6D13, string5, interfaceC0865pjKwUGX5, i8);
                parcel2.writeNoException();
                AbstractC0756o8.l844Z(parcel2, interfaceC0587joOpqCGLpaz);
                return true;
            case 13:
                PXDHu pXDHuMknLd6D14 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                c12 c12Var4 = (c12) AbstractC0756o8.whjgU(parcel, c12.CREATOR);
                String string6 = parcel.readString();
                InterfaceC0865pj interfaceC0865pjKwUGX6 = BinderC0730nj.kwUGX(parcel.readStrongBinder());
                int i9 = parcel.readInt();
                AbstractC0756o8.UgSSdblux(parcel);
                InterfaceC0692mi interfaceC0692miQKXwb9 = qKXwb9(pXDHuMknLd6D14, c12Var4, string6, interfaceC0865pjKwUGX6, i9);
                parcel2.writeNoException();
                AbstractC0756o8.l844Z(parcel2, interfaceC0692miQKXwb9);
                return true;
            case 14:
                PXDHu pXDHuMknLd6D15 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                InterfaceC0865pj interfaceC0865pjKwUGX7 = BinderC0730nj.kwUGX(parcel.readStrongBinder());
                int i10 = parcel.readInt();
                AbstractC0756o8.UgSSdblux(parcel);
                InterfaceC1019tp interfaceC1019tpKjEUYn = KjEUYn(pXDHuMknLd6D15, interfaceC0865pjKwUGX7, i10);
                parcel2.writeNoException();
                AbstractC0756o8.l844Z(parcel2, interfaceC1019tpKjEUYn);
                return true;
            case 15:
                PXDHu pXDHuMknLd6D16 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                InterfaceC0865pj interfaceC0865pjKwUGX8 = BinderC0730nj.kwUGX(parcel.readStrongBinder());
                int i11 = parcel.readInt();
                AbstractC0756o8.UgSSdblux(parcel);
                InterfaceC0904ql interfaceC0904qlZvcCxQJ = ZvcCxQJ(pXDHuMknLd6D16, interfaceC0865pjKwUGX8, i11);
                parcel2.writeNoException();
                AbstractC0756o8.l844Z(parcel2, interfaceC0904qlZvcCxQJ);
                return true;
            case 16:
                PXDHu pXDHuMknLd6D17 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                InterfaceC0865pj interfaceC0865pjKwUGX9 = BinderC0730nj.kwUGX(parcel.readStrongBinder());
                int i12 = parcel.readInt();
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.h5.client.IH5AdsEventListener");
                    c0691mh = iInterfaceQueryLocalInterface instanceof C0691mh ? (C0691mh) iInterfaceQueryLocalInterface : new C0691mh(strongBinder, "com.google.android.gms.ads.internal.h5.client.IH5AdsEventListener", 4);
                }
                AbstractC0756o8.UgSSdblux(parcel);
                Context context2 = (Context) Pb4JcqXq.VyNX2(pXDHuMknLd6D17);
                C0338cv c0338cv2 = C0338cv.f6rOkeW(context2, interfaceC0865pjKwUGX9, i12).whjgU;
                context2.getClass();
                c0691mh.getClass();
                ua0 ua0Var = (ua0) new C0557iv(c0338cv2, context2, c0691mh).l844Z.ul9uLJUM();
                parcel2.writeNoException();
                AbstractC0756o8.l844Z(parcel2, ua0Var);
                return true;
            case 17:
                PXDHu pXDHuMknLd6D18 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                InterfaceC0865pj interfaceC0865pjKwUGX10 = BinderC0730nj.kwUGX(parcel.readStrongBinder());
                int i13 = parcel.readInt();
                AbstractC0756o8.UgSSdblux(parcel);
                o60 o60VarXiLTFQbO = xiLTFQbO(pXDHuMknLd6D18, interfaceC0865pjKwUGX10, i13);
                parcel2.writeNoException();
                AbstractC0756o8.l844Z(parcel2, o60VarXiLTFQbO);
                return true;
            case 18:
                PXDHu pXDHuMknLd6D19 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                InterfaceC0865pj interfaceC0865pjKwUGX11 = BinderC0730nj.kwUGX(parcel.readStrongBinder());
                int i14 = parcel.readInt();
                AbstractC0756o8.UgSSdblux(parcel);
                InterfaceC0774oq interfaceC0774oqKZQH4xdDe = KZQH4xdDe(pXDHuMknLd6D19, interfaceC0865pjKwUGX11, i14);
                parcel2.writeNoException();
                AbstractC0756o8.l844Z(parcel2, interfaceC0774oqKZQH4xdDe);
                return true;
            default:
                return false;
        }
    }

    @Override // p000.InterfaceC0337cu
    public final InterfaceC1010tg JYMJURE(PXDHu pXDHu, String str, InterfaceC0865pj interfaceC0865pj, int i) {
        Context context = (Context) Pb4JcqXq.VyNX2(pXDHu);
        return new dh0(C0338cv.f6rOkeW(context, interfaceC0865pj, i), context, str);
    }

    @Override // p000.InterfaceC0337cu
    public final InterfaceC0726nf K54fJgGL(PXDHu pXDHu, PXDHu pXDHu2) {
        return new b60((FrameLayout) Pb4JcqXq.VyNX2(pXDHu), (FrameLayout) Pb4JcqXq.VyNX2(pXDHu2));
    }

    @Override // p000.InterfaceC0337cu
    public final InterfaceC0774oq KZQH4xdDe(PXDHu pXDHu, InterfaceC0865pj interfaceC0865pj, int i) {
        return (cr0) C0338cv.f6rOkeW((Context) Pb4JcqXq.VyNX2(pXDHu), interfaceC0865pj, i).Nz1TwXGk.ul9uLJUM();
    }

    @Override // p000.InterfaceC0337cu
    public final InterfaceC1019tp KjEUYn(PXDHu pXDHu, InterfaceC0865pj interfaceC0865pj, int i) {
        return (gRs0vE) C0338cv.f6rOkeW((Context) Pb4JcqXq.VyNX2(pXDHu), interfaceC0865pj, i).UhKhm3qDn.ul9uLJUM();
    }

    @Override // p000.InterfaceC0337cu
    public final InterfaceC0587jo OpqCGLpaz(PXDHu pXDHu, String str, InterfaceC0865pj interfaceC0865pj, int i) {
        Context context = (Context) Pb4JcqXq.VyNX2(pXDHu);
        C0338cv c0338cv = C0338cv.f6rOkeW(context, interfaceC0865pj, i).whjgU;
        context.getClass();
        return (wm0) ((or1) new y40(c0338cv, context, str).QVd7WzeM).ul9uLJUM();
    }

    @Override // p000.InterfaceC0337cu
    public final InterfaceC0904ql ZvcCxQJ(PXDHu pXDHu, InterfaceC0865pj interfaceC0865pj, int i) {
        return (he0) C0338cv.f6rOkeW((Context) Pb4JcqXq.VyNX2(pXDHu), interfaceC0865pj, i).vnhhF08tq.ul9uLJUM();
    }

    @Override // p000.InterfaceC0337cu
    public final InterfaceC0692mi hlInMcT9v(PXDHu pXDHu, c12 c12Var, String str, InterfaceC0865pj interfaceC0865pj, int i) {
        Context context = (Context) Pb4JcqXq.VyNX2(pXDHu);
        C0338cv c0338cv = C0338cv.f6rOkeW(context, interfaceC0865pj, i).whjgU;
        context.getClass();
        c12Var.getClass();
        str.getClass();
        return (kh0) new C0668lv(c0338cv, context, str, c12Var).f6rOkeW.ul9uLJUM();
    }

    @Override // p000.InterfaceC0337cu
    public final InterfaceC0692mi qKXwb9(PXDHu pXDHu, c12 c12Var, String str, InterfaceC0865pj interfaceC0865pj, int i) {
        Context context = (Context) Pb4JcqXq.VyNX2(pXDHu);
        C0338cv c0338cv = C0338cv.f6rOkeW(context, interfaceC0865pj, i).whjgU;
        str.getClass();
        context.getClass();
        qr1 qr1VarF6rOkeW = qr1.f6rOkeW(context);
        qr1 qr1VarF6rOkeW2 = qr1.f6rOkeW(str);
        or1 or1Var = c0338cv.s58UT5AXy;
        im0 im0Var = new im0(qr1VarF6rOkeW, or1Var, c0338cv.f8UnRI8, 0);
        or1 or1VarF6rOkeW = or1.f6rOkeW(new kj0(or1Var, 10));
        or1 or1Var2 = c0338cv.ezDzCv6;
        qr1 qr1Var = c0338cv.IexGxNR;
        C1135wu c1135wu = c0338cv.pCMOplmOO;
        return (tl0) or1.f6rOkeW(new l00(qr1Var, qr1VarF6rOkeW, qr1VarF6rOkeW2, or1.f6rOkeW(new C1026tw(qr1VarF6rOkeW, or1Var2, qr1Var, im0Var, or1VarF6rOkeW, c1135wu)), or1VarF6rOkeW, c1135wu, c0338cv.yzolvGg)).ul9uLJUM();
    }

    @Override // p000.InterfaceC0337cu
    public final InterfaceC0692mi u1FG3qB(PXDHu pXDHu, c12 c12Var, String str, InterfaceC0865pj interfaceC0865pj, int i) {
        Context context = (Context) Pb4JcqXq.VyNX2(pXDHu);
        C0338cv c0338cv = C0338cv.f6rOkeW(context, interfaceC0865pj, i).whjgU;
        context.getClass();
        c12Var.getClass();
        str.getClass();
        qr1 qr1VarF6rOkeW = qr1.f6rOkeW(context);
        qr1 qr1VarF6rOkeW2 = qr1.f6rOkeW(c12Var);
        or1 or1Var = c0338cv.yzolvGg;
        or1 or1VarF6rOkeW = or1.f6rOkeW(new C0038aw(or1Var, 27));
        vl0 vl0Var = (vl0) or1.f6rOkeW(new l00(qr1VarF6rOkeW, c0338cv.ezDzCv6, qr1VarF6rOkeW2, c0338cv.IexGxNR, or1VarF6rOkeW, or1.f6rOkeW(gFtJR2g0.UgSSdblux), or1.f6rOkeW(SupportA05t2pmh_a6ff8b.HFMOOd6dn))).ul9uLJUM();
        hh0 hh0Var = (hh0) or1VarF6rOkeW.ul9uLJUM();
        vQk05GH vqk05gh = c0338cv.f6rOkeW.f6rOkeW;
        ucfY3hUbt.lfEweIeJ(vqk05gh);
        return new fh0(context, c12Var, str, vl0Var, hh0Var, vqk05gh, (da0) or1Var.ul9uLJUM());
    }

    @Override // p000.InterfaceC0337cu
    public final o60 xiLTFQbO(PXDHu pXDHu, InterfaceC0865pj interfaceC0865pj, int i) {
        return (zb0) C0338cv.f6rOkeW((Context) Pb4JcqXq.VyNX2(pXDHu), interfaceC0865pj, i).wG8XtF.ul9uLJUM();
    }

    @Override // p000.InterfaceC0337cu
    public final InterfaceC0868pm zzf(PXDHu pXDHu) {
        Activity activity = (Activity) Pb4JcqXq.VyNX2(pXDHu);
        AdOverlayInfoParcel adOverlayInfoParcelF6rOkeW = AdOverlayInfoParcel.f6rOkeW(activity.getIntent());
        if (adOverlayInfoParcelF6rOkeW == null) {
            return new qPOQV9uC(activity, 4);
        }
        int i = adOverlayInfoParcelF6rOkeW.rj2oTU;
        if (i == 1) {
            return new qPOQV9uC(activity, 3);
        }
        if (i == 2) {
            return new qPOQV9uC(activity, 1);
        }
        if (i == 3) {
            return new qPOQV9uC(activity, 2);
        }
        if (i != 4) {
            return i != 5 ? new qPOQV9uC(activity, 4) : new qPOQV9uC(activity, 0);
        }
        return new pkIr2G(activity, adOverlayInfoParcelF6rOkeW);
    }
}
