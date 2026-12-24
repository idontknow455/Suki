package com.google.android.gms.ads;

import android.os.RemoteException;
import p000.InterfaceC0671ly;
import p000.Nah0nt;
import p000.gh0;
import p000.s90;
import p000.yd0;

/* JADX INFO: loaded from: classes.dex */
public class MobileAds {
    private static void setPlugin(String str) {
        gh0 gh0VarUl9uLJUM = gh0.ul9uLJUM();
        synchronized (gh0VarUl9uLJUM.pCMOplmOO) {
            Nah0nt.O6GpiiET("MobileAds.initialize() must be called prior to setting the plugin.", gh0VarUl9uLJUM.ADIKda != null);
            InterfaceC0671ly interfaceC0671ly = gh0VarUl9uLJUM.ADIKda;
            if (interfaceC0671ly == null) {
                return;
            }
            try {
                interfaceC0671ly.w1oFEcp8(str);
            } catch (RemoteException unused) {
                s90.l844Z();
            }
        }
    }

    private static void stop() {
        gh0 gh0VarUl9uLJUM = gh0.ul9uLJUM();
        synchronized (gh0VarUl9uLJUM.ul9uLJUM) {
            gh0VarUl9uLJUM.HFMOOd6dn = false;
            gh0VarUl9uLJUM.UgSSdblux = false;
            gh0VarUl9uLJUM.l844Z.clear();
        }
        synchronized (gh0VarUl9uLJUM.pCMOplmOO) {
            try {
                InterfaceC0671ly interfaceC0671ly = gh0VarUl9uLJUM.ADIKda;
                if (interfaceC0671ly != null) {
                    interfaceC0671ly.UhKhm3qDn();
                }
            } catch (RemoteException unused) {
                s90.l844Z();
            }
            gh0VarUl9uLJUM.ADIKda = null;
            yd0 yd0Var = gh0VarUl9uLJUM.f6rOkeW;
            if (yd0Var != null) {
                yd0Var.ETXmI();
                gh0VarUl9uLJUM.f6rOkeW = null;
            }
            yd0 yd0Var2 = gh0VarUl9uLJUM.whjgU;
            if (yd0Var2 != null) {
                yd0Var2.ETXmI();
                gh0VarUl9uLJUM.whjgU = null;
            }
            yd0 yd0Var3 = gh0VarUl9uLJUM.ezDzCv6;
            if (yd0Var3 != null) {
                yd0Var3.ETXmI();
                gh0VarUl9uLJUM.ezDzCv6 = null;
            }
        }
    }
}
