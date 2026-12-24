package support;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class Support_a1e75b implements Serializable {
    public final Throwable VjuiSz15;

    public Support_a1e75b(Throwable th) {
        this.VjuiSz15 = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Support_a1e75b) {
            return Support_3c7454.GNJJJSAf(this.VjuiSz15, ((Support_a1e75b) obj).VjuiSz15);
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
