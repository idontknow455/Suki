package com.google.mediapipe.tasks.components.containers;

import java.util.Optional;
import support.NetworkCallback_dd8298;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_Landmark extends Landmark {
    private final Optional<Float> presence;
    private final Optional<Float> visibility;

    /* JADX INFO: renamed from: x */
    private final float f35x;

    /* JADX INFO: renamed from: y */
    private final float f36y;

    /* JADX INFO: renamed from: z */
    private final float f37z;

    public AutoValue_Landmark(float f, float f2, float f3, Optional<Float> optional, Optional<Float> optional2) {
        this.f35x = f;
        this.f36y = f2;
        this.f37z = f3;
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

    @Override // com.google.mediapipe.tasks.components.containers.Landmark
    public Optional<Float> presence() {
        return this.presence;
    }

    @Override // com.google.mediapipe.tasks.components.containers.Landmark
    public Optional<Float> visibility() {
        return this.visibility;
    }

    @Override // com.google.mediapipe.tasks.components.containers.Landmark
    /* JADX INFO: renamed from: x */
    public float mo10x() {
        return this.f35x;
    }

    @Override // com.google.mediapipe.tasks.components.containers.Landmark
    /* JADX INFO: renamed from: y */
    public float mo11y() {
        return this.f36y;
    }

    @Override // com.google.mediapipe.tasks.components.containers.Landmark
    /* JADX INFO: renamed from: z */
    public float mo12z() {
        return this.f37z;
    }
}
