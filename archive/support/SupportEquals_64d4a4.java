package support;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class SupportEquals_64d4a4 {
    public final HashMap ezDzCv6;
    public final SupportWhjgu_76cf8f f6rOkeW;
    public final long ul9uLJUM;
    public final HashMap whjgU;

    public SupportEquals_64d4a4(SupportWhjgu_76cf8f hyAptSK, HashMap map, HashMap map2, long j) {
        hyAptSK.getClass();
        this.f6rOkeW = hyAptSK;
        this.whjgU = map;
        this.ezDzCv6 = map2;
        this.ul9uLJUM = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SupportEquals_64d4a4)) {
            return false;
        }
        SupportEquals_64d4a4 v0cdyjqf = (SupportEquals_64d4a4) obj;
        return NetworkCallback_011370.efpUr(this.f6rOkeW, v0cdyjqf.f6rOkeW) && this.whjgU.equals(v0cdyjqf.whjgU) && this.ezDzCv6.equals(v0cdyjqf.ezDzCv6) && this.ul9uLJUM == v0cdyjqf.ul9uLJUM;
    }

    public final int hashCode() {
        return Long.hashCode(this.ul9uLJUM) + ((this.ezDzCv6.hashCode() + ((this.whjgU.hashCode() + (this.f6rOkeW.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CopiedEffect(instance=" + this.f6rOkeW + ", keyframesByParamId=" + this.whjgU + ", expressionsByParamId=" + this.ezDzCv6 + ", sourceInPointMs=" + this.ul9uLJUM + ")";
    }
}
