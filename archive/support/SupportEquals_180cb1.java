package support;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class SupportEquals_180cb1 {
    public final ArrayList ezDzCv6;
    public final ArrayList f6rOkeW;
    public final HashMap whjgU;

    public SupportEquals_180cb1(ArrayList arrayList, HashMap map, ArrayList arrayList2) {
        this.f6rOkeW = arrayList;
        this.whjgU = map;
        this.ezDzCv6 = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SupportEquals_180cb1)) {
            return false;
        }
        SupportEquals_180cb1 g414i4hq = (SupportEquals_180cb1) obj;
        return this.f6rOkeW.equals(g414i4hq.f6rOkeW) && this.whjgU.equals(g414i4hq.whjgU) && this.ezDzCv6.equals(g414i4hq.ezDzCv6);
    }

    public final int hashCode() {
        return this.ezDzCv6.hashCode() + ((this.whjgU.hashCode() + (this.f6rOkeW.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Result(pastedTo=" + this.f6rOkeW + ", effectsAdded=" + this.whjgU + ", rampTouched=" + this.ezDzCv6 + ")";
    }
}
