package support;

import org.mozilla.javascript.Token;

/* JADX INFO: loaded from: classes.dex */
public final class SupportF6rokew_d49f70 {
    public static final SupportF6rokew_d49f70 AAWjF6fH;
    public static final SupportF6rokew_d49f70 ADIKda;
    public static final SupportF6rokew_d49f70 ETXmI;
    public static final SupportF6rokew_d49f70 QVd7WzeM;
    public static final SupportF6rokew_d49f70 pCMOplmOO;
    public final long HFMOOd6dn;
    public final long UgSSdblux;
    public final int ezDzCv6;
    public final String f6rOkeW;
    public final int l844Z;
    public final int ul9uLJUM;
    public final int whjgU;

    static {
        SupportF6rokew_d49f70 rqxaqq = new SupportF6rokew_d49f70("conservative", 100000, 200000, 64, 67108864, 67108864L, 134217728L);
        pCMOplmOO = rqxaqq;
        ADIKda = whjgU(rqxaqq, 0, 33554432, 14);
        AAWjF6fH = new SupportF6rokew_d49f70("4GB", 300000, 600000, Token.CATCH, 67108864, 41943040L, 134217728L);
        QVd7WzeM = new SupportF6rokew_d49f70("6GB", 1000000, 2000000, 256, 134217728, 83886080L, 268435456L);
        ETXmI = new SupportF6rokew_d49f70("8GB+", 1500000, 3000000, 384, 201326592, 134217728L, 402653184L);
    }

    public SupportF6rokew_d49f70(String str, int i, int i2, int i3, int i4, long j, long j2) {
        this.f6rOkeW = str;
        this.whjgU = i;
        this.ezDzCv6 = i2;
        this.ul9uLJUM = i3;
        this.l844Z = i4;
        this.UgSSdblux = j;
        this.HFMOOd6dn = j2;
    }

    public static void f6rOkeW(long j, long j2, String str) {
        if (j <= j2) {
            return;
        }
        throw new ryLm9ErVE(ODAl9zR2E.AAWjF6fH, null, new VF0DVqz(str, Long.valueOf(j), Long.valueOf(j2)), 2);
    }

    public static SupportF6rokew_d49f70 whjgU(SupportF6rokew_d49f70 rqxaqq, int i, int i2, int i3) {
        String str = (i3 & 1) != 0 ? rqxaqq.f6rOkeW : "low";
        int i4 = rqxaqq.whjgU;
        int i5 = rqxaqq.ezDzCv6;
        if ((i3 & 8) != 0) {
            i = rqxaqq.ul9uLJUM;
        }
        int i6 = i;
        if ((i3 & 16) != 0) {
            i2 = rqxaqq.l844Z;
        }
        int i7 = i2;
        long j = (i3 & 32) != 0 ? rqxaqq.UgSSdblux : 16777216L;
        long j2 = (i3 & 64) != 0 ? rqxaqq.HFMOOd6dn : 50331648L;
        rqxaqq.getClass();
        return new SupportF6rokew_d49f70(str, i4, i5, i6, i7, j, j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SupportF6rokew_d49f70)) {
            return false;
        }
        SupportF6rokew_d49f70 rqxaqq = (SupportF6rokew_d49f70) obj;
        return this.f6rOkeW.equals(rqxaqq.f6rOkeW) && this.whjgU == rqxaqq.whjgU && this.ezDzCv6 == rqxaqq.ezDzCv6 && this.ul9uLJUM == rqxaqq.ul9uLJUM && this.l844Z == rqxaqq.l844Z && this.UgSSdblux == rqxaqq.UgSSdblux && this.HFMOOd6dn == rqxaqq.HFMOOd6dn;
    }

    public final int ezDzCv6() {
        return this.l844Z;
    }

    public final int hashCode() {
        return Long.hashCode(this.HFMOOd6dn) + x81uH1X.UgSSdblux(this.UgSSdblux, lwH0w.ezDzCv6(this.l844Z, lwH0w.ezDzCv6(this.ul9uLJUM, lwH0w.ezDzCv6(this.ezDzCv6, lwH0w.ezDzCv6(this.whjgU, this.f6rOkeW.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ModelDeviceLimits(tier=");
        sb.append(this.f6rOkeW);
        sb.append(", triangles=");
        sb.append(this.whjgU);
        sb.append(", vertices=");
        H6OWkXZ5h.nccOKIk2y(this.ezDzCv6, this.ul9uLJUM, ", chunks=", ", encodedBytes=", sb);
        sb.append(this.l844Z);
        sb.append(", textureBytes=");
        sb.append(this.UgSSdblux);
        return SupportAawjf6fh_94613f.wZgCypW(sb, ", gpuBytes=", this.HFMOOd6dn, ")");
    }

    public final long ul9uLJUM() {
        return this.UgSSdblux;
    }
}
