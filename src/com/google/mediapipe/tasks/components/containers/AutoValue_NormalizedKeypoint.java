package com.google.mediapipe.tasks.components.containers;

import java.util.Optional;
import support.NetworkCallback_dd8298;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_NormalizedKeypoint extends NormalizedKeypoint {
    private final Optional<String> label;
    private final Optional<Float> score;

    /* JADX INFO: renamed from: x */
    private final float f38x;

    /* JADX INFO: renamed from: y */
    private final float f39y;

    public AutoValue_NormalizedKeypoint(float f, float f2, Optional<String> optional, Optional<Float> optional2) {
        this.f38x = f;
        this.f39y = f2;
        if (optional == null) {
            NetworkCallback_dd8298.HFMOOd6dn("Null label");
            throw null;
        }
        this.label = optional;
        if (optional2 != null) {
            this.score = optional2;
        } else {
            NetworkCallback_dd8298.HFMOOd6dn("Null score");
            throw null;
        }
    }

    @Override // com.google.mediapipe.tasks.components.containers.NormalizedKeypoint
    public Optional<String> label() {
        return this.label;
    }

    @Override // com.google.mediapipe.tasks.components.containers.NormalizedKeypoint
    public Optional<Float> score() {
        return this.score;
    }

    @Override // com.google.mediapipe.tasks.components.containers.NormalizedKeypoint
    /* JADX INFO: renamed from: x */
    public float mo13x() {
        return this.f38x;
    }

    @Override // com.google.mediapipe.tasks.components.containers.NormalizedKeypoint
    /* JADX INFO: renamed from: y */
    public float mo14y() {
        return this.f39y;
    }
}
