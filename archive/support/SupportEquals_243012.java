package support;

/* JADX INFO: loaded from: classes.dex */
public final class SupportEquals_243012 extends Support_734111 {
    public final int ezDzCv6;
    public final float f6rOkeW;
    public final Support_8c5676 l844Z;
    public final int ul9uLJUM;
    public final float whjgU;

    public /* synthetic */ SupportEquals_243012(float f, float f2, int i, int i2, Support_8c5676 mwicn, int i3) {
        this(f, (i3 & 2) != 0 ? 4.0f : f2, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? null : mwicn);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SupportEquals_243012)) {
            return false;
        }
        SupportEquals_243012 rt0wcs = (SupportEquals_243012) obj;
        return this.f6rOkeW == rt0wcs.f6rOkeW && this.whjgU == rt0wcs.whjgU && this.ezDzCv6 == rt0wcs.ezDzCv6 && this.ul9uLJUM == rt0wcs.ul9uLJUM && NetworkCallback_011370.efpUr(this.l844Z, rt0wcs.l844Z);
    }

    public final int hashCode() {
        int iEzDzCv6 = lwH0w.ezDzCv6(this.ul9uLJUM, lwH0w.ezDzCv6(this.ezDzCv6, lwH0w.whjgU(this.whjgU, Float.hashCode(this.f6rOkeW) * 31, 31), 31), 31);
        Support_8c5676 mwicn = this.l844Z;
        return iEzDzCv6 + (mwicn != null ? mwicn.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Stroke(width=");
        sb.append(this.f6rOkeW);
        sb.append(", miter=");
        sb.append(this.whjgU);
        sb.append(", cap=");
        String str2 = "Unknown";
        int i = this.ezDzCv6;
        if (i == 0) {
            str = "Butt";
        } else if (i == 1) {
            str = "Round";
        } else {
            str = i == 2 ? "Square" : "Unknown";
        }
        sb.append((Object) str);
        sb.append(", join=");
        int i2 = this.ul9uLJUM;
        if (i2 == 0) {
            str2 = "Miter";
        } else if (i2 == 1) {
            str2 = "Round";
        } else if (i2 == 2) {
            str2 = "Bevel";
        }
        sb.append((Object) str2);
        sb.append(", pathEffect=");
        sb.append(this.l844Z);
        sb.append(')');
        return sb.toString();
    }

    public SupportEquals_243012(float f, float f2, int i, int i2, Support_8c5676 mwicn) {
        this.f6rOkeW = f;
        this.whjgU = f2;
        this.ezDzCv6 = i;
        this.ul9uLJUM = i2;
        this.l844Z = mwicn;
    }
}
