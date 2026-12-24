package com.google.android.play.core.hsdp.service;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;
import com.tsuki.mai.Suki_e1e1d3;
import java.util.HashMap;
import p000.BwRocq;
import p000.C0566j3;
import support.SupportAawjf6fh_635ea6;
import p000.b12;
import p000.b22;
import p000.tdjJqA9;
import p000.xd5R7wH;

/* JADX INFO: loaded from: classes2.dex */
public class HsdpShimActivity extends Activity {
    public String ADIKda = null;
    public boolean AAWjF6fH = false;

    public final void f6rOkeW(boolean z) {
        HashMap map;
        C0566j3 c0566j3;
        IBinder windowToken = getWindow().getDecorView().getWindowToken();
        if (windowToken == null) {
            xd5R7wH.UgSSdblux("windowToken is null");
            return;
        }
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("target_package_name");
        if (stringExtra == null) {
            xd5R7wH.UgSSdblux("targetPackageName is null");
            return;
        }
        b12 b12VarJe7HgT = b22.Je7HgT(this, HsdpDeepLinkServiceFactory.createHsdpServiceIntent());
        if (!z && stringExtra.equals(this.ADIKda) && (c0566j3 = (C0566j3) ((tdjJqA9) b12VarJe7HgT).ezDzCv6.get(stringExtra)) != null && c0566j3.f6rOkeW == 2) {
            Log.isLoggable("HsdpShimActivity", 4);
            return;
        }
        this.ADIKda = stringExtra;
        this.AAWjF6fH = false;
        String stringExtra2 = intent.getStringExtra("referrer");
        if (stringExtra2 == null) {
            xd5R7wH.UgSSdblux("referrer is null");
            return;
        }
        String stringExtra3 = intent.getStringExtra("deeplink_url");
        if (stringExtra3 == null) {
            xd5R7wH.UgSSdblux("deeplinkUrl is null");
            return;
        }
        boolean booleanExtra = intent.getBooleanExtra("auto_trigger", false);
        Bundle bundleExtra = intent.getBundleExtra("extra_query_params_bundle");
        if (bundleExtra != null) {
            map = new HashMap();
            for (String str : bundleExtra.keySet()) {
                String string = bundleExtra.getString(str);
                if (string == null) {
                    string = "";
                }
                map.put(str, string);
            }
        } else {
            map = null;
        }
        ((tdjJqA9) b12VarJe7HgT).f6rOkeW(stringExtra, stringExtra3, windowToken, SupportAawjf6fh_635ea6.kYyJL6z(this, getResources().getConfiguration().screenWidthDp), SupportAawjf6fh_635ea6.wDcZsq(this), booleanExtra, new BwRocq(this, stringExtra, stringExtra2, map, false));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        f6rOkeW(false);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        f6rOkeW(true);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(Suki_e1e1d3.layout.hsdp_shim_activity);
        Window window = getWindow();
        window.setLayout(-1, -1);
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            window.setAttributes(attributes);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        f6rOkeW(false);
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
    }
}
