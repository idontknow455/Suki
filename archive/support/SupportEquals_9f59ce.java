package support;

/* JADX INFO: loaded from: classes.dex */
public final class SupportEquals_9f59ce {
    public final String ezDzCv6;
    public final String f6rOkeW;
    public final String whjgU;

    public SupportEquals_9f59ce(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SupportEquals_9f59ce)) {
            return false;
        }
        SupportEquals_9f59ce lP68i51 = (SupportEquals_9f59ce) obj;
        return NetworkCallback_011370.efpUr(this.f6rOkeW, lP68i51.f6rOkeW) && NetworkCallback_011370.efpUr(this.whjgU, lP68i51.whjgU) && NetworkCallback_011370.efpUr(this.ezDzCv6, lP68i51.ezDzCv6);
    }

    public final int hashCode() {
        return this.ezDzCv6.hashCode() + cJndfciT.ETXmI(this.f6rOkeW.hashCode() * 31, 31, this.whjgU);
    }

    public final String toString() {
        return H6OWkXZ5h.rGxYDgGQl(this.ezDzCv6, ")", H6OWkXZ5h.kYyJL6z("Info(renderer=", this.f6rOkeW, ", vendor=", this.whjgU, ", version="));
    }
}
