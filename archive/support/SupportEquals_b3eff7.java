package support;

/* JADX INFO: loaded from: classes.dex */
public final class SupportEquals_b3eff7 {
    public final boolean ezDzCv6;
    public final SupportValueof_900921 f6rOkeW;
    public final String whjgU;

    public SupportEquals_b3eff7(SupportValueof_900921 opptp4jub, String str, boolean z) {
        this.f6rOkeW = opptp4jub;
        this.whjgU = str;
        this.ezDzCv6 = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SupportEquals_b3eff7)) {
            return false;
        }
        SupportEquals_b3eff7 ukuYJhI = (SupportEquals_b3eff7) obj;
        return this.f6rOkeW == ukuYJhI.f6rOkeW && NetworkCallback_011370.efpUr(this.whjgU, ukuYJhI.whjgU) && this.ezDzCv6 == ukuYJhI.ezDzCv6;
    }

    public final boolean f6rOkeW() {
        return this.whjgU == null;
    }

    public final int hashCode() {
        int iHashCode = this.f6rOkeW.hashCode() * 31;
        String str = this.whjgU;
        return Boolean.hashCode(this.ezDzCv6) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PastePropertiesTile(part=");
        sb.append(this.f6rOkeW);
        sb.append(", unavailableReason=");
        sb.append(this.whjgU);
        sb.append(", keyed=");
        return x81uH1X.K9OlLG(sb, this.ezDzCv6, ")");
    }
}
