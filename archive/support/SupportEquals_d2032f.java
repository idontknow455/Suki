package support;

/* JADX INFO: loaded from: classes2.dex */
public final class SupportEquals_d2032f {
    public static final js1 ETXmI = new js1(25);
    public static int QVd7WzeM;
    public final int AAWjF6fH;
    public final boolean ADIKda;
    public final long HFMOOd6dn;
    public final TKw6KU UgSSdblux;
    public final float ezDzCv6;
    public final String f6rOkeW;
    public final float l844Z;
    public final int pCMOplmOO;
    public final float ul9uLJUM;
    public final float whjgU;

    public SupportEquals_d2032f(String str, float f, float f2, float f3, float f4, TKw6KU tKw6KU, long j, int i, boolean z) {
        int i2;
        synchronized (ETXmI) {
            i2 = QVd7WzeM;
            QVd7WzeM = i2 + 1;
        }
        this.f6rOkeW = str;
        this.whjgU = f;
        this.ezDzCv6 = f2;
        this.ul9uLJUM = f3;
        this.l844Z = f4;
        this.UgSSdblux = tKw6KU;
        this.HFMOOd6dn = j;
        this.pCMOplmOO = i;
        this.ADIKda = z;
        this.AAWjF6fH = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SupportEquals_d2032f)) {
            return false;
        }
        SupportEquals_d2032f pKZt48 = (SupportEquals_d2032f) obj;
        return NetworkCallback_011370.efpUr(this.f6rOkeW, pKZt48.f6rOkeW) && zoc2E.whjgU(this.whjgU, pKZt48.whjgU) && zoc2E.whjgU(this.ezDzCv6, pKZt48.ezDzCv6) && this.ul9uLJUM == pKZt48.ul9uLJUM && this.l844Z == pKZt48.l844Z && this.UgSSdblux.equals(pKZt48.UgSSdblux) && SupportAawjf6fh_e30dd9.ul9uLJUM(this.HFMOOd6dn, pKZt48.HFMOOd6dn) && this.pCMOplmOO == pKZt48.pCMOplmOO && this.ADIKda == pKZt48.ADIKda;
    }

    public final int hashCode() {
        int iHashCode = (this.UgSSdblux.hashCode() + lwH0w.whjgU(this.l844Z, lwH0w.whjgU(this.ul9uLJUM, lwH0w.whjgU(this.ezDzCv6, lwH0w.whjgU(this.whjgU, this.f6rOkeW.hashCode() * 31, 31), 31), 31), 31)) * 31;
        int i = SupportAawjf6fh_e30dd9.LyrUgTu;
        return Boolean.hashCode(this.ADIKda) + lwH0w.ezDzCv6(this.pCMOplmOO, x81uH1X.UgSSdblux(this.HFMOOd6dn, iHashCode, 31), 31);
    }
}
