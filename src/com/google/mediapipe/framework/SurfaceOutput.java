package com.google.mediapipe.framework;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class SurfaceOutput {
    private Suki_4cdbd2 mediapipeGraph;
    private Packet surfaceHolderPacket;

    public SurfaceOutput(Suki_4cdbd2 graph, Packet packet) {
        this.mediapipeGraph = graph;
        this.surfaceHolderPacket = packet;
    }

    private native void nativeSetEglSurface(long j, long j2, long j3);

    private native void nativeSetFlipY(long j, boolean z);

    private native void nativeSetSurface(long j, long j2, Object obj);

    private native void nativeSetUpdatePresentationTime(long j, boolean z);

    public void setEglSurface(long j) {
        nativeSetEglSurface(this.mediapipeGraph.getNativeHandle(), this.surfaceHolderPacket.getNativeHandle(), j);
    }

    public void setFlipY(boolean z) {
        nativeSetFlipY(this.surfaceHolderPacket.getNativeHandle(), z);
    }

    public void setSurface(@Nullable Object obj) {
        nativeSetSurface(this.mediapipeGraph.getNativeHandle(), this.surfaceHolderPacket.getNativeHandle(), obj);
    }

    public void setUpdatePresentationTime(boolean z) {
        nativeSetUpdatePresentationTime(this.surfaceHolderPacket.getNativeHandle(), z);
    }
}
