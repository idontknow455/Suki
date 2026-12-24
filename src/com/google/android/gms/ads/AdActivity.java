package com.google.android.gms.ads;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import p000.C0603k3;
import p000.C0995t1;
import p000.InterfaceC0868pm;
import p000.Pb4JcqXq;
import p000.cshJSvMn;
import p000.s90;

/* JADX INFO: loaded from: classes2.dex */
public final class AdActivity extends Activity {
    public InterfaceC0868pm ADIKda;

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        try {
            InterfaceC0868pm interfaceC0868pm = this.ADIKda;
            if (interfaceC0868pm != null) {
                interfaceC0868pm.EqMcJppq(i, i2, intent);
            }
        } catch (Exception e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        try {
            InterfaceC0868pm interfaceC0868pm = this.ADIKda;
            if (interfaceC0868pm != null && !interfaceC0868pm.ezDzCv6()) {
                return;
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
        super.onBackPressed();
        try {
            InterfaceC0868pm interfaceC0868pm2 = this.ADIKda;
            if (interfaceC0868pm2 != null) {
                interfaceC0868pm2.ETXmI();
            }
        } catch (RemoteException e2) {
            s90.ADIKda(e2, "#007 Could not call remote method.");
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        try {
            InterfaceC0868pm interfaceC0868pm = this.ADIKda;
            if (interfaceC0868pm != null) {
                interfaceC0868pm.bZnQgG(new Pb4JcqXq(configuration));
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        s90.ezDzCv6("AdActivity onCreate");
        C0995t1 c0995t1 = C0603k3.HFMOOd6dn.whjgU;
        c0995t1.getClass();
        cshJSvMn cshjsvmn = new cshJSvMn(c0995t1, this);
        Intent intent = getIntent();
        boolean booleanExtra = false;
        if (intent.hasExtra("com.google.android.gms.ads.internal.overlay.useClientJar")) {
            booleanExtra = intent.getBooleanExtra("com.google.android.gms.ads.internal.overlay.useClientJar", false);
        } else {
            s90.ul9uLJUM("useClientJar flag not found in activity intent extras.");
        }
        InterfaceC0868pm interfaceC0868pm = (InterfaceC0868pm) cshjsvmn.ul9uLJUM(this, booleanExtra);
        this.ADIKda = interfaceC0868pm;
        if (interfaceC0868pm == null) {
            s90.ADIKda(null, "#007 Could not call remote method.");
            finish();
            return;
        }
        try {
            interfaceC0868pm.DVehOvVpO(bundle);
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        s90.ezDzCv6("AdActivity onDestroy");
        try {
            InterfaceC0868pm interfaceC0868pm = this.ADIKda;
            if (interfaceC0868pm != null) {
                interfaceC0868pm.CaRhJh1();
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        s90.ezDzCv6("AdActivity onPause");
        try {
            InterfaceC0868pm interfaceC0868pm = this.ADIKda;
            if (interfaceC0868pm != null) {
                interfaceC0868pm.ADIKda();
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
            finish();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        try {
            InterfaceC0868pm interfaceC0868pm = this.ADIKda;
            if (interfaceC0868pm != null) {
                interfaceC0868pm.iOwM6EM(i, strArr, iArr);
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        s90.ezDzCv6("AdActivity onRestart");
        try {
            InterfaceC0868pm interfaceC0868pm = this.ADIKda;
            if (interfaceC0868pm != null) {
                interfaceC0868pm.HFMOOd6dn();
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        s90.ezDzCv6("AdActivity onResume");
        super.onResume();
        try {
            InterfaceC0868pm interfaceC0868pm = this.ADIKda;
            if (interfaceC0868pm != null) {
                interfaceC0868pm.pCMOplmOO();
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        try {
            InterfaceC0868pm interfaceC0868pm = this.ADIKda;
            if (interfaceC0868pm != null) {
                interfaceC0868pm.XONlhL95(bundle);
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
            finish();
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        s90.ezDzCv6("AdActivity onStart");
        try {
            InterfaceC0868pm interfaceC0868pm = this.ADIKda;
            if (interfaceC0868pm != null) {
                interfaceC0868pm.AAWjF6fH();
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        s90.ezDzCv6("AdActivity onStop");
        try {
            InterfaceC0868pm interfaceC0868pm = this.ADIKda;
            if (interfaceC0868pm != null) {
                interfaceC0868pm.JDp16();
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
            finish();
        }
        super.onStop();
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        try {
            InterfaceC0868pm interfaceC0868pm = this.ADIKda;
            if (interfaceC0868pm != null) {
                interfaceC0868pm.whjgU();
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i) {
        super.setContentView(i);
        InterfaceC0868pm interfaceC0868pm = this.ADIKda;
        if (interfaceC0868pm != null) {
            try {
                interfaceC0868pm.OOSfM96gc();
            } catch (RemoteException e) {
                s90.ADIKda(e, "#007 Could not call remote method.");
            }
        }
    }

    @Override // android.app.Activity
    public final void setContentView(View view) {
        super.setContentView(view);
        InterfaceC0868pm interfaceC0868pm = this.ADIKda;
        if (interfaceC0868pm != null) {
            try {
                interfaceC0868pm.OOSfM96gc();
            } catch (RemoteException e) {
                s90.ADIKda(e, "#007 Could not call remote method.");
            }
        }
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
        InterfaceC0868pm interfaceC0868pm = this.ADIKda;
        if (interfaceC0868pm != null) {
            try {
                interfaceC0868pm.OOSfM96gc();
            } catch (RemoteException e) {
                s90.ADIKda(e, "#007 Could not call remote method.");
            }
        }
    }
}
