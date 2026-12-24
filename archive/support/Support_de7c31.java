package support;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class Support_de7c31 implements Serializable {
    public final Throwable ADIKda;

    public Support_de7c31(Throwable th) {
        th.getClass();
        this.ADIKda = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Support_de7c31) {
            return NetworkCallback_011370.efpUr(this.ADIKda, ((Support_de7c31) obj).ADIKda);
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
