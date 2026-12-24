package com.google.mediapipe.tasks.components.containers;

import java.util.Optional;
import support.NetworkCallback_dd8298;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_NormalizedLandmark extends NormalizedLandmark {
    private final Optional<Float> presence;
    private final Optional<Float> visibility;

    /* JADX INFO: renamed from: x */
    private final float f40x;

    /* JADX INFO: renamed from: y */
    private final float f41y;

    /* JADX INFO: renamed from: z */
    private final float f42z;

    public AutoValue_NormalizedLandmark(float f, float f2, float f3, Optional<Float> optional, Optional<Float> optional2) {
        this.f40x = f;
        this.f41y = f2;
        this.f42z = f3;
        if (optional == null) {
            NetworkCallback_dd8298.HFMOOd6dn("Null visibility");
            throw null;
        }
        this.visibility = optional;
        if (optional2 != null) {
            this.presence = optional2;
        } else {
            NetworkCallback_dd8298.HFMOOd6dn("Null presence");
            throw null;
        }
    }

    @Override // com.google.mediapipe.tasks.components.containers.NormalizedLandmark
    public Optional<Float> presence() {
        return this.presence;
    }

    @Override // com.google.mediapipe.tasks.components.containers.NormalizedLandmark
    public Optional<Float> visibility() {
        return this.visibility;
    }

    @Override // com.google.mediapipe.tasks.components.containers.NormalizedLandmark
    /* JADX INFO: renamed from: x */
    public float mo15x() {
        return this.f40x;
    }

    @Override // com.google.mediapipe.tasks.components.containers.NormalizedLandmark
    /* JADX INFO: renamed from: y */
    public float mo16y() {
        return this.f41y;
    }

    @Override // com.google.mediapipe.tasks.components.containers.NormalizedLandmark
    /* JADX INFO: renamed from: z */
    public float mo17z() {
        return this.f42z;
    }
}
