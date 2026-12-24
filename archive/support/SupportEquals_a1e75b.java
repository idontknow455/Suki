package support;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class SupportEquals_a1e75b implements Serializable {
    public final Throwable VjuiSz15;

    public SupportEquals_a1e75b(Throwable th) {
        this.VjuiSz15 = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof SupportEquals_a1e75b) {
            return SupportCgcjahsiim_3c7454.GNJJJSAf(this.VjuiSz15, ((SupportEquals_a1e75b) obj).VjuiSz15);
        }
        return false;
    }

    public final int hashCode() {
        return this.VjuiSz15.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.VjuiSz15 + ')';
    }
}
