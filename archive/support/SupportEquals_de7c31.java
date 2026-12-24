package support;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class SupportEquals_de7c31 implements Serializable {
    public final Throwable ADIKda;

    public SupportEquals_de7c31(Throwable th) {
        th.getClass();
        this.ADIKda = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof SupportEquals_de7c31) {
            return NetworkCallback_011370.efpUr(this.ADIKda, ((SupportEquals_de7c31) obj).ADIKda);
        }
        return false;
    }

    public final int hashCode() {
        return this.ADIKda.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.ADIKda + ')';
    }
}
