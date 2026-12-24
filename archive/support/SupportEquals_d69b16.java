package support;

import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public final class SupportEquals_d69b16 extends GzURhGOF {
    public final long f6rOkeW;

    public SupportEquals_d69b16(long j) {
        this.f6rOkeW = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SupportEquals_d69b16) {
            return SupportAawjf6fh_e30dd9.ul9uLJUM(this.f6rOkeW, ((SupportEquals_d69b16) obj).f6rOkeW);
        }
        return false;
    }

    @Override // p000.GzURhGOF
    public final void f6rOkeW(float f, long j, o35Jb o35jb) {
        o35jb.rj2oTU(1.0f);
        long jEzDzCv6 = this.f6rOkeW;
        if (f != 1.0f) {
            jEzDzCv6 = SupportAawjf6fh_e30dd9.ezDzCv6(jEzDzCv6, SupportAawjf6fh_e30dd9.l844Z(jEzDzCv6) * f);
        }
        o35jb.O6GpiiET(jEzDzCv6);
        if (((Shader) o35jb.ETXmI) != null) {
            o35jb.u7AVZt5(null);
        }
    }

    public final int hashCode() {
        int i = SupportAawjf6fh_e30dd9.LyrUgTu;
        return Long.hashCode(this.f6rOkeW);
    }

    public final String toString() {
        return "SolidColor(value=" + ((Object) SupportAawjf6fh_e30dd9.AAWjF6fH(this.f6rOkeW)) + ')';
    }
}
