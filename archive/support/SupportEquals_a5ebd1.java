package support;

/* JADX INFO: loaded from: classes.dex */
public final class SupportEquals_a5ebd1 {
    public final long f6rOkeW;
    public final float whjgU;

    public SupportEquals_a5ebd1(long j, float f) {
        this.f6rOkeW = j;
        this.whjgU = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SupportEquals_a5ebd1)) {
            return false;
        }
        SupportEquals_a5ebd1 s7imt48h = (SupportEquals_a5ebd1) obj;
        return this.f6rOkeW == s7imt48h.f6rOkeW && Float.compare(this.whjgU, s7imt48h.whjgU) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.whjgU) + (Long.hashCode(this.f6rOkeW) * 31);
    }

    public final String toString() {
        return "Time(timeMs=" + this.f6rOkeW + ", fraction=" + this.whjgU + ")";
    }
}
