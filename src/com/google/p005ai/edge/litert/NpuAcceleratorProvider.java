package com.google.p005ai.edge.litert;

import p000.Skjdi;

/* JADX INFO: loaded from: classes.dex */
public interface NpuAcceleratorProvider {
    Object downloadLibrary(Skjdi skjdi);

    String getLibraryDir();

    boolean isDeviceSupported();

    boolean isLibraryReady();
}
