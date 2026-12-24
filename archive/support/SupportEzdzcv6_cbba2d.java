package support;

/* JADX INFO: loaded from: classes.dex */
public final class SupportEzdzcv6_cbba2d {
    public J0ipPBO HFMOOd6dn;
    public MnV6U717 UgSSdblux;
    public mZqYa7MrZ ezDzCv6;
    public tjtcvTYgF f6rOkeW;
    public int l844Z;
    public Support_340a26 ul9uLJUM;
    public int whjgU;

    public SupportEzdzcv6_cbba2d(tjtcvTYgF tjtcvtygf) {
        this.f6rOkeW = tjtcvtygf;
    }

    public final void ezDzCv6() {
        tjtcvTYgF tjtcvtygf = this.f6rOkeW;
        if (tjtcvtygf != null) {
            tjtcvtygf.LjzdkTaiR = true;
            tjtcvtygf.wG8XtF.AAWjF6fH();
        }
        this.f6rOkeW = null;
        this.UgSSdblux = null;
        this.HFMOOd6dn = null;
        this.ul9uLJUM = null;
    }

    public final boolean f6rOkeW() {
        if (this.f6rOkeW != null) {
            mZqYa7MrZ mzqya7mrz = this.ezDzCv6;
            if (mzqya7mrz != null ? mzqya7mrz.f6rOkeW() : false) {
                return true;
            }
        }
        return false;
    }

    public final void l844Z(Support_340a26 hZG6iE9) {
        this.ul9uLJUM = hZG6iE9;
    }

    public final void ul9uLJUM(boolean z) {
        int i = this.whjgU;
        this.whjgU = z ? i | 32 : i & (-33);
    }

    public final lTu7nlCX whjgU(Object obj) {
        lTu7nlCX ltu7nlcxRj2oTU;
        tjtcvTYgF tjtcvtygf = this.f6rOkeW;
        return (tjtcvtygf == null || (ltu7nlcxRj2oTU = tjtcvtygf.rj2oTU(this, obj)) == null) ? lTu7nlCX.ADIKda : ltu7nlcxRj2oTU;
    }
}
