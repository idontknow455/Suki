package com.google.android.gms.ads;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.widget.LinearLayout;
import com.tsuki.mai.Suki_e1e1d3;
import p000.BinderC0730nj;
import p000.C0603k3;
import p000.C0995t1;
import p000.DURXKHJ;
import p000.Pb4JcqXq;
import p000.o60;

/* JADX INFO: loaded from: classes.dex */
public final class OutOfContextTestingActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C0995t1 c0995t1 = C0603k3.HFMOOd6dn.whjgU;
        BinderC0730nj binderC0730nj = new BinderC0730nj();
        c0995t1.getClass();
        o60 o60Var = (o60) new DURXKHJ(c0995t1, this, binderC0730nj).ul9uLJUM(this, false);
        if (o60Var == null) {
            finish();
            return;
        }
        setContentView(Suki_e1e1d3.layout.admob_empty_layout);
        LinearLayout linearLayout = (LinearLayout) findViewById(Suki_e1e1d3.id.layout);
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }
        String stringExtra = intent.getStringExtra("adUnit");
        if (stringExtra == null) {
            finish();
            return;
        }
        try {
            o60Var.ElQwYHj(stringExtra, new Pb4JcqXq(this), new Pb4JcqXq(linearLayout));
        } catch (RemoteException unused) {
            finish();
        }
    }
}
