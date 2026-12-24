package com.google.mediapipe.framework;

import p000.fYtANAXOh;

/* JADX INFO: loaded from: classes2.dex */
interface TypeNameRegistry {
    <T extends fYtANAXOh> String getTypeName(Class<T> cls);

    <T extends fYtANAXOh> void registerTypeName(Class<T> cls, String str);
}
