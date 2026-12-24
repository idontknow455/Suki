package support;

import androidx.compose.foundation.layout.Suki_32756f;
import androidx.compose.p003ui.draw.SupportEzdzcv6_eee0ac;
import com.tsuki.mai.p006ui.ThemeColorManager;
import org.mozilla.javascript.Token;

/* JADX INFO: loaded from: classes.dex */
public abstract class SupportF6rokew_d4c550 {
    public static final Support_1d9714 f6rOkeW = Suki_32756f.wZgCypW(SupportF6rokew_26d7e9.f6rOkeW, NetworkCallback_011370.rGxYDgGQl);

    public static final void f6rOkeW(final SupportEquals_d2032f pKZt48, String str, Support_1d9714 xxxbs8, long j, SupportUhkhm3qdn_117c78 a9wpCYS, final int i, final int i2) {
        int i3;
        String str2;
        SupportUhkhm3qdn_117c78 a9wpCYS2;
        final long j2;
        final Support_1d9714 xxxbs9;
        a9wpCYS.tGbU5au(-126890956);
        if ((i & 6) == 0) {
            i3 = (a9wpCYS.HFMOOd6dn(pKZt48) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(str) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i3 |= ((i2 & 8) == 0 && a9wpCYS.UgSSdblux(j)) ? 2048 : 1024;
        }
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 1171) != 1170)) {
            a9wpCYS.nRQYckxJL();
            if ((i & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                if (i4 != 0) {
                    xxxbs8 = SupportF6rokew_26d7e9.f6rOkeW;
                }
                if ((i2 & 8) != 0) {
                    j = ((SupportAawjf6fh_e30dd9) a9wpCYS.QVd7WzeM(Ucrd6dHCp.f6rOkeW)).f6rOkeW;
                    i3 &= -7169;
                }
            } else {
                a9wpCYS.VIhQS3();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
            }
            Support_1d9714 xxxbs10 = xxxbs8;
            long jResolveDarkAccentForegroundComposeColor = ThemeColorManager.resolveDarkAccentForegroundComposeColor(j);
            a9wpCYS.qLct9R1Ik();
            str2 = str;
            a9wpCYS2 = a9wpCYS;
            whjgU(HQZUzW.u7AVZt5(pKZt48, a9wpCYS), str2, xxxbs10, jResolveDarkAccentForegroundComposeColor, a9wpCYS2, (i3 & Token.DOT) | 8 | (i3 & 896) | (i3 & 7168));
            xxxbs9 = xxxbs10;
            j2 = jResolveDarkAccentForegroundComposeColor;
        } else {
            str2 = str;
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
            j2 = j;
            xxxbs9 = xxxbs8;
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS2.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            final String str3 = str2;
            d1j8kzvblVarV1apS.ul9uLJUM = new Support_340a26() { // from class: thVIu
                @Override // support.Support_340a26
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    SupportF6rokew_d4c550.f6rOkeW(pKZt48, str3, xxxbs9, j2, (SupportUhkhm3qdn_117c78) obj, m6rBuRHqC.YjE2wtb2(i | 1), i2);
                    return SupportTostring_a86e5b.f6rOkeW;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0118  */
    public static final void whjgU(bMLWfak7N bmlwfak7n, String str, Support_1d9714 xxxbs8, long j, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        int i2;
        Support_1d9714 xxxbs8F6rOkeW;
        a9wpCYS.tGbU5au(-2142239481);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.ADIKda(bmlwfak7n) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.UgSSdblux(j) ? 2048 : 1024;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            a9wpCYS.nRQYckxJL();
            if ((i & 1) != 0 && !a9wpCYS.YjE2wtb2()) {
                a9wpCYS.VIhQS3();
            }
            a9wpCYS.qLct9R1Ik();
            boolean z = (((i2 & 7168) ^ 3072) > 2048 && a9wpCYS.UgSSdblux(j)) || (i2 & 3072) == 2048;
            Object objNypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = Support_67dc41.f6rOkeW;
            if (z || objNypfFTf == ss1Var) {
                objNypfFTf = SupportAawjf6fh_e30dd9.ul9uLJUM(j, SupportAawjf6fh_e30dd9.yzolvGg) ? null : new AWCbWhO(j, 5);
                a9wpCYS.IlzY9q(objNypfFTf);
            }
            pI9VjHN pi9vjhn = (pI9VjHN) objNypfFTf;
            Support_1d9714 xxxbs9 = SupportF6rokew_26d7e9.f6rOkeW;
            if (str != null) {
                a9wpCYS.rinpGNjq6(-536990979);
                boolean z2 = (i2 & Token.DOT) == 32;
                Object objNypfFTf2 = a9wpCYS.NypfFTf();
                if (z2 || objNypfFTf2 == ss1Var) {
                    objNypfFTf2 = new kBLQA7O(str, 12);
                    a9wpCYS.IlzY9q(objNypfFTf2);
                }
                xxxbs8F6rOkeW = JJERC.f6rOkeW(xxxbs9, false, (Support_c5689e) objNypfFTf2);
                a9wpCYS.VqSO4Lt(false);
            } else {
                a9wpCYS.rinpGNjq6(-536832197);
                a9wpCYS.VqSO4Lt(false);
                xxxbs8F6rOkeW = xxxbs9;
            }
            if (gGXc3OEx.f6rOkeW(bmlwfak7n.ul9uLJUM(), 9205357640488583168L)) {
                xxxbs9 = f6rOkeW;
            } else {
                long jUl9uLJUM = bmlwfak7n.ul9uLJUM();
                if (Float.isInfinite(Float.intBitsToFloat((int) (jUl9uLJUM >> 32))) && Float.isInfinite(Float.intBitsToFloat((int) (jUl9uLJUM & 4294967295L)))) {
                    xxxbs9 = f6rOkeW;
                }
            }
            wu3fxQOM.f6rOkeW(SupportEzdzcv6_eee0ac.ul9uLJUM(xxxbs8.l844Z(xxxbs9), bmlwfak7n, pK9WRK.whjgU, pi9vjhn, 22).l844Z(xxxbs8F6rOkeW), a9wpCYS, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new lOXh8(bmlwfak7n, str, xxxbs8, j, i);
        }
    }
}
