package support;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class SupportF6rokew_f52a58 {
    public final boolean ezDzCv6;
    public final Set f6rOkeW;
    public final boolean whjgU;

    public /* synthetic */ SupportF6rokew_f52a58() {
        this(L8WylxF6.v1apS(SupportValueof_900921.ADIKda, SupportValueof_900921.AAWjF6fH, SupportValueof_900921.QVd7WzeM, SupportValueof_900921.ETXmI, SupportValueof_900921.yzolvGg, SupportValueof_900921.LyrUgTu), false, true);
    }

    public static SupportF6rokew_f52a58 f6rOkeW(SupportF6rokew_f52a58 qr9ukqjpj, Set set, boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            set = qr9ukqjpj.f6rOkeW;
        }
        if ((i & 2) != 0) {
            z = qr9ukqjpj.whjgU;
        }
        if ((i & 4) != 0) {
            z2 = qr9ukqjpj.ezDzCv6;
        }
        qr9ukqjpj.getClass();
        set.getClass();
        return new SupportF6rokew_f52a58(set, z, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SupportF6rokew_f52a58)) {
            return false;
        }
        SupportF6rokew_f52a58 qr9ukqjpj = (SupportF6rokew_f52a58) obj;
        return NetworkCallback_011370.efpUr(this.f6rOkeW, qr9ukqjpj.f6rOkeW) && this.whjgU == qr9ukqjpj.whjgU && this.ezDzCv6 == qr9ukqjpj.ezDzCv6;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.ezDzCv6) + cJndfciT.yzolvGg(this.f6rOkeW.hashCode() * 31, 31, this.whjgU);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Choice(parts=");
        sb.append(this.f6rOkeW);
        sb.append(", replaceEffects=");
        sb.append(this.whjgU);
        sb.append(", animated=");
        return x81uH1X.K9OlLG(sb, this.ezDzCv6, ")");
    }

    public SupportF6rokew_f52a58(Set set, boolean z, boolean z2) {
        this.f6rOkeW = set;
        this.whjgU = z;
        this.ezDzCv6 = z2;
    }
}
