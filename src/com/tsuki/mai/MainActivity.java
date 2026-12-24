package com.tsuki.mai;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import com.tsuki.mai.auth.AuthConfig;
import com.tsuki.mai.p006ui.CreditsBridge;
import com.tsuki.mai.p006ui.ThemeColorManager;
import com.tsuki.mai.p006ui.TsukiUiKit;
import com.tsuki.mai.playback.FrameStepManager;
import com.tsuki.mai.tools.LuminarTools;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import support.SupportAawjf6fh_c3b515;
import support.Support_4b3cd7;
import support.SupportA05t2pmh_485400;
import p000.C1140wz;
import support.SupportVjuisz15_385db8;
import support.SupportHfmood6dn_e3b0f0;
import support.SupportA05t2pmh_43dce3;
import support.Support_125995;
import support.SupportEtxmi_0ad8ed;
import support.SupportValueof_ac2982;
import support.RunnableTask_fc9528;
import support.SupportL844z_94e18d;
import p000.KfScriptEditorBridge;
import p000.LFDtkYYx;
import support.RunnableTask_ad25cb;
import support.SupportEquals_9f59ce;
import support.SupportClose_5590b1;
import support.SupportClose_f79fca;
import p000.QKMLIJF3;
import support.Support_205ba0;
import support.SupportCgcjahsiim_3c7454;
import support.SupportF6rokew_cc6f42;
import support.SupportA05t2pmh_3b707e;
import support.SupportF6rokew_f27e74;
import support.ViewClickListener_c7dba1;
import support.SupportUgssdblux_0a7f2d;
import support.SupportAawjf6fh_69b418;
import support.Support_7f8f8d;
import support.SupportCreate_72158d;
import support.ViewClickListener_7c92b1;
import support.RunnableTask_7d166c;
import support.NetworkCallback_2ac33d;
import support.SupportUgssdblux_cdbc66;
import support.SupportJdp16_a28fab;
import support.NetworkCallback_dd8298;
import support.RunnableTask_8a617f;
import support.Support_e7be89;
import support.SupportCgcjahsiim_8e8a49;
import support.SupportF6rokew_23f20d;
import support.SupportAawjf6fh_019c81;
import support.NetworkCallback_011370;
import support.SupportCgcjahsiim_3f2a06;
import support.SupportAawjf6fh_a91eb1;
import support.RunnableTask_a8c552;
import support.Support_02af34;
import support.SupportEzdzcv6_b7adf3;
import support.SupportAawjf6fh_694279;
import support.SupportOnconfigurationchang_6e848e;
import p000.qv0;
import support.SupportA05t2pmh_9846f2;
import support.SupportF6rokew_d49f70;
import support.SupportK9ollg_c44464;
import support.ViewClickListener_4eff5e;
import support.HandlerImpl_fcf564;
import support.SupportA05t2pmh_b33f7c;
import support.SupportCgcjahsiim_623f71;
import support.SupportHfmood6dn_cb52b9;
import support.SupportLjzdktair_ea712e;
import support.SupportAawjf6fh_913689;
import support.SupportF6rokew_bb5aaf;
import support.Support_082aa7;

/* JADX INFO: loaded from: classes3.dex */
public final class MainActivity extends TsukiMainBase {
    public static void GNJJJSAf(File file) {
        try {
            Process.setThreadPriority(10);
            Thread.sleep(3500L);
        } catch (Throwable unused) {
        }
        new RunnableTask_fc9528(file, 1).run();
    }

    @Override // com.tsuki.mai.TsukiMainBase, support.Activity_390153, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        Uri data;
        super.onActivityResult(i, i2, intent);
        if (KfScriptEditorBridge.onActivityResult(this, i, i2, intent)) {
            return;
        }
        Dialog dialog = SupportCgcjahsiim_8e8a49.VjuiSz15;
        if (i != 24446 || i2 != -1 || intent == null || (data = intent.getData()) == null) {
            return;
        }
        Activity activityGF9zmS4 = SupportCgcjahsiim_3f2a06.gF9zmS4();
        if (activityGF9zmS4 != null) {
            SupportCgcjahsiim_8e8a49.gF9zmS4(activityGF9zmS4, TsukiUiKit.GKq38MfC(null) ? "Mengimpor effect suite .kfpack..." : "Importing .kfpack effect suite...");
        }
        new Thread(new RunnableTask_ad25cb(6, data)).start();
    }

    @Override // com.tsuki.mai.TsukiMainBase, support.Activity_390153, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i;
        Uri data;
        int i2 = 3;
        super.onCreate(bundle);
        KfScriptEditorBridge.bindActivity(this);
        Context applicationContext = getApplicationContext();
        SupportCgcjahsiim_623f71.GKq38MfC(applicationContext);
        ThemeColorManager themeColorManager = ThemeColorManager.VjuiSz15;
        synchronized (ThemeColorManager.class) {
            ThemeColorManager themeColorManager2 = ThemeColorManager.VjuiSz15;
            int iUycxZ1sk = ThemeColorManager.UycxZ1sk(applicationContext);
            ThemeColorManager.UHRdfFZU = iUycxZ1sk;
            ThemeColorManager.RgszFzzQd(iUycxZ1sk);
            ThemeColorManager.GNJJJSAf = true;
            ThemeColorManager.VjuiSz15();
        }
        int i3 = 2;
        int i4 = 0;
        Support_205ba0 skjdi = null;
        if (!Support_e7be89.CGCJaHsiIM || applicationContext != null) {
            try {
                Math.max(1, Runtime.getRuntime().availableProcessors());
            } catch (Throwable unused) {
            }
            if (applicationContext != null) {
                try {
                    Object systemService = applicationContext.getSystemService("activity");
                    ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                    if (activityManager != null) {
                        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                        activityManager.getMemoryInfo(memoryInfo);
                        long j = memoryInfo.totalMem;
                        boolean zIsLowRamDevice = activityManager.isLowRamDevice();
                        if (j > 0) {
                            Support_e7be89.GKq38MfC = j;
                        }
                        long j2 = Support_e7be89.GKq38MfC;
                        if (zIsLowRamDevice || (j2 > 0 && j2 < 3774873600L)) {
                            i = 0;
                        } else if (j2 < 5368709120L) {
                            i = 1;
                        } else {
                            i = j2 < 7516192768L ? 2 : 3;
                        }
                        Support_e7be89.UHRdfFZU = i;
                        Support_e7be89.CGCJaHsiIM = true;
                    }
                } catch (Throwable unused2) {
                }
                if (!Support_e7be89.gF9zmS4) {
                    synchronized (Support_e7be89.VjuiSz15) {
                        if (!Support_e7be89.gF9zmS4) {
                            Context applicationContext2 = applicationContext.getApplicationContext();
                            if (applicationContext2 == null) {
                                applicationContext2 = applicationContext;
                            }
                            try {
                                applicationContext2.registerComponentCallbacks(new SupportOnconfigurationchang_6e848e());
                                Support_e7be89.gF9zmS4 = true;
                            } catch (Throwable unused3) {
                            }
                        }
                    }
                }
            }
        }
        Context applicationContext3 = getApplicationContext();
        Context context = applicationContext3;
        if (applicationContext3 == null) {
            context = this;
        }
        FrameStepManager.CGCJaHsiIM = context;
        ViewClickListener_c7dba1.sJLpDVHI(this);
        SupportCgcjahsiim_3f2a06.GKq38MfC(this);
        Intent intent = getIntent();
        if (intent != null && (data = intent.getData()) != null && SupportCgcjahsiim_3f2a06.c3kDDFvK3(this, data)) {
            SupportCgcjahsiim_8e8a49.gF9zmS4(this, "Importing plugin suite...");
            new Thread(new RunnableTask_ad25cb(6, data)).start();
        }
        SupportAawjf6fh_913689.ADIKda = AuthConfig.APP_VERSION;
        SupportAawjf6fh_913689.AAWjF6fH = 46;
        SupportAawjf6fh_913689.QVd7WzeM = "2026-12-12";
        Thread.setDefaultUncaughtExceptionHandler(new HandlerImpl_fcf564(applicationContext, Thread.getDefaultUncaughtExceptionHandler()));
        SupportA05t2pmh_9846f2.wZgCypW = applicationContext;
        if (SupportA05t2pmh_9846f2.K9OlLG == null) {
            SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("tsuki_settings", 0);
            String string = sharedPreferences.getString("gpuRenderer", null);
            if (string == null || SupportA05t2pmh_43dce3.M2b6zB(string)) {
                string = null;
            }
            if (string != null) {
                String string2 = sharedPreferences.getString("gpuVendor", "");
                if (string2 == null) {
                    string2 = "";
                }
                String string3 = sharedPreferences.getString("gpuVersion", "");
                if (string3 == null) {
                    string3 = "";
                }
                SupportA05t2pmh_9846f2.K9OlLG = new SupportEquals_9f59ce(string, string2, string3);
            }
        }
        HashSet hashSet = SupportF6rokew_23f20d.f6rOkeW;
        SupportAawjf6fh_a91eb1 mr6lo5i = SupportAawjf6fh_a91eb1.f6rOkeW;
        File file = new File(getCacheDir(), "waveforms");
        SupportAawjf6fh_a91eb1.ADIKda = file;
        SupportAawjf6fh_a91eb1.HFMOOd6dn.execute(new RunnableTask_fc9528(file, i4));
        SupportUgssdblux_cdbc66 gybog = SupportUgssdblux_cdbc66.f6rOkeW;
        File file2 = new File(getCacheDir(), "filmstrips");
        SupportUgssdblux_cdbc66.AAWjF6fH = file2;
        SupportUgssdblux_cdbc66.pCMOplmOO.execute(new RunnableTask_fc9528(file2, i3));
        File file3 = SupportHfmood6dn_e3b0f0.f6rOkeW;
        File file4 = new File(getCacheDir(), "optimized");
        File file5 = new File(file4, "v2");
        SupportHfmood6dn_e3b0f0.f6rOkeW = file5;
        SupportHfmood6dn_e3b0f0.ul9uLJUM.execute(new RunnableTask_7d166c(file4, 16, file5));
        SupportF6rokew_d49f70 rqxaqqJFnKp = SupportA05t2pmh_3b707e.jFnKp(applicationContext);
        SupportCgcjahsiim_3c7454.CGCJaHsiIM(rqxaqqJFnKp);
        File cacheDir = applicationContext.getCacheDir();
        SupportCgcjahsiim_3c7454.CGCJaHsiIM(cacheDir);
        File filesDir = applicationContext.getFilesDir();
        SupportCgcjahsiim_3c7454.CGCJaHsiIM(filesDir);
        Support_4b3cd7.f6rOkeW = new QKMLIJF3(rqxaqqJFnKp, cacheDir, filesDir);
        if (!(SupportAawjf6fh_019c81.ezDzCv6 instanceof SupportL844z_94e18d)) {
            SupportAawjf6fh_019c81.ezDzCv6 = new SupportL844z_94e18d(rqxaqqJFnKp);
        }
        LuminarTools.ensureInstalled(this);
        SupportHfmood6dn_cb52b9.whjgU.ul9uLJUM(this);
        SupportAawjf6fh_69b418 bw8tfpp = SupportEzdzcv6_b7adf3.f6rOkeW;
        NetworkCallback_2ac33d gugbw1my = SupportEzdzcv6_b7adf3.AAWjF6fH;
        gugbw1my.DeqBrqJkz();
        try {
            if (SupportEzdzcv6_b7adf3.ADIKda == null) {
                SharedPreferences sharedPreferences2 = applicationContext.getSharedPreferences("tsuki_entitlements", 0);
                SupportEzdzcv6_b7adf3.ADIKda = new qv0(sharedPreferences2);
                SupportEzdzcv6_b7adf3.l844Z = true;
                String string4 = sharedPreferences2.getString("pro_receipt", null);
                String string5 = string4 != null ? sharedPreferences2.getString("pro_signature", null) : null;
                SupportEzdzcv6_b7adf3.UgSSdblux = (string4 == null || string5 == null) ? new Support_082aa7("tsuki_pro_receipt", "tsuki_pro_signature") : new Support_082aa7(string4, string5);
                SupportEzdzcv6_b7adf3.HFMOOd6dn.AAWjF6fH(null, Long.valueOf(sharedPreferences2.getLong("verified_at", 0L)));
                SupportEzdzcv6_b7adf3.ezDzCv6();
            }
            gugbw1my.A05T2PMh();
            SupportUgssdblux_0a7f2d zrEd35 = SupportUgssdblux_0a7f2d.f6rOkeW;
            if (SupportUgssdblux_0a7f2d.ezDzCv6 == null) {
                SupportClose_f79fca nYQxJsd = Support_7f8f8d.f6rOkeW;
                NetworkCallback_011370.udFZ2CUi(SupportUgssdblux_0a7f2d.whjgU, SupportClose_5590b1.QVd7WzeM, null, new LFDtkYYx(applicationContext, skjdi, i4), 2);
                SupportF6rokew_bb5aaf ypkvh = new SupportF6rokew_bb5aaf(applicationContext);
                ypkvh.ezDzCv6 = zrEd35;
                SupportJdp16_a28fab gyozq72ao = new SupportJdp16_a28fab(i3);
                ypkvh.f6rOkeW = gyozq72ao;
                ypkvh.ul9uLJUM = true;
                SupportUgssdblux_0a7f2d zrEd36 = ypkvh.ezDzCv6;
                if (zrEd36 == null) {
                    NetworkCallback_dd8298.wZgCypW("Please provide a valid listener for purchases updates.");
                    return;
                }
                SupportK9ollg_c44464 c1140wz = ypkvh.f6rOkeW() ? new C1140wz(gyozq72ao, applicationContext, zrEd36, ypkvh) : new SupportK9ollg_c44464(gyozq72ao, applicationContext, zrEd36, ypkvh);
                SupportUgssdblux_0a7f2d.ezDzCv6 = c1140wz;
                SupportUgssdblux_0a7f2d.ul9uLJUM.AAWjF6fH(null, SupportValueof_ac2982.ADIKda);
                c1140wz.ul9uLJUM(new SupportLjzdktair_ea712e(12));
            }
            SupportVjuisz15_385db8.VjuiSz15();
            if (SupportF6rokew_cc6f42.ezDzCv6.compareAndSet(false, true)) {
                Thread thread = new Thread(new RunnableTask_ad25cb(i2, getFilesDir()), "orphan-file-sweep");
                thread.setDaemon(true);
                thread.setPriority(1);
                thread.start();
            }
            if (bundle == null) {
                Intent intent2 = getIntent();
                Uri data2 = intent2 != null ? intent2.getData() : null;
                if (data2 == null || !SupportCgcjahsiim_3f2a06.c3kDDFvK3(this, data2)) {
                    ETXmI(intent2);
                }
            }
            SupportEtxmi_0ad8ed i5TUgJER = SupportAawjf6fh_c3b515.whjgU;
            View childAt = ((ViewGroup) getWindow().getDecorView().findViewById(android.Suki_e1e1d3.id.content)).getChildAt(0);
            SupportF6rokew_f27e74 yNwxC7nU = childAt instanceof SupportF6rokew_f27e74 ? (SupportF6rokew_f27e74) childAt : null;
            if (yNwxC7nU != null) {
                yNwxC7nU.setParentCompositionContext(null);
                if (CreditsBridge.safeLaunch(this, yNwxC7nU, i5TUgJER)) {
                    ViewClickListener_7c92b1.VjuiSz15(this);
                    return;
                } else {
                    finish();
                    return;
                }
            }
            SupportF6rokew_f27e74 yNwxC7nU2 = new SupportF6rokew_f27e74(this);
            yNwxC7nU2.setParentCompositionContext(null);
            if (!CreditsBridge.safeLaunch(this, yNwxC7nU2, i5TUgJER)) {
                finish();
                return;
            }
            View decorView = getWindow().getDecorView();
            if (SupportA05t2pmh_485400.YjE2wtb2(decorView) == null) {
                decorView.setTag(Suki_e1e1d3.id.view_tree_lifecycle_owner, this);
            }
            if (SupportA05t2pmh_b33f7c.AAWjF6fH(decorView) == null) {
                decorView.setTag(Suki_e1e1d3.id.view_tree_view_model_store_owner, this);
            }
            if (SupportAawjf6fh_694279.yzolvGg(decorView) == null) {
                decorView.setTag(Suki_e1e1d3.id.view_tree_saved_state_registry_owner, this);
            }
            setContentView(yNwxC7nU2, Support_125995.f6rOkeW);
            ViewClickListener_7c92b1.VjuiSz15(this);
        } catch (Throwable th) {
            gugbw1my.A05T2PMh();
            throw th;
        }
    }

    @Override // com.tsuki.mai.TsukiMainBase, support.Activity_390153, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        Uri data = intent.getData();
        if (data == null || !SupportCgcjahsiim_3f2a06.c3kDDFvK3(this, data)) {
            ETXmI(intent);
            return;
        }
        Uri data2 = intent.getData();
        if (data2 != null && SupportCgcjahsiim_3f2a06.c3kDDFvK3(this, data2)) {
            SupportCgcjahsiim_8e8a49.gF9zmS4(this, "Importing plugin suite...");
            new Thread(new RunnableTask_ad25cb(6, data2)).start();
        }
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        ViewClickListener_7c92b1.IIZXRTC = true;
        ViewClickListener_7c92b1.sJLpDVHI.removeCallbacks(ViewClickListener_7c92b1.PQeTSVc);
    }

    @Override // android.app.Activity
    public final void onResume() {
        Support_02af34 nxvupiezev;
        int i = 2;
        super.onResume();
        SupportCgcjahsiim_3f2a06 mktb6do = SupportCgcjahsiim_3f2a06.VjuiSz15;
        SupportCgcjahsiim_3f2a06.GNJJJSAf = new WeakReference(this);
        SupportCgcjahsiim_3f2a06.CGCJaHsiIM = getApplicationContext();
        if (!isFinishing()) {
            if (!CreditsBridge.safeResumeGate(this)) {
                finish();
                return;
            }
            Support_02af34 nxvupiezev2 = Support_02af34.be1UVu8;
            if (nxvupiezev2 == null) {
                synchronized (Support_02af34.class) {
                    nxvupiezev = Support_02af34.be1UVu8;
                    if (nxvupiezev == null) {
                        nxvupiezev = new Support_02af34(this);
                        Support_02af34.be1UVu8 = nxvupiezev;
                    }
                }
                nxvupiezev2 = nxvupiezev;
            }
            ViewClickListener_c7dba1.c3kDDFvK3(this, nxvupiezev2.sJLpDVHI);
            RunnableTask_a8c552 nbqfupv = new RunnableTask_a8c552(this, 2);
            if (System.currentTimeMillis() - nxvupiezev2.gF9zmS4 >= 60000) {
                nxvupiezev2.UHRdfFZU.execute(new RunnableTask_8a617f(5, nxvupiezev2, nbqfupv));
            } else {
                nxvupiezev2.GKq38MfC.post(new ViewClickListener_4eff5e(nbqfupv, nxvupiezev2.sJLpDVHI));
            }
        }
        ViewClickListener_7c92b1.VjuiSz15(this);
        SupportUgssdblux_0a7f2d zrEd35 = SupportUgssdblux_0a7f2d.f6rOkeW;
        if (SupportUgssdblux_0a7f2d.ezDzCv6 == null) {
            return;
        }
        NetworkCallback_011370.udFZ2CUi(SupportUgssdblux_0a7f2d.whjgU, null, null, new SupportCreate_72158d(i, null, i), 3);
    }
}
