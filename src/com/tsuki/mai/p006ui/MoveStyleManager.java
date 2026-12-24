package com.tsuki.mai.p006ui;

import android.content.Context;
import android.content.SharedPreferences;
import support.SupportCgcjahsiim_3c7454;
import support.SupportUgssdblux_75f6ef;
import support.SupportA05t2pmh_c9af92;

/* JADX INFO: loaded from: classes3.dex */
public final class MoveStyleManager {
    public static volatile String CGCJaHsiIM = "tsuki";
    public static volatile boolean GNJJJSAf;
    public static final MoveStyleManager VjuiSz15 = new MoveStyleManager();
    public static volatile SupportUgssdblux_75f6ef gF9zmS4;

    public static final String CGCJaHsiIM(Context context) {
        MoveStyleManager moveStyleManager = VjuiSz15;
        moveStyleManager.VjuiSz15(context);
        try {
            Object value = moveStyleManager.GNJJJSAf().getValue();
            String str = value instanceof String ? (String) value : null;
            return str == null ? CGCJaHsiIM : str;
        } catch (Throwable unused) {
            return CGCJaHsiIM;
        }
    }

    public static final void UHRdfFZU(Context context, String str) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        String str2 = str.equals("transform") ? "transform" : "tsuki";
        synchronized (VjuiSz15) {
            CGCJaHsiIM = str2;
            GNJJJSAf = true;
            try {
                Context contextGF9zmS4 = gF9zmS4(context);
                if (contextGF9zmS4 != null && (sharedPreferences = contextGF9zmS4.getSharedPreferences("tsuki_settings", 0)) != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutString = editorEdit.putString("tsuki_move_style", str2)) != null) {
                    editorPutString.apply();
                }
            } catch (Throwable unused) {
            }
            try {
                VjuiSz15.GNJJJSAf().setValue(str2);
            } catch (Throwable unused2) {
            }
        }
    }

    public static Context gF9zmS4(Context context) {
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            return applicationContext == null ? context : applicationContext;
        }
        try {
            Object objInvoke = Class.forName("android.app.ActivityThread").getMethod("currentApplication", null).invoke(null, null);
            if (objInvoke instanceof Context) {
                return (Context) objInvoke;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static final boolean observeIsTransformStyle() {
        return SupportCgcjahsiim_3c7454.GNJJJSAf(CGCJaHsiIM(null), "transform");
    }

    public final SupportUgssdblux_75f6ef GNJJJSAf() {
        SupportUgssdblux_75f6ef v5wTnZNz1TwXGk = gF9zmS4;
        if (v5wTnZNz1TwXGk == null) {
            synchronized (this) {
                v5wTnZNz1TwXGk = gF9zmS4;
                if (v5wTnZNz1TwXGk == null) {
                    v5wTnZNz1TwXGk = SupportA05t2pmh_c9af92.Nz1TwXGk(CGCJaHsiIM);
                    gF9zmS4 = v5wTnZNz1TwXGk;
                }
            }
        }
        SupportCgcjahsiim_3c7454.CGCJaHsiIM(v5wTnZNz1TwXGk);
        return v5wTnZNz1TwXGk;
    }

    public final void VjuiSz15(Context context) {
        if (GNJJJSAf) {
            return;
        }
        synchronized (this) {
            if (GNJJJSAf) {
                return;
            }
            Context contextGF9zmS4 = gF9zmS4(context);
            String str = "tsuki";
            if (contextGF9zmS4 != null) {
                try {
                    SharedPreferences sharedPreferences = contextGF9zmS4.getSharedPreferences("tsuki_settings", 0);
                    if (SupportCgcjahsiim_3c7454.GNJJJSAf(sharedPreferences != null ? sharedPreferences.getString("tsuki_move_style", "tsuki") : null, "transform")) {
                        str = "transform";
                    }
                } catch (Throwable unused) {
                }
            }
            CGCJaHsiIM = str;
            GNJJJSAf = true;
        }
    }
}
