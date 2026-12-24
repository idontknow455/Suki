package support;

/* JADX INFO: loaded from: classes.dex */
public final class SupportEquals_50908e implements stz05GaaK {
    public final long ezDzCv6;
    public final boolean f6rOkeW;
    public final float whjgU;

    public SupportEquals_50908e(boolean z, float f, long j) {
        this.f6rOkeW = z;
        this.whjgU = f;
        this.ezDzCv6 = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SupportEquals_50908e)) {
            return false;
        }
        SupportEquals_50908e huwkqa0kd = (SupportEquals_50908e) obj;
        if (this.f6rOkeW == huwkqa0kd.f6rOkeW && zoc2E.whjgU(this.whjgU, huwkqa0kd.whjgU)) {
            return SupportAawjf6fh_e30dd9.ul9uLJUM(this.ezDzCv6, huwkqa0kd.ezDzCv6);
        }
        return false;
    }

    @Override // p000.stz05GaaK
    public final sBrs9isV1 f6rOkeW(SupportF6rokew_2e472b fz3a4Var) {
        return new LdWOjI(fz3a4Var, this.f6rOkeW, this.whjgU, new uTRiuyr(this));
    }

    @Override // p000.stz05GaaK
    public final int hashCode() {
        int iWhjgU = lwH0w.whjgU(this.whjgU, Boolean.hashCode(this.f6rOkeW) * 31, 961);
        int i = SupportAawjf6fh_e30dd9.LyrUgTu;
        return Long.hashCode(this.ezDzCv6) + iWhjgU;
    }
}
