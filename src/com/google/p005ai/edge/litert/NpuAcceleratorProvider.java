package com.google.p005ai.edge.litert;

import support.Support_205ba0;

/* JADX INFO: loaded from: classes.dex */
public interface NpuAcceleratorProvider {
    Object downloadLibrary(Support_205ba0 skjdi);

    String getLibraryDir();

    boolean isDeviceSupported();

    boolean isLibraryReady();
}
