package support;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class SupportK9ollg_c44464 {
    public volatile ServiceConnectionC0548il AAWjF6fH;
    public volatile lrnaTp ADIKda;
    public final Context HFMOOd6dn;
    public final C0050b7 JDp16;
    public boolean K9OlLG;
    public boolean LjzdkTaiR;
    public boolean LyrUgTu;
    public boolean O6GpiiET;
    public boolean QVd7WzeM;
    public volatile NcFkgVSma UgSSdblux;
    public boolean VqSO4Lt;
    public ExecutorService YjE2wtb2;
    public AbstractC0552ip efpUr;
    public final String ezDzCv6;
    public boolean kYyJL6z;
    public final boolean nccOKIk2y;
    public final RunnableTask_1abf78 pCMOplmOO;
    public boolean qLct9R1Ik;
    public boolean rGxYDgGQl;
    public boolean rj2oTU;
    public final SupportJdp16_a28fab u7AVZt5;
    public final String ul9uLJUM;
    public boolean v1apS;
    public final Long wDcZsq;
    public volatile cIa0MIvb wG8XtF;
    public boolean wZgCypW;
    public boolean yzolvGg;
    public final Object f6rOkeW = new Object();
    public volatile int whjgU = 0;
    public final Handler l844Z = new Handler(Looper.getMainLooper());
    public int ETXmI = 0;

    public SupportK9ollg_c44464(SupportJdp16_a28fab gyozq72ao, Context context, SupportUgssdblux_0a7f2d zrEd35, SupportF6rokew_bb5aaf ypkvh) {
        int i = AbstractC0552ip.QVd7WzeM;
        this.efpUr = C0950ru.qLct9R1Ik;
        long jNextLong = new Random().nextLong();
        this.wDcZsq = Long.valueOf(jNextLong);
        this.JDp16 = AbstractC0499h8.f6rOkeW;
        this.ezDzCv6 = "9.1.0";
        String strYzolvGg = yzolvGg();
        this.ul9uLJUM = strYzolvGg;
        this.HFMOOd6dn = context.getApplicationContext();
        mu1 mu1VarNccOKIk2y = nu1.nccOKIk2y();
        mu1VarNccOKIk2y.pCMOplmOO();
        if (strYzolvGg != null) {
            mu1VarNccOKIk2y.whjgU();
            nu1.u7AVZt5((nu1) mu1VarNccOKIk2y.AAWjF6fH, strYzolvGg);
        }
        mu1VarNccOKIk2y.HFMOOd6dn(this.HFMOOd6dn.getPackageName());
        mu1VarNccOKIk2y.whjgU();
        nu1.wDcZsq((nu1) mu1VarNccOKIk2y.AAWjF6fH, jNextLong);
        boolean z = ypkvh.ul9uLJUM;
        mu1VarNccOKIk2y.whjgU();
        nu1.LjzdkTaiR((nu1) mu1VarNccOKIk2y.AAWjF6fH, z);
        mu1VarNccOKIk2y.ezDzCv6(Build.VERSION.SDK_INT);
        mu1VarNccOKIk2y.UgSSdblux();
        VqSO4Lt(mu1VarNccOKIk2y, context);
        try {
            mu1VarNccOKIk2y.ul9uLJUM(this.HFMOOd6dn.getPackageManager().getPackageInfo(this.HFMOOd6dn.getPackageName(), 0).versionCode);
        } catch (Throwable unused) {
            AbstractC1163xl.pCMOplmOO("BillingClient");
        }
        this.pCMOplmOO = new RunnableTask_1abf78(this.HFMOOd6dn, (nu1) mu1VarNccOKIk2y.f6rOkeW());
        if (zrEd35 == null) {
            int i2 = AbstractC1163xl.f6rOkeW;
            Log.isLoggable("BillingClient", 5);
        }
        this.UgSSdblux = new NcFkgVSma(this.HFMOOd6dn, zrEd35, this.pCMOplmOO);
        this.u7AVZt5 = gyozq72ao;
        this.HFMOOd6dn.getPackageName();
        this.nccOKIk2y = ypkvh.ul9uLJUM;
    }

    public static void K9OlLG(SupportK9ollg_c44464 rcvrrkq, int i) {
        if (i != 0) {
            rcvrrkq.efpUr(0);
            return;
        }
        synchronized (rcvrrkq.f6rOkeW) {
            try {
                if (rcvrrkq.whjgU == 3) {
                    return;
                }
                rcvrrkq.efpUr(2);
                NcFkgVSma ncFkgVSma = rcvrrkq.UgSSdblux != null ? rcvrrkq.UgSSdblux : null;
                if (ncFkgVSma != null) {
                    boolean z = rcvrrkq.O6GpiiET;
                    IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                    IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                    intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                    ncFkgVSma.whjgU = z;
                    b62 b62Var = (b62) ncFkgVSma.UgSSdblux;
                    Context context = (Context) ncFkgVSma.ezDzCv6;
                    b62Var.f6rOkeW(context, intentFilter2);
                    boolean z2 = ncFkgVSma.whjgU;
                    b62 b62Var2 = (b62) ncFkgVSma.l844Z;
                    if (!z2) {
                        b62Var2.f6rOkeW(context, intentFilter);
                        return;
                    }
                    synchronized (b62Var2) {
                        try {
                            if (b62Var2.f6rOkeW) {
                                return;
                            }
                            if (Build.VERSION.SDK_INT >= 33) {
                                context.registerReceiver(b62Var2, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != b62Var2.whjgU ? 4 : 2);
                            } else {
                                context.registerReceiver(b62Var2, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                            }
                            b62Var2.f6rOkeW = true;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static Future UgSSdblux(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future futureSubmit = executorService.submit(callable);
            handler.postDelayed(new z71(futureSubmit, 18, runnable), (long) (j * 0.95d));
            return futureSubmit;
        } catch (Exception unused) {
            AbstractC1163xl.pCMOplmOO("BillingClient");
            return null;
        }
    }

    public static final void VqSO4Lt(mu1 mu1Var, Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                int i = (int) (memoryInfo.totalMem / 1048576);
                mu1Var.whjgU();
                nu1.v1apS((nu1) mu1Var.AAWjF6fH, i);
                String str = Build.BRAND;
                mu1Var.whjgU();
                nu1.qLct9R1Ik((nu1) mu1Var.AAWjF6fH);
                String str2 = Build.MODEL;
                mu1Var.whjgU();
                nu1.O6GpiiET((nu1) mu1Var.AAWjF6fH);
                String str3 = Build.MANUFACTURER;
                mu1Var.whjgU();
                nu1.rGxYDgGQl((nu1) mu1Var.AAWjF6fH);
                String str4 = Build.FINGERPRINT;
                mu1Var.whjgU();
                nu1.rj2oTU((nu1) mu1Var.AAWjF6fH);
            }
        } catch (RuntimeException unused) {
            AbstractC1163xl.pCMOplmOO("BillingClient");
        }
    }

    public static /* bridge */ /* synthetic */ void wZgCypW(SupportK9ollg_c44464 rcvrrkq, int i) {
        rcvrrkq.ETXmI = i;
        rcvrrkq.kYyJL6z = i >= 28;
        rcvrrkq.LjzdkTaiR = i >= 26;
        rcvrrkq.v1apS = i >= 24;
        rcvrrkq.O6GpiiET = i >= 21;
        rcvrrkq.rGxYDgGQl = i >= 20;
        rcvrrkq.rj2oTU = i >= 19;
        rcvrrkq.qLct9R1Ik = i >= 17;
        rcvrrkq.VqSO4Lt = i >= 16;
        rcvrrkq.K9OlLG = i >= 15;
        rcvrrkq.wZgCypW = i >= 14;
        rcvrrkq.LyrUgTu = i >= 9;
        rcvrrkq.yzolvGg = i >= 6;
    }

    public static String yzolvGg() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public final BemFWjc AAWjF6fH() {
        int[] iArr = {0, 3};
        synchronized (this.f6rOkeW) {
            for (int i = 0; i < 2; i++) {
                if (this.whjgU == iArr[i]) {
                    return l20.AAWjF6fH;
                }
            }
            return l20.pCMOplmOO;
        }
    }

    public final BemFWjc ADIKda(int i) {
        AbstractC1163xl.HFMOOd6dn("BillingClient", "Service connection is valid. No need to re-initialize.");
        it1 it1VarVqSO4Lt = lt1.VqSO4Lt();
        it1VarVqSO4Lt.whjgU();
        lt1.K9OlLG((lt1) it1VarVqSO4Lt.AAWjF6fH, 6);
        bw1 bw1VarK9OlLG = ew1.K9OlLG();
        bw1VarK9OlLG.whjgU();
        ew1.O6GpiiET((ew1) bw1VarK9OlLG.AAWjF6fH);
        bw1VarK9OlLG.ezDzCv6(i > 0);
        bw1VarK9OlLG.ul9uLJUM(i);
        it1VarVqSO4Lt.whjgU();
        lt1.O6GpiiET((lt1) it1VarVqSO4Lt.AAWjF6fH, (ew1) bw1VarK9OlLG.f6rOkeW());
        u7AVZt5((lt1) it1VarVqSO4Lt.f6rOkeW());
        return l20.ADIKda;
    }

    public final void ETXmI() {
        if (TextUtils.isEmpty(null)) {
            this.HFMOOd6dn.getPackageName();
        }
    }

    public final Handler HFMOOd6dn() {
        return Looper.myLooper() == null ? this.l844Z : new Handler(Looper.myLooper());
    }

    public final boolean JDp16() {
        boolean z;
        synchronized (this.f6rOkeW) {
            try {
                z = false;
                if (this.whjgU == 2 && this.ADIKda != null && this.AAWjF6fH != null) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final void LjzdkTaiR(int i, BemFWjc bemFWjc, String str, long j, boolean z) {
        try {
            int i2 = j00.f6rOkeW;
            try {
                this.pCMOplmOO.JDp16(j00.whjgU(i, 2, bemFWjc, str, vt1.BROADCAST_ACTION_UNSPECIFIED), this.ETXmI, j, z);
            } catch (Throwable unused) {
                AbstractC1163xl.pCMOplmOO("BillingClient");
            }
        } catch (Throwable unused2) {
            AbstractC1163xl.pCMOplmOO("BillingClient");
        }
    }

    public final void LyrUgTu(UCRH6ME ucrh6me, BemFWjc bemFWjc, int i, Exception exc) {
        AbstractC1163xl.pCMOplmOO("BillingClient");
        O6GpiiET(i, 3, bemFWjc, j00.f6rOkeW(exc));
        ucrh6me.LjzdkTaiR(bemFWjc);
    }

    public final void O6GpiiET(int i, int i2, BemFWjc bemFWjc, String str) {
        try {
            int i3 = j00.f6rOkeW;
            kYyJL6z(j00.whjgU(i, i2, bemFWjc, str, vt1.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable unused) {
            AbstractC1163xl.pCMOplmOO("BillingClient");
        }
    }

    public final i30 QVd7WzeM(int i) {
        if (!this.nccOKIk2y || JDp16()) {
            AbstractC1163xl.HFMOOd6dn("BillingClient", "Already connected or not opted into auto reconnection.");
            return new s20(l20.ADIKda);
        }
        mz1 mz1Var = new mz1();
        mz1Var.ezDzCv6 = new j42();
        g32 g32Var = new g32(mz1Var);
        mz1Var.whjgU = g32Var;
        mz1Var.f6rOkeW = SupportA05t2pmh_fdcd92.class;
        try {
            wG8XtF(new RunnableTask_1abf78(this, mz1Var, false, 18), i);
            mz1Var.f6rOkeW = "reconnectIfNeeded";
            return g32Var;
        } catch (Exception e) {
            g32Var.f6rOkeW(e);
            return g32Var;
        }
    }

    public final void YjE2wtb2() {
        synchronized (this.f6rOkeW) {
            if (this.AAWjF6fH != null) {
                try {
                    try {
                        this.HFMOOd6dn.unbindService(this.AAWjF6fH);
                        this.ADIKda = null;
                        this.AAWjF6fH = null;
                    } catch (Throwable th) {
                        this.ADIKda = null;
                        this.AAWjF6fH = null;
                        throw th;
                    }
                } catch (Throwable unused) {
                    AbstractC1163xl.pCMOplmOO("BillingClient");
                    this.ADIKda = null;
                    this.AAWjF6fH = null;
                }
            }
        }
    }

    public final void efpUr(int i) {
        String str;
        String str2;
        synchronized (this.f6rOkeW) {
            try {
                if (this.whjgU == 3) {
                    return;
                }
                int i2 = this.whjgU;
                if (i2 == 0) {
                    str = "DISCONNECTED";
                } else if (i2 != 1) {
                    str = i2 != 2 ? "CLOSED" : "CONNECTED";
                } else {
                    str = "CONNECTING";
                }
                if (i == 0) {
                    str2 = "DISCONNECTED";
                } else if (i != 1) {
                    str2 = i != 2 ? "CLOSED" : "CONNECTED";
                } else {
                    str2 = "CONNECTING";
                }
                AbstractC1163xl.HFMOOd6dn("BillingClient", "Setting clientState from " + str + " to " + str2);
                this.whjgU = i;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void ezDzCv6(rg0 rg0Var, ld9AgrP2i ld9agrp2i) {
        if (UgSSdblux(new Vf3bI(6, this, ld9agrp2i, rg0Var), 30000L, new d10(this, 20, ld9agrp2i), HFMOOd6dn(), l844Z()) == null) {
            BemFWjc bemFWjcAAWjF6fH = AAWjF6fH();
            rj2oTU(25, 7, bemFWjcAAWjF6fH);
            C0940rk c0940rk = AbstractC0622km.AAWjF6fH;
            C0701mr c0701mr = C0701mr.yzolvGg;
            bemFWjcAAWjF6fH.getClass();
            fPHcPXCO fphcpxco = (fPHcPXCO) ld9agrp2i.AAWjF6fH;
            if (fphcpxco.qLct9R1Ik() instanceof xOWCxum) {
                fphcpxco.resumeWith(new SupportEquals_80e020(bemFWjcAAWjF6fH, c0701mr));
            }
        }
    }

    public void f6rOkeW(z81 z81Var, UCRH6ME ucrh6me) {
        if (UgSSdblux(new Vf3bI(3, this, ucrh6me, z81Var), 30000L, new d10(this, 14, ucrh6me), HFMOOd6dn(), l844Z()) == null) {
            BemFWjc bemFWjcAAWjF6fH = AAWjF6fH();
            rj2oTU(25, 3, bemFWjcAAWjF6fH);
            ucrh6me.LjzdkTaiR(bemFWjcAAWjF6fH);
        }
    }

    public final void kYyJL6z(ft1 ft1Var) {
        try {
            RunnableTask_1abf78 c1164xm = this.pCMOplmOO;
            int i = this.ETXmI;
            c1164xm.getClass();
            try {
                mu1 mu1Var = (mu1) ((nu1) c1164xm.AAWjF6fH).ETXmI();
                mu1Var.whjgU();
                nu1.YjE2wtb2((nu1) mu1Var.AAWjF6fH, i);
                c1164xm.AAWjF6fH = (nu1) mu1Var.f6rOkeW();
                c1164xm.LyrUgTu(ft1Var);
            } catch (Throwable unused) {
                AbstractC1163xl.pCMOplmOO("BillingLogger");
            }
        } catch (Throwable unused2) {
            AbstractC1163xl.pCMOplmOO("BillingClient");
        }
    }

    public final synchronized ExecutorService l844Z() {
        try {
            if (this.YjE2wtb2 == null) {
                this.YjE2wtb2 = Executors.newFixedThreadPool(AbstractC1163xl.f6rOkeW, new ThreadFactoryC1000t6(this));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.YjE2wtb2;
    }

    public final void nccOKIk2y(int i, int i2, BemFWjc bemFWjc) {
        try {
            int i3 = j00.f6rOkeW;
            ct1 ct1Var = (ct1) j00.whjgU(i, 6, bemFWjc, null, vt1.BROADCAST_ACTION_UNSPECIFIED).ETXmI();
            bw1 bw1VarK9OlLG = ew1.K9OlLG();
            bw1VarK9OlLG.ezDzCv6(i2 > 0);
            bw1VarK9OlLG.ul9uLJUM(i2);
            ct1Var.ul9uLJUM(bw1VarK9OlLG);
            kYyJL6z((ft1) ct1Var.f6rOkeW());
        } catch (Throwable unused) {
            AbstractC1163xl.pCMOplmOO("BillingClient");
        }
    }

    public final C1105w0 pCMOplmOO(BemFWjc bemFWjc, int i, Exception exc) {
        AbstractC1163xl.pCMOplmOO("BillingClient");
        O6GpiiET(i, 7, bemFWjc, j00.f6rOkeW(exc));
        return new C1105w0(bemFWjc.f6rOkeW, bemFWjc.ezDzCv6, new ArrayList(), new ArrayList());
    }

    public final khwFzL qLct9R1Ik(BemFWjc bemFWjc, int i, Exception exc) {
        O6GpiiET(i, 9, bemFWjc, j00.f6rOkeW(exc));
        AbstractC1163xl.pCMOplmOO("BillingClient");
        return new khwFzL((Object) bemFWjc, (Object) null, false, 22);
    }

    public final void rDKpR1(BemFWjc bemFWjc) {
        if (Thread.interrupted()) {
            return;
        }
        this.l844Z.post(new z71(this, 15, bemFWjc));
    }

    public final void rGxYDgGQl(int i, BemFWjc bemFWjc, long j) {
        try {
            int i2 = j00.f6rOkeW;
            try {
                this.pCMOplmOO.u7AVZt5(j00.whjgU(i, 2, bemFWjc, null, vt1.BROADCAST_ACTION_UNSPECIFIED), this.ETXmI, j);
            } catch (Throwable unused) {
                AbstractC1163xl.pCMOplmOO("BillingClient");
            }
        } catch (Throwable unused2) {
            AbstractC1163xl.pCMOplmOO("BillingClient");
        }
    }

    public final void rj2oTU(int i, int i2, BemFWjc bemFWjc) {
        try {
            int i3 = j00.f6rOkeW;
            kYyJL6z(j00.whjgU(i, i2, bemFWjc, null, vt1.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable unused) {
            AbstractC1163xl.pCMOplmOO("BillingClient");
        }
    }

    public final void u7AVZt5(lt1 lt1Var) {
        try {
            RunnableTask_1abf78 c1164xm = this.pCMOplmOO;
            int i = this.ETXmI;
            c1164xm.getClass();
            try {
                mu1 mu1Var = (mu1) ((nu1) c1164xm.AAWjF6fH).ETXmI();
                mu1Var.whjgU();
                nu1.YjE2wtb2((nu1) mu1Var.AAWjF6fH, i);
                nu1 nu1Var = (nu1) mu1Var.f6rOkeW();
                c1164xm.AAWjF6fH = nu1Var;
                try {
                    c1164xm.BeCsUfuE(lt1Var, nu1Var);
                } catch (Throwable unused) {
                    AbstractC1163xl.pCMOplmOO("BillingLogger");
                }
            } catch (Throwable unused2) {
                AbstractC1163xl.pCMOplmOO("BillingLogger");
            }
        } catch (Throwable unused3) {
            AbstractC1163xl.pCMOplmOO("BillingClient");
        }
    }

    public void ul9uLJUM(SupportLjzdktair_ea712e ts1Var) {
        wG8XtF(ts1Var, 0);
    }

    public final void v1apS(int i, BemFWjc bemFWjc, long j, boolean z) {
        try {
            int i2 = j00.f6rOkeW;
            try {
                this.pCMOplmOO.JDp16(j00.whjgU(i, 2, bemFWjc, null, vt1.BROADCAST_ACTION_UNSPECIFIED), this.ETXmI, j, z);
            } catch (Throwable unused) {
                AbstractC1163xl.pCMOplmOO("BillingClient");
            }
        } catch (Throwable unused2) {
            AbstractC1163xl.pCMOplmOO("BillingClient");
        }
    }

    public final boolean wDcZsq(long j) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        C0050b7 c0050b7 = this.JDp16;
        if (c0050b7 == null) {
            NetworkCallback_dd8298.HFMOOd6dn("ticker");
            return false;
        }
        long jRDKpR1 = c0050b7.rDKpR1();
        int i = SupportAawjf6fh_635ea6.ul9uLJUM;
        long jRDKpR2 = j;
        for (int i2 = 1; i2 <= i; i2++) {
            try {
                long jMax = Math.max(0L, jRDKpR2);
                if (jMax <= 0) {
                    int i3 = AbstractC1163xl.f6rOkeW;
                    Log.isLoggable("BillingClient", 5);
                    return JDp16();
                }
                int i4 = ((BemFWjc) QVd7WzeM(i2).get(jMax, timeUnit)).f6rOkeW;
                if (i4 == 0) {
                    AbstractC1163xl.HFMOOd6dn("BillingClient", "Reconnection succeeded with result: " + i4);
                    return JDp16();
                }
                int i5 = AbstractC1163xl.f6rOkeW;
                Log.isLoggable("BillingClient", 5);
                jRDKpR2 = j - (((c0050b7.rDKpR1() - jRDKpR1) + 0) / 1000000);
                long jPow = ((long) Math.pow(2.0d, i2 - 1)) * 1000;
                if (jRDKpR2 < jPow) {
                    Log.isLoggable("BillingClient", 5);
                    return JDp16();
                }
                if (i2 < i && jPow > 0) {
                    try {
                        Thread.sleep(jPow);
                        jRDKpR2 = j - (((c0050b7.rDKpR1() - jRDKpR1) + 0) / 1000000);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        AbstractC1163xl.pCMOplmOO("BillingClient");
                    }
                }
            } catch (Exception e) {
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                AbstractC1163xl.pCMOplmOO("BillingClient");
            }
        }
        int i6 = AbstractC1163xl.f6rOkeW;
        Log.isLoggable("BillingClient", 5);
        return JDp16();
    }

    public final void wG8XtF(cIa0MIvb cia0mivb, int i) {
        int i2;
        BemFWjc bemFWjcADIKda;
        BemFWjc bemFWjc;
        synchronized (this.f6rOkeW) {
            try {
                if (JDp16()) {
                    bemFWjcADIKda = ADIKda(i);
                } else {
                    if (this.whjgU == 1) {
                        int i3 = AbstractC1163xl.f6rOkeW;
                        Log.isLoggable("BillingClient", 5);
                        bemFWjc = l20.ul9uLJUM;
                        nccOKIk2y(37, i, bemFWjc);
                    } else if (this.whjgU == 3) {
                        int i4 = AbstractC1163xl.f6rOkeW;
                        Log.isLoggable("BillingClient", 5);
                        bemFWjc = l20.AAWjF6fH;
                        nccOKIk2y(38, i, bemFWjc);
                    } else {
                        efpUr(1);
                        if (i == 0) {
                            this.wG8XtF = cia0mivb;
                            i = 0;
                        }
                        YjE2wtb2();
                        AbstractC1163xl.HFMOOd6dn("BillingClient", "Starting in-app billing setup.");
                        this.AAWjF6fH = new ServiceConnectionC0548il(this, cia0mivb, i);
                        ServiceConnectionC0548il serviceConnectionC0548il = this.AAWjF6fH;
                        synchronized (serviceConnectionC0548il.l844Z.f6rOkeW) {
                            C0359df c0359df = serviceConnectionC0548il.whjgU;
                            c0359df.QVd7WzeM = 0L;
                            c0359df.AAWjF6fH = false;
                            c0359df.ezDzCv6();
                        }
                        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                        intent.setPackage("com.android.vending");
                        List<ResolveInfo> listQueryIntentServices = this.HFMOOd6dn.getPackageManager().queryIntentServices(intent, 0);
                        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                            i2 = 41;
                        } else {
                            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                            i2 = 40;
                            if (serviceInfo != null) {
                                String str = serviceInfo.packageName;
                                String str2 = serviceInfo.name;
                                if (!Objects.equals(str, "com.android.vending") || str2 == null) {
                                    Log.isLoggable("BillingClient", 5);
                                } else {
                                    ComponentName componentName = new ComponentName(str, str2);
                                    Intent intent2 = new Intent(intent);
                                    intent2.setComponent(componentName);
                                    intent2.putExtra("playBillingLibraryVersion", this.ezDzCv6);
                                    synchronized (this.f6rOkeW) {
                                        try {
                                            if (this.whjgU == 2) {
                                                bemFWjcADIKda = ADIKda(i);
                                            } else if (this.whjgU != 1) {
                                                Log.isLoggable("BillingClient", 5);
                                                bemFWjc = l20.AAWjF6fH;
                                                nccOKIk2y(105, i, bemFWjc);
                                            } else {
                                                ServiceConnectionC0548il serviceConnectionC0548il2 = this.AAWjF6fH;
                                                if ((i <= 0 || Build.VERSION.SDK_INT < 29) ? this.HFMOOd6dn.bindService(intent2, serviceConnectionC0548il2, 1) : this.HFMOOd6dn.bindService(intent2, 1, l844Z(), serviceConnectionC0548il2)) {
                                                    AbstractC1163xl.HFMOOd6dn("BillingClient", "Service was bonded successfully.");
                                                    bemFWjcADIKda = null;
                                                } else {
                                                    Log.isLoggable("BillingClient", 5);
                                                    i2 = 39;
                                                }
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                            } else {
                                Log.isLoggable("BillingClient", 5);
                            }
                        }
                        efpUr(0);
                        AbstractC1163xl.HFMOOd6dn("BillingClient", "Billing service unavailable on device.");
                        BemFWjc bemFWjc2 = l20.whjgU;
                        nccOKIk2y(i2, i, bemFWjc2);
                        bemFWjcADIKda = bemFWjc2;
                    }
                    bemFWjcADIKda = bemFWjc;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (bemFWjcADIKda != null) {
            cia0mivb.l844Z(bemFWjcADIKda);
        }
    }

    /* JADX WARN: Code duplicated, block: B:140:0x030a A[EDGE_INSN: B:140:0x030a->B:108:0x024e BREAK  A[LOOP:6: B:102:0x021a->B:120:0x0296]] */
    /* JADX WARN: Code duplicated, block: B:143:0x0312  */
    /* JADX WARN: Code duplicated, block: B:145:0x0321  */
    /* JADX WARN: Code duplicated, block: B:147:0x032b  */
    /* JADX WARN: Code duplicated, block: B:149:0x0362  */
    /* JADX WARN: Code duplicated, block: B:150:0x036a  */
    /* JADX WARN: Code duplicated, block: B:153:0x0372  */
    /* JADX WARN: Code duplicated, block: B:156:0x037d  */
    /* JADX WARN: Code duplicated, block: B:159:0x039c  */
    /* JADX WARN: Code duplicated, block: B:162:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:165:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:168:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:170:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:174:0x03f3 A[LOOP:2: B:172:0x03ed->B:174:0x03f3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:177:0x0403  */
    /* JADX WARN: Code duplicated, block: B:180:0x0426  */
    /* JADX WARN: Code duplicated, block: B:182:0x0449  */
    /* JADX WARN: Code duplicated, block: B:184:0x044f  */
    /* JADX WARN: Code duplicated, block: B:187:0x045b  */
    /* JADX WARN: Code duplicated, block: B:189:0x0477  */
    /* JADX WARN: Code duplicated, block: B:191:0x0485  */
    /* JADX WARN: Code duplicated, block: B:193:0x0492  */
    /* JADX WARN: Code duplicated, block: B:194:0x0495  */
    /* JADX WARN: Code duplicated, block: B:196:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:199:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:201:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:216:0x052c A[EDGE_INSN: B:216:0x052c->B:217:0x052e BREAK  A[LOOP:4: B:209:0x0504->B:215:0x0527]] */
    /* JADX WARN: Code duplicated, block: B:219:0x0534  */
    /* JADX WARN: Code duplicated, block: B:221:0x0539  */
    /* JADX WARN: Code duplicated, block: B:225:0x0568  */
    /* JADX WARN: Code duplicated, block: B:228:0x0573  */
    /* JADX WARN: Code duplicated, block: B:231:0x057e  */
    /* JADX WARN: Code duplicated, block: B:234:0x0589  */
    /* JADX WARN: Code duplicated, block: B:243:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:245:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:248:0x05da  */
    /* JADX WARN: Code duplicated, block: B:251:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:252:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:254:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:260:0x0621  */
    /* JADX WARN: Code duplicated, block: B:262:0x0625  */
    /* JADX WARN: Code duplicated, block: B:267:0x0632  */
    /* JADX WARN: Code duplicated, block: B:269:0x0636 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:271:0x063b  */
    /* JADX WARN: Code duplicated, block: B:273:0x063f  */
    /* JADX WARN: Code duplicated, block: B:274:0x0642  */
    /* JADX WARN: Code duplicated, block: B:276:0x065e  */
    /* JADX WARN: Code duplicated, block: B:294:0x069f A[Catch: Exception -> 0x0688, CancellationException -> 0x068b, TimeoutException -> 0x068e, TryCatch #10 {CancellationException -> 0x068b, TimeoutException -> 0x068e, Exception -> 0x0688, blocks: (B:280:0x0681, B:294:0x069f, B:296:0x06bb, B:322:0x0733, B:318:0x071c, B:309:0x06f1, B:330:0x0741), top: B:360:0x0678 }] */
    /* JADX WARN: Code duplicated, block: B:296:0x06bb A[Catch: Exception -> 0x0688, CancellationException -> 0x068b, TimeoutException -> 0x068e, TRY_LEAVE, TryCatch #10 {CancellationException -> 0x068b, TimeoutException -> 0x068e, Exception -> 0x0688, blocks: (B:280:0x0681, B:294:0x069f, B:296:0x06bb, B:322:0x0733, B:318:0x071c, B:309:0x06f1, B:330:0x0741), top: B:360:0x0678 }] */
    /* JADX WARN: Code duplicated, block: B:298:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:301:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:302:0x06da A[Catch: all -> 0x06ea, TryCatch #5 {all -> 0x06ea, blocks: (B:299:0x06d1, B:302:0x06da, B:304:0x06de, B:307:0x06ec), top: B:349:0x06d1 }] */
    /* JADX WARN: Code duplicated, block: B:304:0x06de A[Catch: all -> 0x06ea, TryCatch #5 {all -> 0x06ea, blocks: (B:299:0x06d1, B:302:0x06da, B:304:0x06de, B:307:0x06ec), top: B:349:0x06d1 }] */
    /* JADX WARN: Code duplicated, block: B:307:0x06ec A[Catch: all -> 0x06ea, TRY_LEAVE, TryCatch #5 {all -> 0x06ea, blocks: (B:299:0x06d1, B:302:0x06da, B:304:0x06de, B:307:0x06ec), top: B:349:0x06d1 }] */
    /* JADX WARN: Code duplicated, block: B:311:0x0705  */
    /* JADX WARN: Code duplicated, block: B:314:0x070b  */
    /* JADX WARN: Code duplicated, block: B:330:0x0741 A[Catch: Exception -> 0x0688, CancellationException -> 0x068b, TimeoutException -> 0x068e, TRY_LEAVE, TryCatch #10 {CancellationException -> 0x068b, TimeoutException -> 0x068e, Exception -> 0x0688, blocks: (B:280:0x0681, B:294:0x069f, B:296:0x06bb, B:322:0x0733, B:318:0x071c, B:309:0x06f1, B:330:0x0741), top: B:360:0x0678 }] */
    /* JADX WARN: Code duplicated, block: B:349:0x06d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:354:0x0710 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:358:0x067a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:374:0x0553 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r30v0, types: [java.lang.Object, SupportK9ollg_c44464] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r5v20, types: [long] */
    /* JADX WARN: Type inference failed for: r5v21, types: [long] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [VuecU] */
    /* JADX WARN: Type inference failed for: r6v8, types: [VuecU] */
    /* JADX WARN: Type inference failed for: r7v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v3, types: [boolean] */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:339:0x0799
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public p000.BemFWjc whjgU(android.app.Activity r31, final p000.dFMsijD r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1957
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: support.SupportK9ollg_c44464.whjgU(android.app.Activity, dFMsijD):BemFWjc");
    }

    public SupportK9ollg_c44464(SupportJdp16_a28fab gyozq72ao, Context context, SupportF6rokew_bb5aaf ypkvh) {
        int i = AbstractC0552ip.QVd7WzeM;
        this.efpUr = C0950ru.qLct9R1Ik;
        long jNextLong = new Random().nextLong();
        this.wDcZsq = Long.valueOf(jNextLong);
        this.JDp16 = AbstractC0499h8.f6rOkeW;
        this.ezDzCv6 = "9.1.0";
        String strYzolvGg = yzolvGg();
        this.ul9uLJUM = strYzolvGg;
        this.HFMOOd6dn = context.getApplicationContext();
        mu1 mu1VarNccOKIk2y = nu1.nccOKIk2y();
        mu1VarNccOKIk2y.pCMOplmOO();
        if (strYzolvGg != null) {
            mu1VarNccOKIk2y.whjgU();
            nu1.u7AVZt5((nu1) mu1VarNccOKIk2y.AAWjF6fH, strYzolvGg);
        }
        mu1VarNccOKIk2y.HFMOOd6dn(this.HFMOOd6dn.getPackageName());
        mu1VarNccOKIk2y.whjgU();
        nu1.wDcZsq((nu1) mu1VarNccOKIk2y.AAWjF6fH, jNextLong);
        boolean z = ypkvh.ul9uLJUM;
        mu1VarNccOKIk2y.whjgU();
        nu1.LjzdkTaiR((nu1) mu1VarNccOKIk2y.AAWjF6fH, z);
        mu1VarNccOKIk2y.ezDzCv6(Build.VERSION.SDK_INT);
        mu1VarNccOKIk2y.UgSSdblux();
        VqSO4Lt(mu1VarNccOKIk2y, context);
        try {
            mu1VarNccOKIk2y.ul9uLJUM(this.HFMOOd6dn.getPackageManager().getPackageInfo(this.HFMOOd6dn.getPackageName(), 0).versionCode);
        } catch (Throwable unused) {
            AbstractC1163xl.pCMOplmOO("BillingClient");
        }
        this.pCMOplmOO = new RunnableTask_1abf78(this.HFMOOd6dn, (nu1) mu1VarNccOKIk2y.f6rOkeW());
        int i2 = AbstractC1163xl.f6rOkeW;
        Log.isLoggable("BillingClient", 5);
        this.UgSSdblux = new NcFkgVSma(this.HFMOOd6dn, (SupportUgssdblux_0a7f2d) null, this.pCMOplmOO);
        this.u7AVZt5 = gyozq72ao;
        this.HFMOOd6dn.getPackageName();
        this.nccOKIk2y = ypkvh.ul9uLJUM;
    }
}
