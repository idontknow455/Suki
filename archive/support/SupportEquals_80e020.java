package support;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class SupportEquals_80e020 implements Serializable {
    public final Object AAWjF6fH;
    public final Object ADIKda;

    public SupportEquals_80e020(Object obj, Object obj2) {
        this.ADIKda = obj;
        this.AAWjF6fH = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SupportEquals_80e020)) {
            return false;
        }
        SupportEquals_80e020 yluyeVar = (SupportEquals_80e020) obj;
        return NetworkCallback_011370.efpUr(this.ADIKda, yluyeVar.ADIKda) && NetworkCallback_011370.efpUr(this.AAWjF6fH, yluyeVar.AAWjF6fH);
    }

    public final Object ezDzCv6() {
        return this.ADIKda;
    }

    public final Object f6rOkeW() {
        return this.ADIKda;
    }

    public final int hashCode() {
        Object obj = this.ADIKda;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.AAWjF6fH;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.ADIKda + ", " + this.AAWjF6fH + ')';
    }

    public final Object ul9uLJUM() {
        return this.AAWjF6fH;
    }

    public final Object whjgU() {
        return this.AAWjF6fH;
    }
}
