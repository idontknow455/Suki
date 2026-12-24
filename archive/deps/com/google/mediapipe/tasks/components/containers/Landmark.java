package com.google.mediapipe.tasks.components.containers;

import com.google.mediapipe.formats.proto.LandmarkProto;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Landmark {
    private static final float TOLERANCE = 1.0E-6f;

    public static Landmark create(float f, float f2, float f3) {
        return new AutoValue_Landmark(f, f2, f3, Optional.empty(), Optional.empty());
    }

    public static Landmark createFromProto(LandmarkProto.Landmark landmark) {
        return create(landmark.getX(), landmark.getY(), landmark.getZ(), landmark.hasVisibility() ? Optional.of(Float.valueOf(landmark.getVisibility())) : Optional.empty(), landmark.hasPresence() ? Optional.of(Float.valueOf(landmark.getPresence())) : Optional.empty());
    }

    public static List<Landmark> createListFromProto(LandmarkProto.LandmarkList landmarkList) {
        ArrayList arrayList = new ArrayList();
        Iterator<LandmarkProto.Landmark> it = landmarkList.getLandmarkList().iterator();
        while (it.hasNext()) {
            arrayList.add(createFromProto(it.next()));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Landmark)) {
            return false;
        }
        Landmark landmark = (Landmark) obj;
        return Math.abs(landmark.mo10x() - mo10x()) < TOLERANCE && Math.abs(landmark.mo10x() - mo11y()) < TOLERANCE && Math.abs(landmark.mo10x() - mo12z()) < TOLERANCE;
    }

    public final int hashCode() {
        return Objects.hash(Float.valueOf(mo10x()), Float.valueOf(mo11y()), Float.valueOf(mo12z()));
    }

    public abstract Optional<Float> presence();

    public final String toString() {
        return "<Landmark (x=" + mo10x() + " y=" + mo11y() + " z=" + mo12z() + " visibility= " + visibility() + " presence=" + presence() + ")>";
    }

    public abstract Optional<Float> visibility();

    /* JADX INFO: renamed from: x */
    public abstract float mo10x();

    /* JADX INFO: renamed from: y */
    public abstract float mo11y();

    /* JADX INFO: renamed from: z */
    public abstract float mo12z();

    public static Landmark create(float f, float f2, float f3, Optional<Float> optional, Optional<Float> optional2) {
        return new AutoValue_Landmark(f, f2, f3, optional, optional2);
    }
}
