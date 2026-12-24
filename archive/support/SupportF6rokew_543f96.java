package support;

/* JADX INFO: loaded from: classes.dex */
public final class SupportF6rokew_543f96 {
    public static final SupportF6rokew_543f96 ezDzCv6 = new SupportF6rokew_543f96(SupportValueof_1fe402.AUTO, 12.0f);
    public final SupportValueof_1fe402 f6rOkeW;
    public final float whjgU;

    public SupportF6rokew_543f96(SupportValueof_1fe402 ou8pzVar, float f) {
        ou8pzVar.getClass();
        this.f6rOkeW = ou8pzVar;
        this.whjgU = f;
    }

    public static SupportF6rokew_543f96 f6rOkeW(SupportF6rokew_543f96 ov6mvb, SupportValueof_1fe402 ou8pzVar, float f, int i) {
        if ((i & 1) != 0) {
            ou8pzVar = ov6mvb.f6rOkeW;
        }
        if ((i & 2) != 0) {
            f = ov6mvb.whjgU;
        }
        ov6mvb.getClass();
        ou8pzVar.getClass();
        return new SupportF6rokew_543f96(ou8pzVar, f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SupportF6rokew_543f96)) {
            return false;
        }
        SupportF6rokew_543f96 ov6mvb = (SupportF6rokew_543f96) obj;
        return this.f6rOkeW == ov6mvb.f6rOkeW && Float.compare(this.whjgU, ov6mvb.whjgU) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.whjgU) + (this.f6rOkeW.hashCode() * 31);
    }

    public final String toString() {
        return "ExportBitrate(preset=" + this.f6rOkeW + ", customMbps=" + this.whjgU + ")";
    }
}
