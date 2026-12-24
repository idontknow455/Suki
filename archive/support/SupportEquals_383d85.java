package support;

/* JADX INFO: loaded from: classes.dex */
public final class SupportEquals_383d85 {
    public final long f6rOkeW;
    public final long whjgU;

    public SupportEquals_383d85(long j, long j2) {
        this.f6rOkeW = j;
        this.whjgU = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SupportEquals_383d85)) {
            return false;
        }
        SupportEquals_383d85 r9hGpsRM = (SupportEquals_383d85) obj;
        return SupportAawjf6fh_e30dd9.ul9uLJUM(this.f6rOkeW, r9hGpsRM.f6rOkeW) && SupportAawjf6fh_e30dd9.ul9uLJUM(this.whjgU, r9hGpsRM.whjgU);
    }

    public final int hashCode() {
        int i = SupportAawjf6fh_e30dd9.LyrUgTu;
        return Long.hashCode(this.whjgU) + (Long.hashCode(this.f6rOkeW) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionColors(selectionHandleColor=");
        lwH0w.v1apS(this.f6rOkeW, ", selectionBackgroundColor=", sb);
        sb.append((Object) SupportAawjf6fh_e30dd9.AAWjF6fH(this.whjgU));
        sb.append(')');
        return sb.toString();
    }
}
