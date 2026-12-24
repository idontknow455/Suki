package com.google.android.gms.ads.internal.client;

import android.content.Context;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import p000.AbstractBinderC0915qw;
import p000.BinderC0730nj;
import p000.InterfaceC0865pj;
import p000.hj0;

/* JADX INFO: loaded from: classes.dex */
public class LiteSdkInfo extends AbstractBinderC0915qw {
    public LiteSdkInfo(Context context) {
        super("com.google.android.gms.ads.internal.client.ILiteSdkInfo");
    }

    @Override // p000.InterfaceC0487gx
    public InterfaceC0865pj getAdapterCreator() {
        return new BinderC0730nj();
    }

    @Override // p000.InterfaceC0487gx
    public hj0 getLiteSdkVersion() {
        return new hj0(ModuleDescriptor.MODULE_VERSION, ModuleDescriptor.MODULE_VERSION, "25.5.0");
    }
}
