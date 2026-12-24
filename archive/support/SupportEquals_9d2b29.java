package support;

/* JADX INFO: loaded from: classes.dex */
public final class SupportEquals_9d2b29 implements Support_1d9714 {
    public final Support_1d9714 f6rOkeW;
    public final Support_1d9714 whjgU;

    public SupportEquals_9d2b29(Support_1d9714 xxxbs8, Support_1d9714 xxxbs9) {
        this.f6rOkeW = xxxbs8;
        this.whjgU = xxxbs9;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SupportEquals_9d2b29)) {
            return false;
        }
        SupportEquals_9d2b29 y62int = (SupportEquals_9d2b29) obj;
        return this.f6rOkeW.equals(y62int.f6rOkeW) && NetworkCallback_011370.efpUr(this.whjgU, y62int.whjgU);
    }

    @Override // support.Support_1d9714
    public final Object f6rOkeW(Support_340a26 hZG6iE9, Object obj) {
        return this.whjgU.f6rOkeW(hZG6iE9, this.f6rOkeW.f6rOkeW(hZG6iE9, obj));
    }

    public final int hashCode() {
        return (this.whjgU.hashCode() * 31) + this.f6rOkeW.hashCode();
    }

    public final String toString() {
        return lwH0w.K9OlLG(new StringBuilder("["), (String) f6rOkeW(B4nhmkOZi.rj2oTU, ""), ']');
    }

    @Override // support.Support_1d9714
    public final boolean whjgU(Support_c5689e dlg4i) {
        return this.f6rOkeW.whjgU(dlg4i) && this.whjgU.whjgU(dlg4i);
    }
}
