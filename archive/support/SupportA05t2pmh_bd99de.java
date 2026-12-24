package support;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import androidx.compose.foundation.SupportEzdzcv6_eee0ac;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.Suki_32756f;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.material3.MinimumInteractiveModifier;
import androidx.compose.p003ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p003ui.platform.AndroidCompositionLocals_androidKt;
import com.tsuki.mai.playback.FrameStepManager;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* JADX INFO: loaded from: classes.dex */
public abstract class SupportA05t2pmh_bd99de {
    public static final ba1 HFMOOd6dn;
    public static final ba1 UgSSdblux;
    public static Context f6rOkeW;
    public static final ba1 l844Z;
    public static final ba1 pCMOplmOO;
    public static SupportEquals_d2032f qLct9R1Ik;
    public static SupportEquals_d2032f rj2oTU;
    public static final ba1 ul9uLJUM;
    public static volatile int whjgU;
    public static final SupportEtxmi_0ad8ed ezDzCv6 = new SupportEtxmi_0ad8ed(new XjXER(4), false, -462955438);
    public static final uho1HVB ADIKda = new uho1HVB(false);
    public static final uho1HVB AAWjF6fH = new uho1HVB(true);
    public static final String[] QVd7WzeM = {"text/*", "application/csv", "application/vnd.ms-excel", "application/octet-stream"};
    public static final NAQmzX ETXmI = new NAQmzX(1.164f, 16.0f, 1.596f, -0.392f, -0.813f, 2.017f);
    public static final NAQmzX yzolvGg = new NAQmzX(1.164f, 16.0f, 1.793f, -0.213f, -0.533f, 2.112f);
    public static final NAQmzX LyrUgTu = new NAQmzX(1.0f, 0.0f, 1.402f, -0.344f, -0.714f, 1.772f);
    public static final NAQmzX wZgCypW = new NAQmzX(1.0f, 0.0f, 1.5748f, -0.1873f, -0.4681f, 1.8556f);
    public static final C0015a9 K9OlLG = new C0015a9(28);
    public static final ak0 VqSO4Lt = new ak0(11);

    static {
        int i = 3;
        ul9uLJUM = new ba1("COMPLETING_ALREADY", i);
        l844Z = new ba1("COMPLETING_WAITING_CHILDREN", i);
        UgSSdblux = new ba1("COMPLETING_RETRY", i);
        HFMOOd6dn = new ba1("TOO_LATE_TO_CANCEL", i);
        pCMOplmOO = new ba1("SEALED", i);
    }

    public static final fPHcPXCO A05T2PMh(Support_205ba0 skjdi) {
        if (!(skjdi instanceof LpWftIoY)) {
            return new fPHcPXCO(1, skjdi);
        }
        fPHcPXCO fphcpxcoAAWjF6fH = ((LpWftIoY) skjdi).AAWjF6fH();
        if (fphcpxcoAAWjF6fH != null) {
            if (!fphcpxcoAAWjF6fH.wG8XtF()) {
                fphcpxcoAAWjF6fH = null;
            }
            if (fphcpxcoAAWjF6fH != null) {
                return fphcpxcoAAWjF6fH;
            }
        }
        return new fPHcPXCO(2, skjdi);
    }

    public static final void AAWjF6fH(Support_1d9714 xxxbs8, Support_7dc2da oeH2scV0n, boolean z, Support_428db6 qSmcwHoKz, dMxuUsHB dmxuushb, SupportEtxmi_0ad8ed i5TUgJER, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        int i2;
        FrameStepManager.observeFrameStepMode();
        a9wpCYS.tGbU5au(-1134296466);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.HFMOOd6dn(xxxbs8) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(oeH2scV0n) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.pCMOplmOO(z) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(qSmcwHoKz) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(dmxuushb) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(null) ? 131072 : Parser.ARGC_LIMIT;
        }
        if ((1572864 & i) == 0) {
            i2 |= a9wpCYS.ADIKda(i5TUgJER) ? 1048576 : 524288;
        }
        int i3 = i2;
        if (a9wpCYS.EdgpIq(i3 & 1, (599187 & i3) != 599186)) {
            a9wpCYS.rinpGNjq6(977045485);
            Object objNypfFTf = a9wpCYS.NypfFTf();
            if (objNypfFTf == Support_67dc41.f6rOkeW) {
                objNypfFTf = H6OWkXZ5h.ETXmI(a9wpCYS);
            }
            SupportF6rokew_2e472b fz3a4Var = (SupportF6rokew_2e472b) objNypfFTf;
            a9wpCYS.VqSO4Lt(false);
            tJZwnV tjzwnv = Foxmjk.f6rOkeW;
            Support_1d9714 xxxbs8L844Z = xxxbs8.l844Z(MinimumInteractiveModifier.f6rOkeW);
            float f = NetworkCallback_011370.rj2oTU;
            long jEzDzCv6 = ViewClickListener_5f63a4.ezDzCv6(NetworkCallback_011370.rGxYDgGQl + f + f, 40.0f);
            FillElement fillElement = Suki_32756f.f6rOkeW;
            Support_1d9714 xxxbs8L844Z2 = AbstractC0998t4.l844Z(FrameStepManager.attachClickModifier(SupportEzdzcv6_eee0ac.whjgU(SupportA05t2pmh_8603db.kYyJL6z(Suki_32756f.K9OlLG(xxxbs8L844Z, Z6fZ8Q.whjgU(jEzDzCv6), Z6fZ8Q.f6rOkeW(jEzDzCv6)), qSmcwHoKz), z ? dmxuushb.f6rOkeW : dmxuushb.ezDzCv6, qSmcwHoKz), fz3a4Var, Jw7CVvN.f6rOkeW(0.0f, 7, false), z, new SupportEquals_01a2ce(0), oeH2scV0n, 8));
            Support_2ada6a brWb7vUl9uLJUM = wu3fxQOM.ul9uLJUM(SupportA05t2pmh_dab2b6.wZgCypW, false);
            int iYjE2wtb2 = lEaEuxc.YjE2wtb2(a9wpCYS);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS.yzolvGg();
            Support_1d9714 xxxbs8HnbcH = SupportA05t2pmh_673af7.hnbcH(a9wpCYS, xxxbs8L844Z2);
            Support_4c702f.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = SupportF6rokew_5c7f72.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, SupportF6rokew_5c7f72.UgSSdblux, brWb7vUl9uLJUM);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, SupportF6rokew_5c7f72.l844Z, sLvc5MhYzolvGg);
            B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(iYjE2wtb2))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iYjE2wtb2, a9wpCYS, iYjE2wtb2, b4nhmkOZi);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, SupportF6rokew_5c7f72.ul9uLJUM, xxxbs8HnbcH);
            gFtJR2g0.ezDzCv6(SupportAawjf6fh_94613f.UgSSdblux(z ? dmxuushb.whjgU : dmxuushb.ul9uLJUM, Ucrd6dHCp.f6rOkeW), i5TUgJER, a9wpCYS, ((i3 >> 15) & Token.DOT) | 8);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new mfQtOocA6(xxxbs8, oeH2scV0n, z, qSmcwHoKz, dmxuushb, i5TUgJER, i);
        }
    }

    public static SupportEquals_1a8804 ABtCvv() {
        return SupportEquals_1a8804.LyrUgTu;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    /* JADX WARN: Code duplicated, block: B:27:0x0044  */
    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0056  */
    /* JADX WARN: Code duplicated, block: B:37:0x005f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0068  */
    /* JADX WARN: Code duplicated, block: B:42:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00af  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:73:0x0108  */
    /* JADX WARN: Code duplicated, block: B:74:0x010b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0114  */
    /* JADX WARN: Code duplicated, block: B:82:0x0152  */
    /* JADX WARN: Code duplicated, block: B:85:0x0161  */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    public static final void ADIKda(Support_7dc2da oeH2scV0n, Support_1d9714 xxxbs8, boolean z, dMxuUsHB dmxuushb, Support_428db6 qSmcwHoKz, SupportEtxmi_0ad8ed i5TUgJER, SupportUhkhm3qdn_117c78 a9wpCYS, int i, int i2) {
        int i3;
        Support_1d9714 xxxbs9;
        int i4;
        boolean z2;
        int i5;
        int i6;
        boolean z3;
        dMxuUsHB dmxuushb2;
        Support_1d9714 xxxbs10;
        boolean z4;
        Support_428db6 qSmcwHoKz2;
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS;
        Support_1d9714 xxxbs11;
        long j;
        AuZolZg1 auZolZg1;
        dMxuUsHB dmxuushb3;
        long j2;
        long j3;
        long jEzDzCv6;
        long j4;
        int i7;
        Support_428db6 qSmcwHoKzF6rOkeW;
        Support_1d9714 xxxbs12;
        boolean z5;
        int i8;
        a9wpCYS.tGbU5au(1413012038);
        if ((i & 6) == 0) {
            i3 = (a9wpCYS.ADIKda(oeH2scV0n) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 == 0) {
            if ((i & 48) == 0) {
                xxxbs9 = xxxbs8;
                i3 |= a9wpCYS.HFMOOd6dn(xxxbs9) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    z2 = z;
                    if (a9wpCYS.pCMOplmOO(z2)) {
                        i5 = 256;
                    } else {
                        i5 = Token.CATCH;
                    }
                    i3 |= i5;
                }
                if ((i & 3072) == 0) {
                    i3 |= 1024;
                }
                i6 = i3 | 24576;
                if ((196608 & i) == 0) {
                    i6 = 90112 | i3;
                }
                if ((1572864 & i) != 0) {
                    if (a9wpCYS.ADIKda(i5TUgJER)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i6 |= i8;
                }
                if ((599187 & i6) != 599186) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (a9wpCYS.EdgpIq(i6 & 1, z3)) {
                    a9wpCYS.nRQYckxJL();
                    if ((i & 1) != 0 || a9wpCYS.YjE2wtb2()) {
                        if (i9 != 0) {
                            xxxbs11 = SupportF6rokew_26d7e9.f6rOkeW;
                        } else {
                            xxxbs11 = xxxbs9;
                        }
                        boolean z6 = i4 == 0 ? z2 : true;
                        j = ((SupportAawjf6fh_e30dd9) a9wpCYS.QVd7WzeM(Ucrd6dHCp.f6rOkeW)).f6rOkeW;
                        auZolZg1 = (AuZolZg1) a9wpCYS.QVd7WzeM(frhJOs.f6rOkeW);
                        dmxuushb3 = auZolZg1.rinpGNjq6;
                        if (dmxuushb3 == null) {
                            long j5 = SupportAawjf6fh_e30dd9.ETXmI;
                            dmxuushb3 = new dMxuUsHB(j5, j, j5, SupportAawjf6fh_e30dd9.ezDzCv6(j, 0.38f));
                            j2 = j;
                            auZolZg1.rinpGNjq6 = dmxuushb3;
                        } else {
                            j2 = j;
                        }
                        j3 = dmxuushb3.whjgU;
                        if (!SupportAawjf6fh_e30dd9.ul9uLJUM(j3, j2)) {
                            jEzDzCv6 = SupportAawjf6fh_e30dd9.ezDzCv6(j2, 0.38f);
                            long j6 = dmxuushb3.f6rOkeW;
                            long j7 = dmxuushb3.ezDzCv6;
                            if (j2 != 16) {
                                j4 = j2;
                            } else {
                                j4 = j3;
                            }
                            if (jEzDzCv6 == 16) {
                                jEzDzCv6 = dmxuushb3.ul9uLJUM;
                            }
                            dmxuushb3 = new dMxuUsHB(j6, j4, j7, jEzDzCv6);
                        }
                        i7 = i6 & (-465921);
                        qSmcwHoKzF6rOkeW = dFlWMLlNw.f6rOkeW(NetworkCallback_011370.qLct9R1Ik, a9wpCYS);
                        xxxbs12 = xxxbs11;
                        dmxuushb2 = dmxuushb3;
                        z5 = z6;
                    } else {
                        a9wpCYS.VIhQS3();
                        dmxuushb2 = dmxuushb;
                        i7 = i6 & (-465921);
                        xxxbs12 = xxxbs9;
                        z5 = z2;
                        qSmcwHoKzF6rOkeW = qSmcwHoKz;
                    }
                    a9wpCYS.qLct9R1Ik();
                    int i10 = i7 << 3;
                    AAWjF6fH(xxxbs12, oeH2scV0n, z5, qSmcwHoKzF6rOkeW, dmxuushb2, i5TUgJER, a9wpCYS, ((i7 >> 3) & 14) | (i10 & Token.DOT) | (i7 & 896) | (i10 & 458752) | (i7 & 3670016));
                    qSmcwHoKz2 = qSmcwHoKzF6rOkeW;
                    z4 = z5;
                    xxxbs10 = xxxbs12;
                } else {
                    a9wpCYS.VIhQS3();
                    dmxuushb2 = dmxuushb;
                    xxxbs10 = xxxbs9;
                    z4 = z2;
                    qSmcwHoKz2 = qSmcwHoKz;
                }
                d1j8kzvblVarV1apS = a9wpCYS.v1apS();
                if (d1j8kzvblVarV1apS != null) {
                    d1j8kzvblVarV1apS.ul9uLJUM = new khF5iL(oeH2scV0n, xxxbs10, z4, dmxuushb2, qSmcwHoKz2, i5TUgJER, i, i2);
                }
            }
            i3 |= 384;
            z2 = z;
            if ((i & 3072) == 0) {
                i3 |= 1024;
            }
            i6 = i3 | 24576;
            if ((196608 & i) == 0) {
                i6 = 90112 | i3;
            }
            if ((1572864 & i) != 0) {
                if (a9wpCYS.ADIKda(i5TUgJER)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i6 |= i8;
            }
            if ((599187 & i6) != 599186) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (a9wpCYS.EdgpIq(i6 & 1, z3)) {
                a9wpCYS.nRQYckxJL();
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        xxxbs11 = SupportF6rokew_26d7e9.f6rOkeW;
                    } else {
                        xxxbs11 = xxxbs9;
                    }
                    if (i4 == 0) {
                    }
                    j = ((SupportAawjf6fh_e30dd9) a9wpCYS.QVd7WzeM(Ucrd6dHCp.f6rOkeW)).f6rOkeW;
                    auZolZg1 = (AuZolZg1) a9wpCYS.QVd7WzeM(frhJOs.f6rOkeW);
                    dmxuushb3 = auZolZg1.rinpGNjq6;
                    if (dmxuushb3 == null) {
                        long j8 = SupportAawjf6fh_e30dd9.ETXmI;
                        dmxuushb3 = new dMxuUsHB(j8, j, j8, SupportAawjf6fh_e30dd9.ezDzCv6(j, 0.38f));
                        j2 = j;
                        auZolZg1.rinpGNjq6 = dmxuushb3;
                    } else {
                        j2 = j;
                    }
                    j3 = dmxuushb3.whjgU;
                    if (!SupportAawjf6fh_e30dd9.ul9uLJUM(j3, j2)) {
                        jEzDzCv6 = SupportAawjf6fh_e30dd9.ezDzCv6(j2, 0.38f);
                        long j9 = dmxuushb3.f6rOkeW;
                        long j10 = dmxuushb3.ezDzCv6;
                        if (j2 != 16) {
                            j4 = j2;
                        } else {
                            j4 = j3;
                        }
                        if (jEzDzCv6 == 16) {
                            jEzDzCv6 = dmxuushb3.ul9uLJUM;
                        }
                        dmxuushb3 = new dMxuUsHB(j9, j4, j10, jEzDzCv6);
                    }
                    i7 = i6 & (-465921);
                    qSmcwHoKzF6rOkeW = dFlWMLlNw.f6rOkeW(NetworkCallback_011370.qLct9R1Ik, a9wpCYS);
                    xxxbs12 = xxxbs11;
                    dmxuushb2 = dmxuushb3;
                    z5 = z6;
                } else {
                    if (i9 != 0) {
                        xxxbs11 = SupportF6rokew_26d7e9.f6rOkeW;
                    } else {
                        xxxbs11 = xxxbs9;
                    }
                    if (i4 == 0) {
                    }
                    j = ((SupportAawjf6fh_e30dd9) a9wpCYS.QVd7WzeM(Ucrd6dHCp.f6rOkeW)).f6rOkeW;
                    auZolZg1 = (AuZolZg1) a9wpCYS.QVd7WzeM(frhJOs.f6rOkeW);
                    dmxuushb3 = auZolZg1.rinpGNjq6;
                    if (dmxuushb3 == null) {
                        long j11 = SupportAawjf6fh_e30dd9.ETXmI;
                        dmxuushb3 = new dMxuUsHB(j11, j, j11, SupportAawjf6fh_e30dd9.ezDzCv6(j, 0.38f));
                        j2 = j;
                        auZolZg1.rinpGNjq6 = dmxuushb3;
                    } else {
                        j2 = j;
                    }
                    j3 = dmxuushb3.whjgU;
                    if (!SupportAawjf6fh_e30dd9.ul9uLJUM(j3, j2)) {
                        jEzDzCv6 = SupportAawjf6fh_e30dd9.ezDzCv6(j2, 0.38f);
                        long j12 = dmxuushb3.f6rOkeW;
                        long j13 = dmxuushb3.ezDzCv6;
                        if (j2 != 16) {
                            j4 = j2;
                        } else {
                            j4 = j3;
                        }
                        if (jEzDzCv6 == 16) {
                            jEzDzCv6 = dmxuushb3.ul9uLJUM;
                        }
                        dmxuushb3 = new dMxuUsHB(j12, j4, j13, jEzDzCv6);
                    }
                    i7 = i6 & (-465921);
                    qSmcwHoKzF6rOkeW = dFlWMLlNw.f6rOkeW(NetworkCallback_011370.qLct9R1Ik, a9wpCYS);
                    xxxbs12 = xxxbs11;
                    dmxuushb2 = dmxuushb3;
                    z5 = z6;
                }
                a9wpCYS.qLct9R1Ik();
                int i11 = i7 << 3;
                AAWjF6fH(xxxbs12, oeH2scV0n, z5, qSmcwHoKzF6rOkeW, dmxuushb2, i5TUgJER, a9wpCYS, ((i7 >> 3) & 14) | (i11 & Token.DOT) | (i7 & 896) | (i11 & 458752) | (i7 & 3670016));
                qSmcwHoKz2 = qSmcwHoKzF6rOkeW;
                z4 = z5;
                xxxbs10 = xxxbs12;
            } else {
                a9wpCYS.VIhQS3();
                dmxuushb2 = dmxuushb;
                xxxbs10 = xxxbs9;
                z4 = z2;
                qSmcwHoKz2 = qSmcwHoKz;
            }
            d1j8kzvblVarV1apS = a9wpCYS.v1apS();
            if (d1j8kzvblVarV1apS != null) {
                d1j8kzvblVarV1apS.ul9uLJUM = new khF5iL(oeH2scV0n, xxxbs10, z4, dmxuushb2, qSmcwHoKz2, i5TUgJER, i, i2);
            }
        }
        i3 |= 48;
        xxxbs9 = xxxbs8;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                z2 = z;
                if (a9wpCYS.pCMOplmOO(z2)) {
                    i5 = 256;
                } else {
                    i5 = Token.CATCH;
                }
                i3 |= i5;
            }
            if ((i & 3072) == 0) {
                i3 |= 1024;
            }
            i6 = i3 | 24576;
            if ((196608 & i) == 0) {
                i6 = 90112 | i3;
            }
            if ((1572864 & i) != 0) {
                if (a9wpCYS.ADIKda(i5TUgJER)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i6 |= i8;
            }
            if ((599187 & i6) != 599186) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (a9wpCYS.EdgpIq(i6 & 1, z3)) {
                a9wpCYS.nRQYckxJL();
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        xxxbs11 = SupportF6rokew_26d7e9.f6rOkeW;
                    } else {
                        xxxbs11 = xxxbs9;
                    }
                    if (i4 == 0) {
                    }
                    j = ((SupportAawjf6fh_e30dd9) a9wpCYS.QVd7WzeM(Ucrd6dHCp.f6rOkeW)).f6rOkeW;
                    auZolZg1 = (AuZolZg1) a9wpCYS.QVd7WzeM(frhJOs.f6rOkeW);
                    dmxuushb3 = auZolZg1.rinpGNjq6;
                    if (dmxuushb3 == null) {
                        long j14 = SupportAawjf6fh_e30dd9.ETXmI;
                        dmxuushb3 = new dMxuUsHB(j14, j, j14, SupportAawjf6fh_e30dd9.ezDzCv6(j, 0.38f));
                        j2 = j;
                        auZolZg1.rinpGNjq6 = dmxuushb3;
                    } else {
                        j2 = j;
                    }
                    j3 = dmxuushb3.whjgU;
                    if (!SupportAawjf6fh_e30dd9.ul9uLJUM(j3, j2)) {
                        jEzDzCv6 = SupportAawjf6fh_e30dd9.ezDzCv6(j2, 0.38f);
                        long j15 = dmxuushb3.f6rOkeW;
                        long j16 = dmxuushb3.ezDzCv6;
                        if (j2 != 16) {
                            j4 = j2;
                        } else {
                            j4 = j3;
                        }
                        if (jEzDzCv6 == 16) {
                            jEzDzCv6 = dmxuushb3.ul9uLJUM;
                        }
                        dmxuushb3 = new dMxuUsHB(j15, j4, j16, jEzDzCv6);
                    }
                    i7 = i6 & (-465921);
                    qSmcwHoKzF6rOkeW = dFlWMLlNw.f6rOkeW(NetworkCallback_011370.qLct9R1Ik, a9wpCYS);
                    xxxbs12 = xxxbs11;
                    dmxuushb2 = dmxuushb3;
                    z5 = z6;
                } else {
                    if (i9 != 0) {
                        xxxbs11 = SupportF6rokew_26d7e9.f6rOkeW;
                    } else {
                        xxxbs11 = xxxbs9;
                    }
                    if (i4 == 0) {
                    }
                    j = ((SupportAawjf6fh_e30dd9) a9wpCYS.QVd7WzeM(Ucrd6dHCp.f6rOkeW)).f6rOkeW;
                    auZolZg1 = (AuZolZg1) a9wpCYS.QVd7WzeM(frhJOs.f6rOkeW);
                    dmxuushb3 = auZolZg1.rinpGNjq6;
                    if (dmxuushb3 == null) {
                        long j17 = SupportAawjf6fh_e30dd9.ETXmI;
                        dmxuushb3 = new dMxuUsHB(j17, j, j17, SupportAawjf6fh_e30dd9.ezDzCv6(j, 0.38f));
                        j2 = j;
                        auZolZg1.rinpGNjq6 = dmxuushb3;
                    } else {
                        j2 = j;
                    }
                    j3 = dmxuushb3.whjgU;
                    if (!SupportAawjf6fh_e30dd9.ul9uLJUM(j3, j2)) {
                        jEzDzCv6 = SupportAawjf6fh_e30dd9.ezDzCv6(j2, 0.38f);
                        long j18 = dmxuushb3.f6rOkeW;
                        long j19 = dmxuushb3.ezDzCv6;
                        if (j2 != 16) {
                            j4 = j2;
                        } else {
                            j4 = j3;
                        }
                        if (jEzDzCv6 == 16) {
                            jEzDzCv6 = dmxuushb3.ul9uLJUM;
                        }
                        dmxuushb3 = new dMxuUsHB(j18, j4, j19, jEzDzCv6);
                    }
                    i7 = i6 & (-465921);
                    qSmcwHoKzF6rOkeW = dFlWMLlNw.f6rOkeW(NetworkCallback_011370.qLct9R1Ik, a9wpCYS);
                    xxxbs12 = xxxbs11;
                    dmxuushb2 = dmxuushb3;
                    z5 = z6;
                }
                a9wpCYS.qLct9R1Ik();
                int i12 = i7 << 3;
                AAWjF6fH(xxxbs12, oeH2scV0n, z5, qSmcwHoKzF6rOkeW, dmxuushb2, i5TUgJER, a9wpCYS, ((i7 >> 3) & 14) | (i12 & Token.DOT) | (i7 & 896) | (i12 & 458752) | (i7 & 3670016));
                qSmcwHoKz2 = qSmcwHoKzF6rOkeW;
                z4 = z5;
                xxxbs10 = xxxbs12;
            } else {
                a9wpCYS.VIhQS3();
                dmxuushb2 = dmxuushb;
                xxxbs10 = xxxbs9;
                z4 = z2;
                qSmcwHoKz2 = qSmcwHoKz;
            }
            d1j8kzvblVarV1apS = a9wpCYS.v1apS();
            if (d1j8kzvblVarV1apS != null) {
                d1j8kzvblVarV1apS.ul9uLJUM = new khF5iL(oeH2scV0n, xxxbs10, z4, dmxuushb2, qSmcwHoKz2, i5TUgJER, i, i2);
            }
        }
        i3 |= 384;
        z2 = z;
        if ((i & 3072) == 0) {
            i3 |= 1024;
        }
        i6 = i3 | 24576;
        if ((196608 & i) == 0) {
            i6 = 90112 | i3;
        }
        if ((1572864 & i) != 0) {
            if (a9wpCYS.ADIKda(i5TUgJER)) {
                i8 = 1048576;
            } else {
                i8 = 524288;
            }
            i6 |= i8;
        }
        if ((599187 & i6) != 599186) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (a9wpCYS.EdgpIq(i6 & 1, z3)) {
            a9wpCYS.nRQYckxJL();
            if ((i & 1) != 0) {
                if (i9 != 0) {
                    xxxbs11 = SupportF6rokew_26d7e9.f6rOkeW;
                } else {
                    xxxbs11 = xxxbs9;
                }
                if (i4 == 0) {
                }
                j = ((SupportAawjf6fh_e30dd9) a9wpCYS.QVd7WzeM(Ucrd6dHCp.f6rOkeW)).f6rOkeW;
                auZolZg1 = (AuZolZg1) a9wpCYS.QVd7WzeM(frhJOs.f6rOkeW);
                dmxuushb3 = auZolZg1.rinpGNjq6;
                if (dmxuushb3 == null) {
                    long j110 = SupportAawjf6fh_e30dd9.ETXmI;
                    dmxuushb3 = new dMxuUsHB(j110, j, j110, SupportAawjf6fh_e30dd9.ezDzCv6(j, 0.38f));
                    j2 = j;
                    auZolZg1.rinpGNjq6 = dmxuushb3;
                } else {
                    j2 = j;
                }
                j3 = dmxuushb3.whjgU;
                if (!SupportAawjf6fh_e30dd9.ul9uLJUM(j3, j2)) {
                    jEzDzCv6 = SupportAawjf6fh_e30dd9.ezDzCv6(j2, 0.38f);
                    long j111 = dmxuushb3.f6rOkeW;
                    long j112 = dmxuushb3.ezDzCv6;
                    if (j2 != 16) {
                        j4 = j2;
                    } else {
                        j4 = j3;
                    }
                    if (jEzDzCv6 == 16) {
                        jEzDzCv6 = dmxuushb3.ul9uLJUM;
                    }
                    dmxuushb3 = new dMxuUsHB(j111, j4, j112, jEzDzCv6);
                }
                i7 = i6 & (-465921);
                qSmcwHoKzF6rOkeW = dFlWMLlNw.f6rOkeW(NetworkCallback_011370.qLct9R1Ik, a9wpCYS);
                xxxbs12 = xxxbs11;
                dmxuushb2 = dmxuushb3;
                z5 = z6;
            } else {
                if (i9 != 0) {
                    xxxbs11 = SupportF6rokew_26d7e9.f6rOkeW;
                } else {
                    xxxbs11 = xxxbs9;
                }
                if (i4 == 0) {
                }
                j = ((SupportAawjf6fh_e30dd9) a9wpCYS.QVd7WzeM(Ucrd6dHCp.f6rOkeW)).f6rOkeW;
                auZolZg1 = (AuZolZg1) a9wpCYS.QVd7WzeM(frhJOs.f6rOkeW);
                dmxuushb3 = auZolZg1.rinpGNjq6;
                if (dmxuushb3 == null) {
                    long j113 = SupportAawjf6fh_e30dd9.ETXmI;
                    dmxuushb3 = new dMxuUsHB(j113, j, j113, SupportAawjf6fh_e30dd9.ezDzCv6(j, 0.38f));
                    j2 = j;
                    auZolZg1.rinpGNjq6 = dmxuushb3;
                } else {
                    j2 = j;
                }
                j3 = dmxuushb3.whjgU;
                if (!SupportAawjf6fh_e30dd9.ul9uLJUM(j3, j2)) {
                    jEzDzCv6 = SupportAawjf6fh_e30dd9.ezDzCv6(j2, 0.38f);
                    long j114 = dmxuushb3.f6rOkeW;
                    long j115 = dmxuushb3.ezDzCv6;
                    if (j2 != 16) {
                        j4 = j2;
                    } else {
                        j4 = j3;
                    }
                    if (jEzDzCv6 == 16) {
                        jEzDzCv6 = dmxuushb3.ul9uLJUM;
                    }
                    dmxuushb3 = new dMxuUsHB(j114, j4, j115, jEzDzCv6);
                }
                i7 = i6 & (-465921);
                qSmcwHoKzF6rOkeW = dFlWMLlNw.f6rOkeW(NetworkCallback_011370.qLct9R1Ik, a9wpCYS);
                xxxbs12 = xxxbs11;
                dmxuushb2 = dmxuushb3;
                z5 = z6;
            }
            a9wpCYS.qLct9R1Ik();
            int i13 = i7 << 3;
            AAWjF6fH(xxxbs12, oeH2scV0n, z5, qSmcwHoKzF6rOkeW, dmxuushb2, i5TUgJER, a9wpCYS, ((i7 >> 3) & 14) | (i13 & Token.DOT) | (i7 & 896) | (i13 & 458752) | (i7 & 3670016));
            qSmcwHoKz2 = qSmcwHoKzF6rOkeW;
            z4 = z5;
            xxxbs10 = xxxbs12;
        } else {
            a9wpCYS.VIhQS3();
            dmxuushb2 = dmxuushb;
            xxxbs10 = xxxbs9;
            z4 = z2;
            qSmcwHoKz2 = qSmcwHoKz;
        }
        d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new khF5iL(oeH2scV0n, xxxbs10, z4, dmxuushb2, qSmcwHoKz2, i5TUgJER, i, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final iYGErAw52 BeCsUfuE(WPeoRG wPeoRG) {
        if ((wPeoRG.QVd7WzeM & 2) != 0) {
            if (wPeoRG instanceof iYGErAw52) {
                return (iYGErAw52) wPeoRG;
            }
            if (wPeoRG instanceof QHaOL) {
                WPeoRG wPeoRG2 = ((QHaOL) wPeoRG).kYyJL6z;
                while (wPeoRG2 != 0) {
                    if (wPeoRG2 instanceof iYGErAw52) {
                        return (iYGErAw52) wPeoRG2;
                    }
                    wPeoRG2 = (!(wPeoRG2 instanceof QHaOL) || (wPeoRG2.QVd7WzeM & 2) == 0) ? wPeoRG2.LyrUgTu : ((QHaOL) wPeoRG2).kYyJL6z;
                }
            }
        }
        return null;
    }

    public static final void CaRhJh1(sBrs9isV1 sbrs9isv1) {
        c9yJgA c9yjga;
        MKA2OqNGg mKA2OqNGgTGbU5au = tGbU5au(sbrs9isv1);
        if (mKA2OqNGgTGbU5au.efpUr || (c9yjga = ((x1Yof7A) IB3qeDb.f6rOkeW(mKA2OqNGgTGbU5au)).DeqBrqJkz) == null) {
            return;
        }
        c9yjga.ul9uLJUM.f6rOkeW.JDp16(mKA2OqNGgTGbU5au.AAWjF6fH, new pT1JkEEf(c9yjga, mKA2OqNGgTGbU5au));
    }

    public static final void DeqBrqJkz(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                SupportA05t2pmh_3b707e.yzolvGg(th, th2);
            }
        }
    }

    public static final void ETXmI(Object obj, int i, YUeN5ejVD yUeN5ejVD, SupportEtxmi_0ad8ed i5TUgJER, SupportUhkhm3qdn_117c78 a9wpCYS, int i2) {
        int i3;
        a9wpCYS.tGbU5au(872548579);
        if ((i2 & 6) == 0) {
            i3 = (a9wpCYS.ADIKda(obj) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= a9wpCYS.l844Z(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= a9wpCYS.ADIKda(yUeN5ejVD) ? 256 : Token.CATCH;
        }
        if ((i2 & 3072) == 0) {
            i3 |= a9wpCYS.ADIKda(i5TUgJER) ? 2048 : 1024;
        }
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 1171) != 1170)) {
            boolean zHFMOOd6dn = a9wpCYS.HFMOOd6dn(obj) | a9wpCYS.HFMOOd6dn(yUeN5ejVD);
            Object objNypfFTf = a9wpCYS.NypfFTf();
            Object obj2 = Support_67dc41.f6rOkeW;
            if (zHFMOOd6dn || objNypfFTf == obj2) {
                objNypfFTf = new Zfyyh2riz(obj, yUeN5ejVD);
                a9wpCYS.IlzY9q(objNypfFTf);
            }
            Zfyyh2riz zfyyh2riz = (Zfyyh2riz) objNypfFTf;
            zfyyh2riz.ezDzCv6 = i;
            SupportUgssdblux_75f6ef v5wTnZ = zfyyh2riz.HFMOOd6dn;
            GYt7G gYt7G = P67xYTz0y.f6rOkeW;
            Zfyyh2riz zfyyh2riz2 = (Zfyyh2riz) a9wpCYS.QVd7WzeM(gYt7G);
            pXEiAqk pxeiaqkKYyJL6z = eUIIUBuip.kYyJL6z();
            Support_c5689e dlg4iL844Z = pxeiaqkKYyJL6z != null ? pxeiaqkKYyJL6z.l844Z() : null;
            pXEiAqk pxeiaqkU7AVZt5 = eUIIUBuip.u7AVZt5(pxeiaqkKYyJL6z);
            try {
                if (zfyyh2riz2 != ((Zfyyh2riz) v5wTnZ.getValue())) {
                    v5wTnZ.setValue(zfyyh2riz2);
                    if (zfyyh2riz.ul9uLJUM > 0) {
                        Zfyyh2riz zfyyh2riz3 = zfyyh2riz.l844Z;
                        if (zfyyh2riz3 != null) {
                            zfyyh2riz3.whjgU();
                        }
                        if (zfyyh2riz2 != null) {
                            zfyyh2riz2.f6rOkeW();
                        } else {
                            zfyyh2riz2 = null;
                        }
                        zfyyh2riz.l844Z = zfyyh2riz2;
                    }
                }
                eUIIUBuip.efpUr(pxeiaqkKYyJL6z, pxeiaqkU7AVZt5, dlg4iL844Z);
                boolean zHFMOOd6dn2 = a9wpCYS.HFMOOd6dn(zfyyh2riz);
                Object objNypfFTf2 = a9wpCYS.NypfFTf();
                if (zHFMOOd6dn2 || objNypfFTf2 == obj2) {
                    objNypfFTf2 = new knpFlr2(13, zfyyh2riz);
                    a9wpCYS.IlzY9q(objNypfFTf2);
                }
                SupportA05t2pmh_673af7.pCMOplmOO(zfyyh2riz, (Support_c5689e) objNypfFTf2, a9wpCYS);
                gFtJR2g0.ezDzCv6(gYt7G.f6rOkeW(zfyyh2riz), i5TUgJER, a9wpCYS, ((i3 >> 6) & Token.DOT) | 8);
            } catch (Throwable th) {
                eUIIUBuip.efpUr(pxeiaqkKYyJL6z, pxeiaqkU7AVZt5, dlg4iL844Z);
                throw th;
            }
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new vIJXVK(obj, i, yUeN5ejVD, i5TUgJER, i2);
        }
    }

    public static final SupportEquals_d2032f EdgpIq() {
        SupportEquals_d2032f pKZt48 = rj2oTU;
        if (pKZt48 != null) {
            return pKZt48;
        }
        SupportF6rokew_1548f2 d5fsfvv1s = new SupportF6rokew_1548f2("Filled.FileUpload", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        SupportEquals_d69b16 t6lqm57d = new SupportEquals_d69b16(SupportAawjf6fh_e30dd9.whjgU);
        SupportAawjf6fh_f68b9b ol8hshfc = new SupportAawjf6fh_f68b9b();
        ol8hshfc.AAWjF6fH(9.0f, 16.0f);
        ol8hshfc.HFMOOd6dn(6.0f);
        ol8hshfc.LyrUgTu(-6.0f);
        ol8hshfc.HFMOOd6dn(4.0f);
        ol8hshfc.ADIKda(-7.0f, -7.0f);
        ol8hshfc.ADIKda(-7.0f, 7.0f);
        ol8hshfc.HFMOOd6dn(4.0f);
        ol8hshfc.ezDzCv6();
        lwH0w.LjzdkTaiR(ol8hshfc, 5.0f, 18.0f, 14.0f, 2.0f);
        ol8hshfc.pCMOplmOO(5.0f, 20.0f);
        ol8hshfc.ezDzCv6();
        SupportF6rokew_1548f2.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        SupportEquals_d2032f pKZt48WhjgU = d5fsfvv1s.whjgU();
        rj2oTU = pKZt48WhjgU;
        return pKZt48WhjgU;
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 24261. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:99)
        */
    public static final void HFMOOd6dn(p000.eCfmV r55, p000.AQxJ86p36 r56, java.lang.String r57, java.util.Map r58, p000.ljNPIuUHy r59, long r60, long r62, int r64, support.Support_c5689e r65, support.SupportUhkhm3qdn_117c78 r66, int r67) {
        /*
            Method dump skipped, instruction units count: 2426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: support.SupportA05t2pmh_bd99de.HFMOOd6dn(eCfmV, AQxJ86p36, java.lang.String, java.util.Map, ljNPIuUHy, long, long, int, Support_c5689e, SupportUhkhm3qdn_117c78, int):void");
    }

    public static int HyZdy(Context context, String str) {
        if (str == null) {
            NetworkCallback_dd8298.HFMOOd6dn("permission must be non-null");
            return 0;
        }
        if (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        return new UBMYtm9M(context).f6rOkeW.areNotificationsEnabled() ? 0 : -1;
    }

    public static void IexGxNR(float[] fArr, float[] fArr2, jKjpnh jkjpnh, boolean z, float f) {
        jkjpnh.getClass();
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            float fMin = fArr[i];
            float f2 = fArr2[i];
            if (z) {
                f2 = 1.0f - f2;
            }
            float fJ8bBm6Bc = p54LN8d.j8bBm6Bc(f, 0.0f, 1.0f) * p54LN8d.j8bBm6Bc(f2, 0.0f, 1.0f);
            switch (XlJxtH.f6rOkeW[jkjpnh.ordinal()]) {
                case 1:
                    fMin -= fJ8bBm6Bc;
                    if (fMin < 0.0f) {
                        fMin = 0.0f;
                    }
                    break;
                case 2:
                    fMin *= fJ8bBm6Bc;
                    break;
                case 3:
                    fMin = Math.min(fMin, fJ8bBm6Bc);
                    break;
                case 4:
                    break;
                case 5:
                    fMin += fJ8bBm6Bc;
                    if (fMin > 1.0f) {
                        fMin = 1.0f;
                    }
                    break;
                case 6:
                    fMin = Math.max(fMin, fJ8bBm6Bc);
                    break;
                case 7:
                    fMin = Math.abs(fMin - fJ8bBm6Bc);
                    break;
                default:
                    NetworkCallback_dd8298.ADIKda();
                    return;
            }
            fArr[i] = fMin;
        }
    }

    public static final void JDp16(vu2EyTO vu2eyto, WPeoRG wPeoRG) {
        vu2EyTO vu2eytoNccOKIk2y = tGbU5au(wPeoRG).nccOKIk2y();
        int i = vu2eytoNccOKIk2y.QVd7WzeM - 1;
        Object[] objArr = vu2eytoNccOKIk2y.ADIKda;
        if (i < objArr.length) {
            while (i >= 0) {
                vu2eyto.ezDzCv6((WPeoRG) ((MKA2OqNGg) objArr[i]).HyZdy.wZgCypW);
                i--;
            }
        }
    }

    public static final Object JYycKj(Object obj) {
        Xty5I xty5I;
        DR0mxsHQd dR0mxsHQd = obj instanceof DR0mxsHQd ? (DR0mxsHQd) obj : null;
        return (dR0mxsHQd == null || (xty5I = dR0mxsHQd.f6rOkeW) == null) ? obj : xty5I;
    }

    public static final void Je7HgT(SupportF6rokew_1548f2 d5fsfvv1s, int i, int i2, Support_c5689e dlg4i) {
        SupportEquals_d69b16 t6lqm57d = new SupportEquals_d69b16(SupportAawjf6fh_e30dd9.whjgU);
        int i3 = eYdkT.f6rOkeW;
        SupportAawjf6fh_f68b9b ol8hshfc = new SupportAawjf6fh_f68b9b();
        dlg4i.invoke(ol8hshfc);
        SupportF6rokew_1548f2.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, null, 1.0f, t6lqm57d, 2.0f, i, i2, 4.0f);
    }

    public static final void K9OlLG(int i, SupportUhkhm3qdn_117c78 a9wpCYS, Support_7dc2da oeH2scV0n, SupportEquals_d2032f pKZt48, String str, boolean z) {
        String str2;
        int i2;
        SupportUhkhm3qdn_117c78 a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(805012013);
        if ((i & 6) == 0) {
            str2 = str;
            i2 = (a9wpCYS2.HFMOOd6dn(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS2.HFMOOd6dn(pKZt48) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS2.pCMOplmOO(z) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.ADIKda(oeH2scV0n) ? 2048 : 1024;
        }
        byte b = 0;
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            long j = z ? SupportAawjf6fh_53f22f.IexGxNR : SupportAawjf6fh_53f22f.NypfFTf;
            SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
            Support_1d9714 xxxbs8K9OlLG = androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.K9OlLG(SupportEzdzcv6_eee0ac.HFMOOd6dn(SupportEzdzcv6_eee0ac.whjgU(SupportA05t2pmh_8603db.kYyJL6z(Suki_32756f.AAWjF6fH(ag92vGOx1, 36.0f, 0.0f, 2), SupportEzdzcv6_ed8c25.whjgU(8.0f)), SupportAawjf6fh_53f22f.K9OlLG, SupportA05t2pmh_a6ff8b.l844Z), z, null, null, oeH2scV0n, 14), 10.0f, 0.0f, 2);
            SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(new SupportQvd7wzem_713fd1(6.0f, true, new SupportInvoke_e5e3ca(3, b)), SupportA05t2pmh_dab2b6.O6GpiiET, a9wpCYS2, 54);
            int iHashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8K9OlLG);
            Support_4c702f.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = SupportF6rokew_5c7f72.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.UgSSdblux, wf0ukyyF6rOkeW);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.l844Z, sLvc5MhYzolvGg);
            B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, b4nhmkOZi);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.ul9uLJUM, xxxbs8HnbcH);
            SupportF6rokew_d4c550.f6rOkeW(pKZt48, null, Suki_32756f.wZgCypW(ag92vGOx1, 16.0f), j, a9wpCYS2, ((i2 >> 3) & 14) | 432, 0);
            SupportA05t2pmh_3b707e.pCMOplmOO(str2, null, j, SupportBecsufue_41d3a8.kYyJL6z(12), null, null, 0L, 0, null, 0.0f, a9wpCYS, (i2 & 14) | 3072, 1010);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS2.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new keItQ(str, pKZt48, z, oeH2scV0n, i, 2);
        }
    }

    public static final String LjzdkTaiR(Support_d4d68a bcoboemnl, Support_d4d68a bcoboemnl2, int i) {
        String str;
        if (kYyJL6z(bcoboemnl) && (str = (String) BVWVeKmIb.rhcemTaC((List) bcoboemnl2.getValue(), i)) != null) {
            if (SupportA05t2pmh_43dce3.M2b6zB(str)) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        return String.valueOf(i + 1);
    }

    public static final void LyrUgTu(boolean z, List list, Support_7dc2da oeH2scV0n, Support_c5689e dlg4i, Support_c5689e dlg4i2, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        FrameStepManager.observeFrameStepMode();
        oeH2scV0n.getClass();
        dlg4i.getClass();
        dlg4i2.getClass();
        a9wpCYS.tGbU5au(1816388626);
        int i2 = i | (a9wpCYS.ADIKda(list) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(oeH2scV0n) ? 2048 : 1024) | (a9wpCYS.ADIKda(dlg4i) ? 16384 : 8192) | (a9wpCYS.ADIKda(dlg4i2) ? 131072 : Parser.ARGC_LIMIT);
        if (a9wpCYS.EdgpIq(i2 & 1, (74899 & i2) != 74898)) {
            Support_d4d68a bcoboemnlNxY6Wnl = SupportA05t2pmh_c9af92.nxY6Wnl(oeH2scV0n, a9wpCYS);
            Support_d4d68a bcoboemnlNxY6Wnl2 = SupportA05t2pmh_c9af92.nxY6Wnl(dlg4i, a9wpCYS);
            Support_d4d68a bcoboemnlNxY6Wnl3 = SupportA05t2pmh_c9af92.nxY6Wnl(dlg4i2, a9wpCYS);
            Support_d4d68a bcoboemnlNxY6Wnl4 = SupportA05t2pmh_c9af92.nxY6Wnl(list, a9wpCYS);
            Support_d4d68a bcoboemnlNxY6Wnl5 = SupportA05t2pmh_c9af92.nxY6Wnl(a9wpCYS.QVd7WzeM(RyRPy.ETXmI), a9wpCYS);
            Object objNypfFTf = a9wpCYS.NypfFTf();
            Object obj = Support_67dc41.f6rOkeW;
            if (objNypfFTf == obj) {
                objNypfFTf = SupportA05t2pmh_c9af92.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(objNypfFTf);
            }
            Support_d4d68a bcoboemnl = (Support_d4d68a) objNypfFTf;
            Object objNypfFTf2 = a9wpCYS.NypfFTf();
            if (objNypfFTf2 == obj) {
                objNypfFTf2 = H6OWkXZ5h.yzolvGg(-1, a9wpCYS);
            }
            rDGEZzxE rdgezzxe = (rDGEZzxE) objNypfFTf2;
            Object objNypfFTf3 = a9wpCYS.NypfFTf();
            if (objNypfFTf3 == obj) {
                objNypfFTf3 = SupportA05t2pmh_c9af92.Nz1TwXGk(new SupportAawjf6fh_8e9b58(0L));
                a9wpCYS.IlzY9q(objNypfFTf3);
            }
            Support_d4d68a bcoboemnl2 = (Support_d4d68a) objNypfFTf3;
            Object objNypfFTf4 = a9wpCYS.NypfFTf();
            if (objNypfFTf4 == obj) {
                objNypfFTf4 = new kOZGlkKc();
                a9wpCYS.IlzY9q(objNypfFTf4);
            }
            kOZGlkKc kozglkkc = (kOZGlkKc) objNypfFTf4;
            SupportF6rokew_c7bf0d vflyhMKYyJL6z = HQZUzW.kYyJL6z(a9wpCYS);
            Object obj2 = (RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO);
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((tvjmYNh9j) it.next()).f6rOkeW);
            }
            boolean zHFMOOd6dn = a9wpCYS.HFMOOd6dn(arrayList) | a9wpCYS.HFMOOd6dn(vflyhMKYyJL6z) | a9wpCYS.HFMOOd6dn(obj2);
            Object objNypfFTf5 = a9wpCYS.NypfFTf();
            Object obj3 = objNypfFTf5;
            if (zHFMOOd6dn || objNypfFTf5 == obj) {
                k9aSAXlAz k9asaxlaz = new k9aSAXlAz(0L, SupportBecsufue_41d3a8.kYyJL6z(12), SupportEquals_1a8804.LyrUgTu, null, null, null, 0L, 0, 0L, null, 16777209);
                ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj4 = arrayList.get(i3);
                    i3++;
                    String str = (String) obj4;
                    SupportF6rokew_c7bf0d vflyhM = vflyhMKYyJL6z;
                    arrayList2.add(SupportF6rokew_c7bf0d.f6rOkeW(vflyhM, str, k9asaxlaz, 0L, 1004));
                    vflyhMKYyJL6z = vflyhM;
                }
                a9wpCYS.IlzY9q(arrayList2);
                obj3 = arrayList2;
            }
            List list2 = (List) obj3;
            if (1.0f <= 0.0d) {
                v5QFy.f6rOkeW("invalid weight; must be greater than zero");
            }
            Support_1d9714 xxxbs8VqSO4Lt = N1wyc.VqSO4Lt(Suki_32756f.ezDzCv6(new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 1.0f), ((Boolean) bcoboemnl.getValue()).booleanValue() ? 1.0f : 0.0f);
            boolean zADIKda = a9wpCYS.ADIKda(kozglkkc);
            Object objNypfFTf6 = a9wpCYS.NypfFTf();
            if (zADIKda || objNypfFTf6 == obj) {
                objNypfFTf6 = new knpFlr2(25, kozglkkc);
                a9wpCYS.IlzY9q(objNypfFTf6);
            }
            Support_1d9714 xxxbs8Ul9uLJUM = androidx.compose.p003ui.layout.SupportEzdzcv6_eee0ac.ul9uLJUM(xxxbs8VqSO4Lt, (Support_c5689e) objNypfFTf6);
            boolean zADIKda2 = a9wpCYS.ADIKda(list2);
            Object objNypfFTf7 = a9wpCYS.NypfFTf();
            if (zADIKda2 || objNypfFTf7 == obj) {
                objNypfFTf7 = new wD1oe4(list2, (Object) bcoboemnl, (Object) bcoboemnl2, (Object) rdgezzxe, 7);
                a9wpCYS.IlzY9q(objNypfFTf7);
            }
            Support_1d9714 xxxbs8EzDzCv6 = androidx.compose.p003ui.draw.SupportEzdzcv6_eee0ac.ezDzCv6(xxxbs8Ul9uLJUM, (Support_c5689e) objNypfFTf7);
            boolean zHFMOOd6dn2 = a9wpCYS.HFMOOd6dn(bcoboemnlNxY6Wnl4) | a9wpCYS.HFMOOd6dn(bcoboemnlNxY6Wnl) | a9wpCYS.ADIKda(kozglkkc) | a9wpCYS.HFMOOd6dn(bcoboemnlNxY6Wnl2) | a9wpCYS.HFMOOd6dn(bcoboemnlNxY6Wnl5) | a9wpCYS.HFMOOd6dn(bcoboemnlNxY6Wnl3);
            Object objNypfFTf8 = a9wpCYS.NypfFTf();
            if (zHFMOOd6dn2 || objNypfFTf8 == obj) {
                objNypfFTf8 = new MlLi8yw(kozglkkc, bcoboemnlNxY6Wnl4, bcoboemnlNxY6Wnl, bcoboemnl2, rdgezzxe, bcoboemnl, bcoboemnlNxY6Wnl5, bcoboemnlNxY6Wnl2, bcoboemnlNxY6Wnl3);
                bcoboemnl = bcoboemnl;
                a9wpCYS.IlzY9q(objNypfFTf8);
            }
            Support_1d9714 xxxbs8F6rOkeW = xSvDYbMr.f6rOkeW(xxxbs8EzDzCv6, SupportTostring_a86e5b.f6rOkeW, (PointerInputEventHandler) objNypfFTf8);
            boolean zHFMOOd6dn3 = a9wpCYS.HFMOOd6dn(bcoboemnlNxY6Wnl);
            Object objNypfFTf9 = a9wpCYS.NypfFTf();
            if (zHFMOOd6dn3 || objNypfFTf9 == obj) {
                objNypfFTf9 = new b87gYzZ(bcoboemnlNxY6Wnl, 8);
                a9wpCYS.IlzY9q(objNypfFTf9);
            }
            Support_1d9714 xxxbs8F6rOkeW2 = JJERC.f6rOkeW(xxxbs8F6rOkeW, false, (Support_c5689e) objNypfFTf9);
            dJrprtRJ djrprtrj = SupportA05t2pmh_dab2b6.wZgCypW;
            Support_2ada6a brWb7vUl9uLJUM = wu3fxQOM.ul9uLJUM(djrprtrj, false);
            int iHashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS.yzolvGg();
            Support_1d9714 xxxbs8HnbcH = SupportA05t2pmh_673af7.hnbcH(a9wpCYS, xxxbs8F6rOkeW2);
            Support_4c702f.whjgU.getClass();
            Support_7dc2da oeH2scV0n2 = SupportF6rokew_5c7f72.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(oeH2scV0n2);
            } else {
                a9wpCYS.tbvUv();
            }
            B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.UgSSdblux;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi, brWb7vUl9uLJUM);
            B4nhmkOZi b4nhmkOZi2 = SupportF6rokew_5c7f72.l844Z;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, sLvc5MhYzolvGg);
            B4nhmkOZi b4nhmkOZi3 = SupportF6rokew_5c7f72.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(iHashCode))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS, iHashCode, b4nhmkOZi3);
            }
            B4nhmkOZi b4nhmkOZi4 = SupportF6rokew_5c7f72.ul9uLJUM;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, xxxbs8HnbcH);
            Support_1d9714 xxxbs8WhjgU = SupportEzdzcv6_eee0ac.whjgU(Suki_32756f.ezDzCv6, ((Boolean) bcoboemnl.getValue()).booleanValue() ? SupportAawjf6fh_53f22f.K9OlLG : SupportAawjf6fh_e30dd9.ETXmI, SupportEzdzcv6_ed8c25.f6rOkeW);
            Support_2ada6a brWb7vUl9uLJUM2 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
            int iHashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg2 = a9wpCYS.yzolvGg();
            Support_1d9714 xxxbs8HnbcH2 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS, xxxbs8WhjgU);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(oeH2scV0n2);
            } else {
                a9wpCYS.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi, brWb7vUl9uLJUM2);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, sLvc5MhYzolvGg2);
            if (a9wpCYS.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(iHashCode2))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode2, a9wpCYS, iHashCode2, b4nhmkOZi3);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, xxxbs8HnbcH2);
            SupportF6rokew_d4c550.f6rOkeW((SupportEquals_d2032f) dqGlHv.HFMOOd6dn.getValue(), null, HQZUzW.YjE2wtb2(Suki_32756f.wZgCypW(SupportF6rokew_26d7e9.f6rOkeW, 24.0f), z ? -1.0f : 1.0f, 1.0f), FrameStepManager.getButtonTint(SupportAawjf6fh_e30dd9.l844Z), a9wpCYS, 3120, 0);
            a9wpCYS.VqSO4Lt(true);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new e1hDne(z, list, oeH2scV0n, dlg4i, dlg4i2, i);
        }
    }

    public static final G03L4g M2b6zB(sBrs9isV1 sbrs9isv1) {
        G03L4g g03L4g = tGbU5au(sbrs9isv1).O6GpiiET;
        if (g03L4g != null) {
            return g03L4g;
        }
        throw SupportAawjf6fh_94613f.l844Z("This node does not have an owner.");
    }

    public static float[] NypfFTf(utsFAYc utsfayc, float[] fArr, float f, float f2) {
        int i;
        int i2;
        int i3;
        int i4;
        int[] iArr = utsfayc.whjgU;
        int iEzDzCv6 = HnToppe.ezDzCv6(utsfayc, f, f2);
        if (iEzDzCv6 < 0) {
            return null;
        }
        float[] fArr2 = new float[3];
        HnToppe.f6rOkeW(utsfayc.f6rOkeW, iArr, iEzDzCv6, f, f2, fArr2);
        int i5 = iEzDzCv6 * 3;
        int i6 = iArr[i5];
        int i7 = iArr[i5 + 1];
        int i8 = iArr[i5 + 2] * 2;
        int i9 = i8 + 1;
        if (i9 >= fArr.length || (i2 = (i = i6 * 2) + 1) >= fArr.length || (i4 = (i3 = i7 * 2) + 1) >= fArr.length) {
            return null;
        }
        float f3 = fArr2[0];
        float f4 = fArr[i] * f3;
        float f5 = fArr2[1];
        float f6 = (fArr[i3] * f5) + f4;
        float f7 = fArr2[2];
        return new float[]{(fArr[i8] * f7) + f6, (f7 * fArr[i9]) + (f5 * fArr[i4]) + (f3 * fArr[i2])};
    }

    public static final void Nz1TwXGk(SupportAawjf6fh_f68b9b ol8hshfc, float f, float f2) {
        ol8hshfc.AAWjF6fH(f, f2);
        ol8hshfc.UgSSdblux(f + 4.0f);
        ol8hshfc.yzolvGg(f2 + 4.0f);
        ol8hshfc.UgSSdblux(f);
        ol8hshfc.ezDzCv6();
    }

    public static final void O6GpiiET(Context context, Support_169a62 clntcv2m, Support_c5689e dlg4i, boolean z, String str, String str2) {
        if (str == null || SupportA05t2pmh_43dce3.M2b6zB(str)) {
            str = null;
        }
        if (str == null) {
            SupportF6rokew_333122.whjgU(context, str2, false);
            return;
        }
        if (str.length() > 262144) {
            SupportF6rokew_333122.whjgU(context, clntcv2m.tn9In(), false);
            return;
        }
        ArrayList arrayListWhjgU = vjHMP.whjgU(str);
        if (!arrayListWhjgU.isEmpty()) {
            int size = arrayListWhjgU.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListWhjgU.get(i);
                i++;
                List list = (List) obj;
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((String) it.next()).length() > 0) {
                            dlg4i.invoke(vnhhF08tq(nRQYckxJL(arrayListWhjgU), z));
                            return;
                        }
                    }
                }
            }
        }
        SupportF6rokew_333122.whjgU(context, str2, false);
    }

    public static final void OR3ZV9Ue(int i, int i2, f84bunf f84bunfVar) {
        f84bunfVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = (~i) & i2;
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(f84bunfVar.HFMOOd6dn(i4));
            }
            i3 >>>= 1;
        }
        throw new QwQMzMC6(f84bunfVar.f6rOkeW(), arrayList);
    }

    public static final void QVd7WzeM(Support_7dc2da oeH2scV0n, SupportEtxmi_0ad8ed i5TUgJER, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        Support_7dc2da oeH2scV0n2;
        SupportUhkhm3qdn_117c78 a9wpCYS2;
        oeH2scV0n.getClass();
        a9wpCYS.tGbU5au(266493756);
        int i2 = 2;
        int i3 = (a9wpCYS.ADIKda(oeH2scV0n) ? 4 : 2) | i;
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 19) != 18)) {
            oeH2scV0n2 = oeH2scV0n;
            a9wpCYS2 = a9wpCYS;
            lEaEuxc.HFMOOd6dn(oeH2scV0n2, new eoLs3DHP(39, false, false), ViewClickListener_5f63a4.ABtCvv(526744787, new x7sEPHqYK(oeH2scV0n, i5TUgJER), a9wpCYS), a9wpCYS2, (i3 & 14) | 432, 0);
        } else {
            oeH2scV0n2 = oeH2scV0n;
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS2.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new x7sEPHqYK(oeH2scV0n2, i5TUgJER, i, i2);
        }
    }

    public static final sqkxMv2h QsFrG(SupportAawjf6fh_c3b515 abstractC1066uz, Support_c5689e dlg4i, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        a9wpCYS.oi1me3gJ(-1408504823);
        SupportA05t2pmh_c9af92.nxY6Wnl(abstractC1066uz, a9wpCYS);
        Support_d4d68a bcoboemnlNxY6Wnl = SupportA05t2pmh_c9af92.nxY6Wnl(dlg4i, a9wpCYS);
        String str = (String) L8WylxF6.qLct9R1Ik(new Object[0], null, h3ukQ.QVd7WzeM, a9wpCYS, 3080, 6);
        jtMa5 jtma5 = eRjjE.f6rOkeW;
        a9wpCYS.oi1me3gJ(1418020823);
        Activity_390153 tfo73nw = (Activity_390153) a9wpCYS.QVd7WzeM(eRjjE.f6rOkeW);
        if (tfo73nw == null) {
            Context baseContext = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    baseContext = null;
                    break;
                }
                if (baseContext instanceof Activity_390153) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            tfo73nw = (Activity_390153) baseContext;
        }
        a9wpCYS.VqSO4Lt(false);
        if (tfo73nw == null) {
            xd5R7wH.UgSSdblux("No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner");
            return null;
        }
        rDW3mB rdw3mb = tfo73nw.rGxYDgGQl;
        a9wpCYS.oi1me3gJ(-3687241);
        Object objNypfFTf = a9wpCYS.NypfFTf();
        Object obj = Support_67dc41.f6rOkeW;
        if (objNypfFTf == obj) {
            objNypfFTf = new jh0Bz();
            a9wpCYS.IlzY9q(objNypfFTf);
        }
        a9wpCYS.VqSO4Lt(false);
        jh0Bz jh0bz = (jh0Bz) objNypfFTf;
        a9wpCYS.oi1me3gJ(-3687241);
        Object objNypfFTf2 = a9wpCYS.NypfFTf();
        if (objNypfFTf2 == obj) {
            objNypfFTf2 = new sqkxMv2h(jh0bz);
            a9wpCYS.IlzY9q(objNypfFTf2);
        }
        a9wpCYS.VqSO4Lt(false);
        sqkxMv2h sqkxmv2h = (sqkxMv2h) objNypfFTf2;
        Ql9S8cx ql9S8cx = new Ql9S8cx(jh0bz, rdw3mb, str, abstractC1066uz, bcoboemnlNxY6Wnl);
        boolean zHFMOOd6dn = a9wpCYS.HFMOOd6dn(rdw3mb) | a9wpCYS.HFMOOd6dn(str) | a9wpCYS.HFMOOd6dn(abstractC1066uz);
        Object objNypfFTf3 = a9wpCYS.NypfFTf();
        if (zHFMOOd6dn || objNypfFTf3 == obj) {
            objNypfFTf3 = new PRbpKfl(ql9S8cx);
            a9wpCYS.IlzY9q(objNypfFTf3);
        }
        a9wpCYS.VqSO4Lt(false);
        return sqkxmv2h;
    }

    public static boolean RJNeFuOXC(String str) {
        str.getClass();
        if (str.length() > 0) {
            for (int i = 0; i < str.length(); i++) {
                if (Character.isDigit(str.charAt(i))) {
                }
            }
            return true;
        }
        return false;
    }

    public static final void UgSSdblux(ArrayList arrayList, ArrayList arrayList2, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        boolean z;
        SupportUhkhm3qdn_117c78 a9wpCYS2 = a9wpCYS;
        Rn7KVJ rn7KVJ = SupportA05t2pmh_dab2b6.rGxYDgGQl;
        pn7NluK0v pn7nluk0v = NetworkCallback_011370.f6rOkeW;
        a9wpCYS2.tGbU5au(-1604432193);
        int i2 = i | (a9wpCYS2.ADIKda(arrayList) ? 4 : 2) | (a9wpCYS2.ADIKda(arrayList2) ? 32 : 16);
        byte b = 0;
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            List listTDwmhV29 = BVWVeKmIb.tDwmhV29(arrayList, 5);
            SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
            Support_1d9714 xxxbs8UgSSdblux = Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f);
            uTZMx utzmxF6rOkeW = f5wae.f6rOkeW(new SupportQvd7wzem_713fd1(2.0f, true, new SupportInvoke_e5e3ca(3, b)), SupportA05t2pmh_dab2b6.LjzdkTaiR, a9wpCYS2, 6);
            int iHashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8UgSSdblux);
            Support_4c702f.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = SupportF6rokew_5c7f72.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.UgSSdblux;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, utzmxF6rOkeW);
            B4nhmkOZi b4nhmkOZi2 = SupportF6rokew_5c7f72.l844Z;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, sLvc5MhYzolvGg);
            B4nhmkOZi b4nhmkOZi3 = SupportF6rokew_5c7f72.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, b4nhmkOZi3);
            }
            B4nhmkOZi b4nhmkOZi4 = SupportF6rokew_5c7f72.ul9uLJUM;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, xxxbs8HnbcH);
            Support_1d9714 xxxbs8UgSSdblux2 = Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f);
            SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(pn7nluk0v, rn7KVJ, a9wpCYS2, 0);
            int iHashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg2 = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH2 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8UgSSdblux2);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, wf0ukyyF6rOkeW);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, sLvc5MhYzolvGg2);
            if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode2))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode2, a9wpCYS2, iHashCode2, b4nhmkOZi3);
            }
            Iterator itQLct9R1Ik = SupportAawjf6fh_94613f.qLct9R1Ik(a9wpCYS2, xxxbs8HnbcH2, b4nhmkOZi4, -817117329, listTDwmhV29);
            while (itQLct9R1Ik.hasNext()) {
                SupportEzdzcv6_65f9f5.whjgU((String) itQLct9R1Ik.next(), androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.qLct9R1Ik(new LayoutWeightElement(1.0f, true), 0.0f, 0.0f, 4.0f, 0.0f, 11), SupportAawjf6fh_53f22f.nxY6Wnl, SupportBecsufue_41d3a8.kYyJL6z(10), null, SupportEquals_1a8804.K9OlLG, null, 0L, null, 0L, 2, false, 1, 0, null, null, a9wpCYS, 1597824, 24960, 241576);
                ag92vGOx1 = ag92vGOx1;
                a9wpCYS2 = a9wpCYS;
                listTDwmhV29 = listTDwmhV29;
                rn7KVJ = rn7KVJ;
                pn7nluk0v = pn7nluk0v;
            }
            Rn7KVJ rn7KVJ2 = rn7KVJ;
            pn7NluK0v pn7nluk0v2 = pn7nluk0v;
            List list = listTDwmhV29;
            SupportF6rokew_26d7e9 ag92vGOx2 = ag92vGOx1;
            a9wpCYS2.VqSO4Lt(false);
            boolean z2 = true;
            a9wpCYS2.VqSO4Lt(true);
            wu3fxQOM.f6rOkeW(SupportEzdzcv6_eee0ac.whjgU(Suki_32756f.ADIKda(Suki_32756f.UgSSdblux(ag92vGOx2, 1.0f), 1.0f, 1.0f), SupportAawjf6fh_53f22f.rGxYDgGQl, SupportA05t2pmh_a6ff8b.l844Z), a9wpCYS2, 6);
            a9wpCYS2.rinpGNjq6(1729320512);
            char c = 4;
            for (List list2 : BVWVeKmIb.tDwmhV29(arrayList2, 4)) {
                Support_1d9714 xxxbs8UgSSdblux3 = Suki_32756f.UgSSdblux(ag92vGOx2, 1.0f);
                Rn7KVJ rn7KVJ3 = rn7KVJ2;
                pn7NluK0v pn7nluk0v3 = pn7nluk0v2;
                SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW2 = SupportF6rokew_3e9484.f6rOkeW(pn7nluk0v3, rn7KVJ3, a9wpCYS2, 0);
                int iHashCode3 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SupportUgssdblux_0b671b sLvc5MhYzolvGg3 = a9wpCYS2.yzolvGg();
                Support_1d9714 xxxbs8HnbcH3 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8UgSSdblux3);
                Support_4c702f.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR6 = SupportF6rokew_5c7f72.whjgU;
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR6);
                } else {
                    a9wpCYS2.tbvUv();
                }
                SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.UgSSdblux, wf0ukyyF6rOkeW2);
                SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.l844Z, sLvc5MhYzolvGg3);
                B4nhmkOZi b4nhmkOZi5 = SupportF6rokew_5c7f72.HFMOOd6dn;
                if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode3))) {
                    SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode3, a9wpCYS2, iHashCode3, b4nhmkOZi5);
                }
                SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.ul9uLJUM, xxxbs8HnbcH3);
                a9wpCYS2.rinpGNjq6(1761544903);
                Iterator it = oq9Xze3p.udFZ2CUi(list).iterator();
                while (true) {
                    vga4y9f vga4y9fVar = (vga4y9f) it;
                    if (vga4y9fVar.QVd7WzeM) {
                        String str = (String) BVWVeKmIb.rhcemTaC(list2, vga4y9fVar.nextInt());
                        if (str == null) {
                            str = "";
                        }
                        SupportEzdzcv6_65f9f5.whjgU(str, androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.qLct9R1Ik(new LayoutWeightElement(1.0f, z2), 0.0f, 0.0f, 4.0f, 0.0f, 11), SupportAawjf6fh_53f22f.IexGxNR, SupportBecsufue_41d3a8.kYyJL6z(10), null, null, null, 0L, null, 0L, 2, false, 1, 0, null, null, a9wpCYS, 24960, 24960, 241640);
                        a9wpCYS2 = a9wpCYS;
                        list2 = list2;
                        rn7KVJ3 = rn7KVJ3;
                        pn7nluk0v3 = pn7nluk0v3;
                        z2 = true;
                        c = 4;
                    }
                }
                rn7KVJ2 = rn7KVJ3;
                a9wpCYS2.VqSO4Lt(false);
                z2 = true;
                a9wpCYS2.VqSO4Lt(true);
                pn7nluk0v2 = pn7nluk0v3;
                c = 4;
            }
            a9wpCYS2.VqSO4Lt(false);
            if (arrayList2.size() > 4) {
                a9wpCYS2.rinpGNjq6(2069872341);
                z = z2;
                SupportEzdzcv6_65f9f5.whjgU("窶ｦ", null, SupportAawjf6fh_53f22f.udFZ2CUi, SupportBecsufue_41d3a8.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24966, 0, 262122);
                a9wpCYS2 = a9wpCYS;
            } else {
                z = z2;
                a9wpCYS2.rinpGNjq6(2060457517);
            }
            a9wpCYS2.VqSO4Lt(false);
            a9wpCYS2.VqSO4Lt(z);
        } else {
            a9wpCYS2.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS2.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new aKkBB3WU(arrayList, arrayList2, i, 12);
        }
    }

    public static SupportEquals_1a8804 UhKhm3qDn() {
        return SupportEquals_1a8804.K9OlLG;
    }

    public static final LfEb3 VIhQS3(p6aM5 p6am5, float f, float f2, Support_c5689e dlg4i) {
        p6am5.getClass();
        return new LfEb3(SupportAawjf6fh_913689.lfEweIeJ(p6am5, f, f2, dlg4i), 1);
    }

    public static final void VqSO4Lt(String str, int i, yLL1s yll1s, Support_c5689e dlg4i, Support_c5689e dlg4i2, SupportUhkhm3qdn_117c78 a9wpCYS, int i2) {
        a9wpCYS.tGbU5au(-92983044);
        int i3 = i2 | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.l844Z(i) ? 32 : 16) | (a9wpCYS.ADIKda(yll1s) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(dlg4i2) ? 16384 : 8192);
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 9363) != 9362)) {
            SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
            Support_1d9714 xxxbs8UgSSdblux = Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f);
            int i4 = L4D3H2.whjgU;
            Support_1d9714 xxxbs8QLct9R1Ik = androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.qLct9R1Ik(SupportEzdzcv6_eee0ac.whjgU(SupportA05t2pmh_8603db.kYyJL6z(Suki_32756f.pCMOplmOO(xxxbs8UgSSdblux, 40.0f), SupportEzdzcv6_ed8c25.whjgU(8.0f)), SupportAawjf6fh_53f22f.K9OlLG, SupportA05t2pmh_a6ff8b.l844Z), 10.0f, 0.0f, 0.0f, 0.0f, 14);
            SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(NetworkCallback_011370.f6rOkeW, SupportA05t2pmh_dab2b6.O6GpiiET, a9wpCYS, 48);
            int iHashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS.yzolvGg();
            Support_1d9714 xxxbs8HnbcH = SupportA05t2pmh_673af7.hnbcH(a9wpCYS, xxxbs8QLct9R1Ik);
            Support_4c702f.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = SupportF6rokew_5c7f72.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.UgSSdblux;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi, wf0ukyyF6rOkeW);
            B4nhmkOZi b4nhmkOZi2 = SupportF6rokew_5c7f72.l844Z;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, sLvc5MhYzolvGg);
            B4nhmkOZi b4nhmkOZi3 = SupportF6rokew_5c7f72.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(iHashCode))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS, iHashCode, b4nhmkOZi3);
            }
            B4nhmkOZi b4nhmkOZi4 = SupportF6rokew_5c7f72.ul9uLJUM;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, xxxbs8HnbcH);
            SupportA05t2pmh_3b707e.pCMOplmOO(str, Suki_32756f.rj2oTU(ag92vGOx1, 96.0f), SupportAawjf6fh_53f22f.IexGxNR, SupportBecsufue_41d3a8.kYyJL6z(12), null, null, 0L, 0, null, 0.0f, a9wpCYS, (i3 & 14) | 3504, 1008);
            Support_1d9714 xxxbs8EzDzCv6 = Suki_32756f.ezDzCv6(new LayoutWeightElement(1.0f, true), 1.0f);
            Support_2ada6a brWb7vUl9uLJUM = wu3fxQOM.ul9uLJUM(SupportA05t2pmh_dab2b6.wZgCypW, false);
            int iHashCode2 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg2 = a9wpCYS.yzolvGg();
            Support_1d9714 xxxbs8HnbcH2 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS, xxxbs8EzDzCv6);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi, brWb7vUl9uLJUM);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, sLvc5MhYzolvGg2);
            if (a9wpCYS.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(iHashCode2))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode2, a9wpCYS, iHashCode2, b4nhmkOZi3);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, xxxbs8HnbcH2);
            boolean zADIKda = a9wpCYS.ADIKda(yll1s) | ((57344 & i3) == 16384);
            Object objNypfFTf = a9wpCYS.NypfFTf();
            if (zADIKda || objNypfFTf == Support_67dc41.f6rOkeW) {
                objNypfFTf = new SupportInvoke_e311db(dlg4i2, 11, yll1s);
                a9wpCYS.IlzY9q(objNypfFTf);
            }
            sZJ9jWcP.f6rOkeW(i, (Support_c5689e) objNypfFTf, yll1s, null, dlg4i, 0, false, 0L, Suki_32756f.ezDzCv6, a9wpCYS, (i3 & 896) | ((i3 >> 3) & 14) | 100663296 | 24576, 232);
            a9wpCYS.VqSO4Lt(true);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new my2ujXwbl(str, i, yll1s, dlg4i, dlg4i2, i2);
        }
    }

    public static String WfEYtijf(String str, char c) {
        str.getClass();
        if (!RJNeFuOXC(str) || !SupportA05t2pmh_43dce3.EdgpIq("xyz", c)) {
            NetworkCallback_dd8298.wZgCypW("Failed requirement.");
            return null;
        }
        return "bone:" + str + ":rotation." + c;
    }

    public static final void YjE2wtb2(eCfmV ecfmv, Z0ijdx5D z0ijdx5D, Support_c5689e dlg4i, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        Support_c5689e dlg4i2;
        float fFloatValue;
        int i2;
        SupportUhkhm3qdn_117c78 a9wpCYS2 = a9wpCYS;
        String str = z0ijdx5D.f6rOkeW;
        a9wpCYS2.tGbU5au(-575185792);
        int i3 = (a9wpCYS2.ADIKda(ecfmv) ? 4 : 2) | i | (a9wpCYS2.ADIKda(z0ijdx5D) ? 32 : 16);
        if ((i & 384) == 0) {
            i3 |= a9wpCYS2.ADIKda(dlg4i) ? 256 : Token.CATCH;
        }
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & Token.DOTDOT) != 146)) {
            Support_169a62 clntcv2m = (Support_169a62) a9wpCYS2.QVd7WzeM(OiS52pa.f6rOkeW);
            String strK9OlLG = AzTh91e.K9OlLG(str);
            boolean zDeqBrqJkz = ecfmv.DeqBrqJkz(strK9OlLG);
            str.getClass();
            Z0ijdx5D z0ijdx5DQKXwb9 = ecfmv.qKXwb9(str);
            if (z0ijdx5DQKXwb9 == null) {
                fFloatValue = 0.0f;
            } else {
                Float f = (Float) ecfmv.l844Z.get(AzTh91e.K9OlLG(str));
                fFloatValue = f != null ? f.floatValue() : z0ijdx5DQKXwb9.QVd7WzeM;
            }
            int iNz1TwXGk = p54LN8d.Nz1TwXGk(QJYaQJypl.JYycKj(fFloatValue), 0, 100);
            SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
            Support_1d9714 xxxbs8UgSSdblux = Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f);
            int i4 = L4D3H2.whjgU;
            Support_1d9714 xxxbs8QLct9R1Ik = androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.qLct9R1Ik(SupportEzdzcv6_eee0ac.whjgU(SupportA05t2pmh_8603db.kYyJL6z(Suki_32756f.pCMOplmOO(xxxbs8UgSSdblux, 40.0f), SupportEzdzcv6_ed8c25.whjgU(8.0f)), SupportAawjf6fh_53f22f.K9OlLG, SupportA05t2pmh_a6ff8b.l844Z), 10.0f, 0.0f, 0.0f, 0.0f, 14);
            SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(NetworkCallback_011370.f6rOkeW, SupportA05t2pmh_dab2b6.O6GpiiET, a9wpCYS2, 48);
            int iHashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8QLct9R1Ik);
            Support_4c702f.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = SupportF6rokew_5c7f72.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.UgSSdblux;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, wf0ukyyF6rOkeW);
            B4nhmkOZi b4nhmkOZi2 = SupportF6rokew_5c7f72.l844Z;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, sLvc5MhYzolvGg);
            B4nhmkOZi b4nhmkOZi3 = SupportF6rokew_5c7f72.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, b4nhmkOZi3);
            }
            B4nhmkOZi b4nhmkOZi4 = SupportF6rokew_5c7f72.ul9uLJUM;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, xxxbs8HnbcH);
            int i5 = i3;
            SupportA05t2pmh_3b707e.pCMOplmOO(clntcv2m.ttsFboFV4("weight"), Suki_32756f.rj2oTU(ag92vGOx1, 96.0f), SupportAawjf6fh_53f22f.IexGxNR, SupportBecsufue_41d3a8.kYyJL6z(12), null, null, 0L, 0, null, 0.0f, a9wpCYS, 3504, 1008);
            a9wpCYS2 = a9wpCYS;
            Support_1d9714 xxxbs8EzDzCv6 = Suki_32756f.ezDzCv6(new LayoutWeightElement(1.0f, true), 1.0f);
            Support_2ada6a brWb7vUl9uLJUM = wu3fxQOM.ul9uLJUM(SupportA05t2pmh_dab2b6.wZgCypW, false);
            int iHashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg2 = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH2 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8EzDzCv6);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, brWb7vUl9uLJUM);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, sLvc5MhYzolvGg2);
            if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode2))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode2, a9wpCYS2, iHashCode2, b4nhmkOZi3);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, xxxbs8HnbcH2);
            if (zDeqBrqJkz) {
                a9wpCYS2.rinpGNjq6(-815683746);
                i2 = i5;
                boolean zADIKda = a9wpCYS2.ADIKda(ecfmv) | ((i2 & 896) == 256) | a9wpCYS2.ADIKda(z0ijdx5D);
                Object objNypfFTf = a9wpCYS2.NypfFTf();
                ss1 ss1Var = Support_67dc41.f6rOkeW;
                if (zADIKda || objNypfFTf == ss1Var) {
                    objNypfFTf = new f1nT5(13, dlg4i, ecfmv, z0ijdx5D);
                    a9wpCYS2.IlzY9q(objNypfFTf);
                }
                Support_c5689e dlg4i3 = (Support_c5689e) objNypfFTf;
                yLL1s yll1s = new yLL1s(0, 100, 1);
                Object objNypfFTf2 = a9wpCYS2.NypfFTf();
                if (objNypfFTf2 == ss1Var) {
                    objNypfFTf2 = new tSurZN(8);
                    a9wpCYS2.IlzY9q(objNypfFTf2);
                }
                sZJ9jWcP.f6rOkeW(iNz1TwXGk, dlg4i3, yll1s, null, (Support_c5689e) objNypfFTf2, 0, false, 0L, Suki_32756f.ezDzCv6, a9wpCYS2, 100687872, 232);
                a9wpCYS2.VqSO4Lt(false);
            } else {
                i2 = i5;
                a9wpCYS2.rinpGNjq6(-815677894);
                SupportEzdzcv6_65f9f5.whjgU(iNz1TwXGk + "%", null, SupportAawjf6fh_53f22f.nxY6Wnl, SupportBecsufue_41d3a8.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VqSO4Lt(false);
            }
            a9wpCYS2.VqSO4Lt(true);
            dlg4i2 = dlg4i;
            wDcZsq(ecfmv, strK9OlLG, dlg4i2, a9wpCYS2, i2 & 910);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            dlg4i2 = dlg4i;
            a9wpCYS2.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS2.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new p5pMSR(ecfmv, z0ijdx5D, dlg4i2, i, 9);
        }
    }

    public static final void efpUr(Z0ijdx5D z0ijdx5D, Support_c5689e dlg4i, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        int i2;
        a9wpCYS.tGbU5au(1194299234);
        if ((i & 6) == 0) {
            i2 = i | (a9wpCYS.ADIKda(z0ijdx5D) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(dlg4i) ? 32 : 16;
        }
        int i3 = 0;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            Support_169a62 clntcv2m = (Support_169a62) a9wpCYS.QVd7WzeM(OiS52pa.f6rOkeW);
            Object obj = z0ijdx5D.f6rOkeW;
            String str = z0ijdx5D.whjgU;
            boolean zHFMOOd6dn = a9wpCYS.HFMOOd6dn(obj);
            Object objNypfFTf = a9wpCYS.NypfFTf();
            Object obj2 = Support_67dc41.f6rOkeW;
            if (zHFMOOd6dn || objNypfFTf == obj2) {
                objNypfFTf = SupportA05t2pmh_c9af92.Nz1TwXGk(str);
                a9wpCYS.IlzY9q(objNypfFTf);
            }
            Support_d4d68a bcoboemnl = (Support_d4d68a) objNypfFTf;
            boolean zHFMOOd6dn2 = a9wpCYS.HFMOOd6dn(bcoboemnl) | a9wpCYS.ADIKda(z0ijdx5D);
            Object objNypfFTf2 = a9wpCYS.NypfFTf();
            if (zHFMOOd6dn2 || objNypfFTf2 == obj2) {
                objNypfFTf2 = new Xh2PCzxk((Object) z0ijdx5D, bcoboemnl, (Support_205ba0) null, 7);
                a9wpCYS.IlzY9q(objNypfFTf2);
            }
            SupportA05t2pmh_673af7.HyZdy(a9wpCYS, (Support_340a26) objNypfFTf2, str);
            String str2 = (String) bcoboemnl.getValue();
            k9aSAXlAz k9asaxlaz = new k9aSAXlAz(SupportAawjf6fh_53f22f.IexGxNR, SupportBecsufue_41d3a8.kYyJL6z(13), null, null, null, null, 0L, 0, 0L, null, 16777212);
            SupportEquals_d69b16 t6lqm57d = new SupportEquals_d69b16(SupportAawjf6fh_53f22f.LjzdkTaiR);
            Support_1d9714 xxxbs8WZgCypW = androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.wZgCypW(SupportEzdzcv6_eee0ac.whjgU(SupportA05t2pmh_8603db.kYyJL6z(Suki_32756f.UgSSdblux(SupportF6rokew_26d7e9.f6rOkeW, 1.0f), SupportEzdzcv6_ed8c25.whjgU(8.0f)), SupportAawjf6fh_53f22f.K9OlLG, SupportA05t2pmh_a6ff8b.l844Z), 10.0f, 10.0f);
            boolean zADIKda = a9wpCYS.ADIKda(clntcv2m);
            Object objNypfFTf3 = a9wpCYS.NypfFTf();
            if (zADIKda || objNypfFTf3 == obj2) {
                objNypfFTf3 = new ROs9uS2J(10, clntcv2m);
                a9wpCYS.IlzY9q(objNypfFTf3);
            }
            Support_1d9714 xxxbs8F6rOkeW = JJERC.f6rOkeW(xxxbs8WZgCypW, false, (Support_c5689e) objNypfFTf3);
            boolean zHFMOOd6dn3 = a9wpCYS.HFMOOd6dn(bcoboemnl) | a9wpCYS.ADIKda(z0ijdx5D) | ((i2 & Token.DOT) == 32);
            Object objNypfFTf4 = a9wpCYS.NypfFTf();
            if (zHFMOOd6dn3 || objNypfFTf4 == obj2) {
                objNypfFTf4 = new u6GMxb(dlg4i, bcoboemnl, z0ijdx5D, i3);
                a9wpCYS.IlzY9q(objNypfFTf4);
            }
            ZQ9rhrD.whjgU(str2, (Support_c5689e) objNypfFTf4, xxxbs8F6rOkeW, false, k9asaxlaz, null, null, true, 0, 0, null, null, null, t6lqm57d, ViewClickListener_5f63a4.ABtCvv(-1218570299, new lAzwWBu5(clntcv2m, bcoboemnl, 2), a9wpCYS), a9wpCYS, 100859904, 221184, 16088);
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new VmFU5i(z0ijdx5D, dlg4i, i, 5);
        }
    }

    public static final void ezDzCv6(String str, String str2, Support_c5689e dlg4i, Support_1d9714 xxxbs8, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        a9wpCYS.tGbU5au(-997600637);
        int i2 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i | (a9wpCYS.HFMOOd6dn(str2) ? 32 : 16) | (a9wpCYS.ADIKda(dlg4i) ? 256 : Token.CATCH);
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 2048 : 1024;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            long j = SupportAawjf6fh_53f22f.LjzdkTaiR;
            long j2 = SupportAawjf6fh_53f22f.rGxYDgGQl;
            long j3 = SupportAawjf6fh_53f22f.nxY6Wnl;
            int i3 = i2;
            long j4 = SupportAawjf6fh_53f22f.IexGxNR;
            int i4 = i3 >> 3;
            IbZHUkiv.ETXmI(str, dlg4i, xxxbs8, false, null, ViewClickListener_5f63a4.ABtCvv(1142450845, new skLZXB(str2, 19), a9wpCYS), null, null, false, null, null, null, true, 0, 0, null, SupportA05t2pmh_dab2b6.rj2oTU(j4, j4, j, j, j2, j, j3, a9wpCYS, 2122311420), a9wpCYS, (i3 & 14) | 1572864 | (i4 & Token.DOT) | (i4 & 896), 12582912, 4063160);
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new my2ujXwbl(str, str2, dlg4i, xxxbs8, i);
        }
    }

    public static G4tDHF71Z f6rOkeW(float f, float f2, int i) {
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        return new G4tDHF71Z(SupportAawjf6fh_c3b515.HFMOOd6dn, Float.valueOf(f), new YWZ9qI(f2), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public static final WPeoRG j8bBm6Bc(vu2EyTO vu2eyto) {
        int i;
        if (vu2eyto == null || (i = vu2eyto.QVd7WzeM) == 0) {
            return null;
        }
        return (WPeoRG) vu2eyto.yzolvGg(i - 1);
    }

    public static void jFnKp(float[] fArr, int i, int i2, float f, float[] fArr2) {
        int[] iArrVlVBNV4cW;
        if (f <= 0.0f || i <= 0 || i2 <= 0) {
            return;
        }
        if (f <= 0.0f) {
            iArrVlVBNV4cW = new int[3];
            for (int i3 = 0; i3 < 3; i3++) {
                iArrVlVBNV4cW[i3] = 1;
            }
        } else {
            double d = f;
            double d2 = d * 12.0d * d;
            int iFloor = (int) Math.floor(Math.sqrt((d2 / 3.0d) + 1.0d));
            if (iFloor % 2 == 0) {
                iFloor--;
            }
            int i4 = iFloor + 2;
            double d3 = iFloor;
            int iOR3ZV9Ue = QJYaQJypl.OR3ZV9Ue((((d2 - ((double) ((3 * iFloor) * iFloor))) - (12.0d * d3)) - 9.0d) / ((d3 * (-4.0d)) - 4.0d));
            int[] iArr = new int[3];
            int i5 = 0;
            while (i5 < 3) {
                iArr[i5] = i5 < iOR3ZV9Ue ? iFloor : i4;
                i5++;
            }
            ArrayList arrayList = new ArrayList(3);
            for (int i6 = 0; i6 < 3; i6++) {
                int i7 = iArr[i6];
                if (i7 < 1) {
                    i7 = 1;
                }
                arrayList.add(Integer.valueOf(i7));
            }
            iArrVlVBNV4cW = BVWVeKmIb.VlVBNV4cW(arrayList);
        }
        for (int i8 : iArrVlVBNV4cW) {
            int i9 = (i8 - 1) / 2;
            if (i9 > 0) {
                float f2 = 1.0f / ((i9 * 2) + 1);
                int i10 = i - 1;
                for (int i11 = 0; i11 < i2; i11++) {
                    int i12 = i11 * i;
                    int i13 = -i9;
                    float f3 = 0.0f;
                    if (i13 <= i9) {
                        while (true) {
                            f3 += fArr[p54LN8d.Nz1TwXGk(i13, 0, i10) + i12];
                            if (i13 == i9) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                    }
                    for (int i14 = 0; i14 < i; i14++) {
                        fArr2[i12 + i14] = f3 * f2;
                        int i15 = i14 + i9 + 1;
                        if (i15 > i10) {
                            i15 = i10;
                        }
                        float f4 = fArr[i15 + i12];
                        int i16 = i14 - i9;
                        if (i16 < 0) {
                            i16 = 0;
                        }
                        f3 += f4 - fArr[i12 + i16];
                    }
                }
                int i17 = i2 - 1;
                for (int i18 = 0; i18 < i; i18++) {
                    int i19 = -i9;
                    float f5 = 0.0f;
                    if (i19 <= i9) {
                        while (true) {
                            f5 += fArr2[(p54LN8d.Nz1TwXGk(i19, 0, i17) * i) + i18];
                            if (i19 == i9) {
                                break;
                            } else {
                                i19++;
                            }
                        }
                    }
                    for (int i20 = 0; i20 < i2; i20++) {
                        fArr[(i20 * i) + i18] = f5 * f2;
                        int i21 = i20 + i9 + 1;
                        if (i21 > i17) {
                            i21 = i17;
                        }
                        float f6 = fArr2[(i21 * i) + i18];
                        int i22 = i20 - i9;
                        if (i22 < 0) {
                            i22 = 0;
                        }
                        f5 += f6 - fArr2[(i22 * i) + i18];
                    }
                }
            }
        }
    }

    public static final boolean kYyJL6z(Support_d4d68a bcoboemnl) {
        return ((Boolean) bcoboemnl.getValue()).booleanValue();
    }

    public static int krCyMP() {
        if (whjgU == 0 && f6rOkeW != null) {
            synchronized (SupportA05t2pmh_bd99de.class) {
                if (f6rOkeW != null && whjgU == 0) {
                    try {
                        int i = f6rOkeW.getResources().getConfiguration().uiMode & 15;
                        int i2 = 1;
                        if (i == 1) {
                            i2 = 2;
                        } else if (i != 4) {
                            i2 = 3;
                        }
                        whjgU = i2;
                    } catch (RuntimeException unused) {
                    }
                }
            }
        }
        if (whjgU == 0) {
            return 3;
        }
        return whjgU;
    }

    public static final void l844Z(String str, Support_7dc2da oeH2scV0n, String str2, SupportEtxmi_0ad8ed i5TUgJER, SupportUhkhm3qdn_117c78 a9wpCYS, int i, int i2) {
        String str3;
        int i3;
        Support_340a26 hZG6iE9;
        String str4;
        String str5;
        boolean z;
        SupportUhkhm3qdn_117c78 a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-911588951);
        int i4 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2);
        if ((i & 48) == 0) {
            i4 |= a9wpCYS2.ADIKda(oeH2scV0n) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
            str3 = str2;
        } else {
            str3 = str2;
            i3 = i4 | (a9wpCYS2.HFMOOd6dn(str3) ? 256 : Token.CATCH);
        }
        byte b = 0;
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 1171) != 1170)) {
            String str6 = i5 != 0 ? null : str3;
            SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
            Support_1d9714 xxxbs8WZgCypW = androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.wZgCypW(SupportEzdzcv6_eee0ac.whjgU(SupportA05t2pmh_8603db.kYyJL6z(Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f), SupportEzdzcv6_ed8c25.whjgU(10.0f)), SupportAawjf6fh_53f22f.yzolvGg, SupportA05t2pmh_a6ff8b.l844Z), 10.0f, 6.0f);
            uTZMx utzmxF6rOkeW = f5wae.f6rOkeW(new SupportQvd7wzem_713fd1(6.0f, true, new SupportInvoke_e5e3ca(3, b)), SupportA05t2pmh_dab2b6.LjzdkTaiR, a9wpCYS2, 6);
            int iHashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8WZgCypW);
            Support_4c702f.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = SupportF6rokew_5c7f72.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.UgSSdblux;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, utzmxF6rOkeW);
            B4nhmkOZi b4nhmkOZi2 = SupportF6rokew_5c7f72.l844Z;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, sLvc5MhYzolvGg);
            B4nhmkOZi b4nhmkOZi3 = SupportF6rokew_5c7f72.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, b4nhmkOZi3);
            }
            B4nhmkOZi b4nhmkOZi4 = SupportF6rokew_5c7f72.ul9uLJUM;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, xxxbs8HnbcH);
            Support_1d9714 xxxbs8AAWjF6fH = Suki_32756f.AAWjF6fH(Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f), 40.0f, 0.0f, 2);
            SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(NetworkCallback_011370.f6rOkeW, SupportA05t2pmh_dab2b6.O6GpiiET, a9wpCYS2, 48);
            int iHashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg2 = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH2 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8AAWjF6fH);
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, wf0ukyyF6rOkeW);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, sLvc5MhYzolvGg2);
            if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode2))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode2, a9wpCYS2, iHashCode2, b4nhmkOZi3);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, xxxbs8HnbcH2);
            String str7 = str6;
            int i6 = i3;
            SupportEzdzcv6_65f9f5.whjgU(str, new LayoutWeightElement(1.0f, true), SupportAawjf6fh_53f22f.nxY6Wnl, SupportBecsufue_41d3a8.kYyJL6z(11), null, SupportEquals_1a8804.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i6 & 14) | 1597824, 0, 262056);
            a9wpCYS2 = a9wpCYS;
            if (oeH2scV0n != null) {
                a9wpCYS2.rinpGNjq6(-482535358);
                str5 = str7;
                ADIKda(oeH2scV0n, Suki_32756f.wZgCypW(ag92vGOx1, 40.0f), false, null, null, ViewClickListener_5f63a4.ABtCvv(-948192964, new skLZXB(str5, 18), a9wpCYS2), a9wpCYS2, ((i6 >> 3) & 14) | 1572912, 60);
                z = false;
            } else {
                str5 = str7;
                z = false;
                a9wpCYS2.rinpGNjq6(-503429761);
            }
            a9wpCYS2.VqSO4Lt(z);
            a9wpCYS2.VqSO4Lt(true);
            hZG6iE9 = i5TUgJER;
            hZG6iE9.invoke(a9wpCYS2, 6);
            a9wpCYS2.VqSO4Lt(true);
            str4 = str5;
        } else {
            hZG6iE9 = i5TUgJER;
            a9wpCYS2.VIhQS3();
            str4 = str3;
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS2.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new dRC05Fb(str, oeH2scV0n, str4, hZG6iE9, i, i2, 2);
        }
    }

    public static final SupportEquals_d2032f lfEweIeJ(String str, Support_c5689e dlg4i) {
        SupportF6rokew_1548f2 d5fsfvv1s = new SupportF6rokew_1548f2(str, 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
        dlg4i.invoke(d5fsfvv1s);
        return d5fsfvv1s.whjgU();
    }

    public static void nATouEU(float[] fArr, int i, int i2, boolean z, float[] fArr2, int[] iArr) {
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < i; i7++) {
            while (i5 <= Math.min(i - 1, i7 + i2)) {
                float f = fArr[i5];
                while (i6 > i4) {
                    int i8 = i6 - 1;
                    if (!z) {
                        if (fArr[iArr[i8]] < f) {
                            break;
                        } else {
                            i6--;
                        }
                    } else if (fArr[iArr[i8]] > f) {
                        break;
                    } else {
                        i6--;
                    }
                }
                iArr[i6] = i5;
                i5++;
                i6++;
            }
            while (true) {
                i3 = iArr[i4];
                if (i3 < i7 - i2) {
                    i4++;
                }
            }
            fArr2[i7] = fArr[i3];
        }
    }

    public static final ArrayList nRQYckxJL(ArrayList arrayList) {
        Integer num;
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(((List) it.next()).size());
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((List) it.next()).size());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        int iIntValue = num != null ? num.intValue() : 0;
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            List list = (List) obj;
            ArrayList arrayList3 = new ArrayList(iIntValue);
            for (int i2 = 0; i2 < iIntValue; i2++) {
                String str = (String) BVWVeKmIb.rhcemTaC(list, i2);
                if (str == null) {
                    str = "";
                }
                arrayList3.add(str);
            }
            arrayList2.add(arrayList3);
        }
        return arrayList2;
    }

    public static final void nccOKIk2y(Support_c5689e dlg4i, Support_420b48 de0c1i, Z0ijdx5D z0ijdx5D, Support_c5689e dlg4i2) {
        Object next;
        Object qTFpCLH;
        Iterator it = ((eCfmV) de0c1i.getValue()).ul9uLJUM.nccOKIk2y.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!NetworkCallback_011370.efpUr(((Z0ijdx5D) next).f6rOkeW, z0ijdx5D.f6rOkeW));
        Z0ijdx5D z0ijdx5D2 = (Z0ijdx5D) next;
        if (z0ijdx5D2 == null) {
            return;
        }
        eCfmV ecfmvYjE2wtb2 = (eCfmV) de0c1i.getValue();
        Z0ijdx5D z0ijdx5D3 = (Z0ijdx5D) dlg4i2.invoke(z0ijdx5D2);
        ecfmvYjE2wtb2.getClass();
        z0ijdx5D3.getClass();
        float f = z0ijdx5D3.pCMOplmOO;
        Z0ijdx5D z0ijdx5DQKXwb9 = ecfmvYjE2wtb2.qKXwb9(z0ijdx5D3.f6rOkeW);
        if (z0ijdx5DQKXwb9 != null) {
            try {
                String strDVehOvVpO = SupportA05t2pmh_43dce3.DVehOvVpO(80, SupportA05t2pmh_43dce3.KGq6Kc274(z0ijdx5D3.whjgU).toString());
                if (SupportA05t2pmh_43dce3.M2b6zB(strDVehOvVpO)) {
                    strDVehOvVpO = z0ijdx5DQKXwb9.whjgU;
                }
                qTFpCLH = Z0ijdx5D.f6rOkeW(z0ijdx5DQKXwb9, strDVehOvVpO, eCfmV.ofb4fG(z0ijdx5D3.l844Z, z0ijdx5DQKXwb9.l844Z), eCfmV.ofb4fG(z0ijdx5D3.UgSSdblux, z0ijdx5DQKXwb9.UgSSdblux), eCfmV.ofb4fG(z0ijdx5D3.HFMOOd6dn, z0ijdx5DQKXwb9.HFMOOd6dn), Math.abs(f) <= Float.MAX_VALUE ? p54LN8d.j8bBm6Bc(f, 0.0f, 20000.0f) : z0ijdx5DQKXwb9.pCMOplmOO, z0ijdx5D3.ADIKda, z0ijdx5D3.AAWjF6fH, 0.0f, 1037);
            } catch (Throwable th) {
                qTFpCLH = new SupportEquals_de7c31(th);
            }
            Z0ijdx5D z0ijdx5D4 = (Z0ijdx5D) (qTFpCLH instanceof SupportEquals_de7c31 ? null : qTFpCLH);
            if (z0ijdx5D4 != null && !z0ijdx5D4.equals(z0ijdx5DQKXwb9)) {
                gUo9vfan guo9vfan = ecfmvYjE2wtb2.ul9uLJUM;
                List<Z0ijdx5D> list = guo9vfan.nccOKIk2y;
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
                for (Z0ijdx5D z0ijdx5D5 : list) {
                    if (NetworkCallback_011370.efpUr(z0ijdx5D5.f6rOkeW, z0ijdx5DQKXwb9.f6rOkeW)) {
                        z0ijdx5D5 = z0ijdx5D4;
                    }
                    arrayList.add(z0ijdx5D5);
                }
                ecfmvYjE2wtb2 = eCfmV.YjE2wtb2(ecfmvYjE2wtb2, 0L, gUo9vfan.f6rOkeW(guo9vfan, null, 0.0f, 0.0f, null, null, null, null, null, null, null, null, null, null, null, null, arrayList, null, 100663295), null, null, null, null, null, null, null, false, 131063);
            }
        }
        dlg4i.invoke(ecfmvYjE2wtb2);
    }

    public static G4tDHF71Z nxY6Wnl(G4tDHF71Z g4tDHF71Z, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = ((Number) g4tDHF71Z.AAWjF6fH.getValue()).floatValue();
        }
        if ((i & 2) != 0) {
            f2 = ((YWZ9qI) g4tDHF71Z.QVd7WzeM).f6rOkeW;
        }
        return new G4tDHF71Z(g4tDHF71Z.ADIKda, Float.valueOf(f), new YWZ9qI(f2), g4tDHF71Z.ETXmI, g4tDHF71Z.yzolvGg, g4tDHF71Z.LyrUgTu);
    }

    public static final S5IhT oi1me3gJ(sBrs9isV1 sbrs9isv1) {
        if (!((WPeoRG) sbrs9isv1).ADIKda.v1apS) {
            C7CkTP.whjgU("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
        }
        S5IhT s5IhTRinpGNjq6 = rinpGNjq6(sbrs9isv1, 2);
        if (!s5IhTRinpGNjq6.VlVBNV4cW().v1apS) {
            C7CkTP.whjgU("LayoutCoordinates is not attached.");
        }
        return s5IhTRinpGNjq6;
    }

    public static final void pCMOplmOO(int i, SupportUhkhm3qdn_117c78 a9wpCYS) {
        a9wpCYS.tGbU5au(-637415685);
        int i2 = 0;
        int i3 = 1;
        if (a9wpCYS.EdgpIq(i & 1, i != 0)) {
            Context context = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            boolean zADIKda = a9wpCYS.ADIKda(context);
            Object objNypfFTf = a9wpCYS.NypfFTf();
            Object obj = Support_67dc41.f6rOkeW;
            if (zADIKda || objNypfFTf == obj) {
                objNypfFTf = new xjVcQuiZZ(context, null, i3);
                a9wpCYS.IlzY9q(objNypfFTf);
            }
            SupportTostring_a86e5b rHta768t = SupportTostring_a86e5b.f6rOkeW;
            SupportA05t2pmh_673af7.HyZdy(a9wpCYS, (Support_340a26) objNypfFTf, rHta768t);
            boolean zADIKda2 = a9wpCYS.ADIKda(context);
            Object objNypfFTf2 = a9wpCYS.NypfFTf();
            if (zADIKda2 || objNypfFTf2 == obj) {
                objNypfFTf2 = new YE3WO(context, 3);
                a9wpCYS.IlzY9q(objNypfFTf2);
            }
            SupportA05t2pmh_673af7.pCMOplmOO(rHta768t, (Support_c5689e) objNypfFTf2, a9wpCYS);
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new kqX6QuKU(i, i2);
        }
    }

    public static final void qLct9R1Ik(String str, boolean z, Support_c5689e dlg4i, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        SupportUhkhm3qdn_117c78 a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-1673503300);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS2.pCMOplmOO(z) ? 32 : 16) | (a9wpCYS2.ADIKda(dlg4i) ? 256 : Token.CATCH);
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            Support_1d9714 xxxbs8UgSSdblux = Suki_32756f.UgSSdblux(SupportF6rokew_26d7e9.f6rOkeW, 1.0f);
            SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(NetworkCallback_011370.f6rOkeW, SupportA05t2pmh_dab2b6.O6GpiiET, a9wpCYS2, 48);
            int iHashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8UgSSdblux);
            Support_4c702f.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = SupportF6rokew_5c7f72.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.UgSSdblux, wf0ukyyF6rOkeW);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.l844Z, sLvc5MhYzolvGg);
            B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, b4nhmkOZi);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.ul9uLJUM, xxxbs8HnbcH);
            SupportEzdzcv6_65f9f5.whjgU(str, new LayoutWeightElement(1.0f, true), SupportAawjf6fh_53f22f.IexGxNR, SupportBecsufue_41d3a8.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i2 & 14) | 24960, 0, 262120);
            a9wpCYS2 = a9wpCYS;
            androidx.compose.material3.SupportEzdzcv6_eee0ac.f6rOkeW(z, dlg4i, null, false, HQZUzW.K9OlLG(SupportAawjf6fh_53f22f.LjzdkTaiR, SupportAawjf6fh_53f22f.O6GpiiET, SupportAawjf6fh_53f22f.nxY6Wnl, SupportAawjf6fh_53f22f.K9OlLG, 0L, a9wpCYS, 65484), a9wpCYS2, (i2 >> 3) & Token.VAR, 92);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS2.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new EXhmJ6I(i, 1, dlg4i, str, z);
        }
    }

    public static final void rDKpR1(SupportAawjf6fh_f68b9b ol8hshfc, float f, float f2, float f3) {
        ol8hshfc.AAWjF6fH(f - f3, f2);
        ol8hshfc.whjgU(f3, f3, true, true, f3 * 2.0f, 0.0f);
        ol8hshfc.whjgU(f3, f3, true, true, (-f3) * 2.0f, 0.0f);
        ol8hshfc.ezDzCv6();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:101:0x0302  */
    /* JADX WARN: Code duplicated, block: B:104:0x0329  */
    /* JADX WARN: Code duplicated, block: B:105:0x032b  */
    /* JADX WARN: Code duplicated, block: B:111:0x0346  */
    /* JADX WARN: Code duplicated, block: B:115:0x037a  */
    /* JADX WARN: Code duplicated, block: B:118:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:120:0x03af  */
    /* JADX WARN: Code duplicated, block: B:123:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:124:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:127:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:128:0x03de  */
    /* JADX WARN: Code duplicated, block: B:134:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:137:0x0415  */
    /* JADX WARN: Code duplicated, block: B:62:0x0100  */
    /* JADX WARN: Code duplicated, block: B:89:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:90:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:95:0x02d9  */
    public static final void rGxYDgGQl(SupportWhjgu_76cf8f hyAptSK, List list, long j, Support_c5689e dlg4i, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        int i2;
        List list2;
        Support_c5689e dlg4i2;
        Object next;
        boolean z;
        boolean z2;
        Object rFi0NoM;
        int i3;
        Context context;
        Support_169a62 clntcv2m;
        KJ6awnFR5 kJ6awnFR5;
        Support_169a62 clntcv2m2;
        Context context2;
        boolean z3;
        int i4;
        KJ6awnFR5 kJ6awnFR6;
        int iHashCode;
        Object objNypfFTf;
        Support_d4d68a bcoboemnl;
        boolean z4;
        boolean zPCMOplmOO;
        Object objNypfFTf2;
        boolean z5;
        boolean zADIKda;
        Object objNypfFTf3;
        boolean z6;
        Object objNypfFTf4;
        boolean z7;
        boolean z8;
        boolean z9;
        Object objNypfFTf5;
        String str;
        boolean z10;
        Object key;
        String str2;
        SupportUhkhm3qdn_117c78 a9wpCYS2 = a9wpCYS;
        hyAptSK.getClass();
        list.getClass();
        dlg4i.getClass();
        a9wpCYS2.tGbU5au(-125475110);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS2.ADIKda(hyAptSK) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            list2 = list;
            i2 |= a9wpCYS2.ADIKda(list2) ? 32 : 16;
        } else {
            list2 = list;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS2.UgSSdblux(j) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            dlg4i2 = dlg4i;
            i2 |= a9wpCYS2.ADIKda(dlg4i2) ? 2048 : 1024;
        } else {
            dlg4i2 = dlg4i;
        }
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            Support_169a62 clntcv2m3 = (Support_169a62) a9wpCYS2.QVd7WzeM(OiS52pa.f6rOkeW);
            Context context3 = (Context) a9wpCYS2.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            eJq77r6rn ejq77r6rn = (eJq77r6rn) a9wpCYS2.QVd7WzeM(RyRPy.l844Z);
            Object objNypfFTf6 = a9wpCYS2.NypfFTf();
            ss1 ss1Var = Support_67dc41.f6rOkeW;
            if (objNypfFTf6 == ss1Var) {
                objNypfFTf6 = SupportA05t2pmh_673af7.bZnQgG(a9wpCYS2);
                a9wpCYS2.IlzY9q(objNypfFTf6);
            }
            umLoksz umloksz = (umLoksz) objNypfFTf6;
            Iterator it = list2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                key = ((DzgBfVgY) next).getKey();
                str2 = hyAptSK.f6rOkeW;
                str2.getClass();
            } while (!NetworkCallback_011370.efpUr(key, "fx:" + str2 + ":header"));
            DzgBfVgY dzgBfVgY = (DzgBfVgY) next;
            if (dzgBfVgY == null) {
                Float f = (Float) hyAptSK.ul9uLJUM.get("header");
                if ((f != null ? f.floatValue() : 1.0f) >= 0.5f) {
                    z = true;
                } else {
                    z = false;
                }
            } else if (dzgBfVgY.ETXmI(j) >= 1) {
                z = true;
            } else {
                z = false;
            }
            C0877pv c0877pv = vjHMP.f6rOkeW;
            String strL844Z = vjHMP.l844Z(hyAptSK.l844Z);
            EuSnp euSnpUl9uLJUM = vjHMP.ul9uLJUM(strL844Z, z);
            ArrayList arrayList = euSnpUl9uLJUM.whjgU;
            Object objNypfFTf7 = a9wpCYS2.NypfFTf();
            if (objNypfFTf7 == ss1Var) {
                objNypfFTf7 = SupportA05t2pmh_c9af92.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS2.IlzY9q(objNypfFTf7);
            }
            Support_d4d68a bcoboemnl2 = (Support_d4d68a) objNypfFTf7;
            boolean zADIKda2 = a9wpCYS2.ADIKda(umloksz) | a9wpCYS2.ADIKda(context3) | a9wpCYS2.ADIKda(clntcv2m3);
            int i5 = i2 & 7168;
            boolean zPCMOplmOO2 = zADIKda2 | (i5 == 2048) | a9wpCYS2.pCMOplmOO(z);
            Object objNypfFTf8 = a9wpCYS2.NypfFTf();
            if (zPCMOplmOO2 || objNypfFTf8 == ss1Var) {
                z2 = z;
                i3 = 0;
                context = context3;
                rFi0NoM = new RFi0NoM(umloksz, clntcv2m3, context, dlg4i2, z2, 5);
                clntcv2m = clntcv2m3;
                a9wpCYS2.IlzY9q(rFi0NoM);
            } else {
                z2 = z;
                context = context3;
                clntcv2m = clntcv2m3;
                rFi0NoM = objNypfFTf8;
                i3 = 0;
            }
            puAd90CU puad90cuYjE2wtb2 = ZbzY8.YjE2wtb2((Support_c5689e) rFi0NoM, a9wpCYS2, i3);
            SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
            Support_1d9714 xxxbs8LyrUgTu = androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.LyrUgTu(SupportEzdzcv6_eee0ac.whjgU(SupportA05t2pmh_8603db.kYyJL6z(Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f), SupportEzdzcv6_ed8c25.whjgU(8.0f)), SupportAawjf6fh_53f22f.yzolvGg, SupportA05t2pmh_a6ff8b.l844Z), 10.0f);
            uTZMx utzmxF6rOkeW = f5wae.f6rOkeW(new SupportQvd7wzem_713fd1(6.0f, true, new SupportInvoke_e5e3ca(3, (byte) 0)), SupportA05t2pmh_dab2b6.LjzdkTaiR, a9wpCYS2, 6);
            int iHashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8LyrUgTu);
            Support_4c702f.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR7 = SupportF6rokew_5c7f72.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR7);
            } else {
                a9wpCYS2.tbvUv();
            }
            B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.UgSSdblux;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, utzmxF6rOkeW);
            B4nhmkOZi b4nhmkOZi2 = SupportF6rokew_5c7f72.l844Z;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, sLvc5MhYzolvGg);
            B4nhmkOZi b4nhmkOZi3 = SupportF6rokew_5c7f72.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8) {
                kJ6awnFR5 = kJ6awnFR7;
            } else {
                kJ6awnFR5 = kJ6awnFR7;
                if (!NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode2))) {
                }
                B4nhmkOZi b4nhmkOZi4 = SupportF6rokew_5c7f72.ul9uLJUM;
                SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, xxxbs8HnbcH);
                UgSSdblux(euSnpUl9uLJUM.f6rOkeW, arrayList, a9wpCYS2, 0);
                clntcv2m2 = clntcv2m;
                context2 = context;
                z3 = z2;
                i4 = i2;
                kJ6awnFR6 = kJ6awnFR5;
                SupportEzdzcv6_65f9f5.whjgU(clntcv2m.I98Im(arrayList.size()), null, SupportAawjf6fh_53f22f.udFZ2CUi, SupportBecsufue_41d3a8.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                Support_1d9714 xxxbs8VnhhF08tq = AbstractC1199yk.vnhhF08tq(Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f), SupportAawjf6fh_8b5e3d.QVd7WzeM(a9wpCYS));
                SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(new SupportQvd7wzem_713fd1(6.0f, true, new SupportInvoke_e5e3ca(3, (byte) 0)), SupportA05t2pmh_dab2b6.rGxYDgGQl, a9wpCYS, 6);
                iHashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SupportUgssdblux_0b671b sLvc5MhYzolvGg2 = a9wpCYS.yzolvGg();
                Support_1d9714 xxxbs8HnbcH2 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS, xxxbs8VnhhF08tq);
                a9wpCYS.WfEYtijf();
                if (a9wpCYS.w1oFEcp8) {
                    a9wpCYS.ETXmI(kJ6awnFR6);
                } else {
                    a9wpCYS.tbvUv();
                }
                SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi, wf0ukyyF6rOkeW);
                SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, sLvc5MhYzolvGg2);
                if (a9wpCYS.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(iHashCode))) {
                    SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS, iHashCode, b4nhmkOZi3);
                }
                SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, xxxbs8HnbcH2);
                SupportEquals_d2032f pKZt48KYyJL6z = SupportA05t2pmh_a7e81a.kYyJL6z();
                String strUdFZ2CUi = clntcv2m2.udFZ2CUi();
                objNypfFTf = a9wpCYS.NypfFTf();
                if (objNypfFTf == ss1Var) {
                    bcoboemnl = bcoboemnl2;
                    objNypfFTf = new WLwdfdEN(bcoboemnl, 2);
                    a9wpCYS.IlzY9q(objNypfFTf);
                } else {
                    bcoboemnl = bcoboemnl2;
                }
                ul9uLJUM(3456, 0, a9wpCYS, (Support_7dc2da) objNypfFTf, pKZt48KYyJL6z, strUdFZ2CUi, true);
                SupportEquals_d2032f pKZt48RDKpR1 = SupportA05t2pmh_8603db.rDKpR1();
                String strFCVyy1xiG = clntcv2m2.FCVyy1xiG();
                boolean zADIKda3 = a9wpCYS.ADIKda(context2) | a9wpCYS.ADIKda(clntcv2m2);
                if (i5 == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zPCMOplmOO = zADIKda3 | z4 | a9wpCYS.pCMOplmOO(z3) | a9wpCYS.ADIKda(ejq77r6rn);
                objNypfFTf2 = a9wpCYS.NypfFTf();
                if (!zPCMOplmOO || objNypfFTf2 == ss1Var) {
                    VXhchD0J7 vXhchD0J7 = new VXhchD0J7(ejq77r6rn, clntcv2m2, context2, dlg4i, z3);
                    z5 = z3;
                    a9wpCYS.IlzY9q(vXhchD0J7);
                    objNypfFTf2 = vXhchD0J7;
                } else {
                    z5 = z3;
                }
                ul9uLJUM(0, 4, a9wpCYS, (Support_7dc2da) objNypfFTf2, pKZt48RDKpR1, strFCVyy1xiG, false);
                a9wpCYS.rinpGNjq6(554527977);
                SupportEquals_d2032f pKZt48LfEweIeJ = SupportA05t2pmh_8603db.lfEweIeJ();
                String strCYkWFktKI = clntcv2m2.CYkWFktKI();
                zADIKda = a9wpCYS.ADIKda(puad90cuYjE2wtb2);
                objNypfFTf3 = a9wpCYS.NypfFTf();
                if (zADIKda || objNypfFTf3 == ss1Var) {
                    objNypfFTf3 = new hm9c1y2(puad90cuYjE2wtb2, 4);
                    a9wpCYS.IlzY9q(objNypfFTf3);
                }
                ul9uLJUM(0, 4, a9wpCYS, (Support_7dc2da) objNypfFTf3, pKZt48LfEweIeJ, strCYkWFktKI, false);
                z6 = false;
                a9wpCYS.VqSO4Lt(false);
                a9wpCYS.VqSO4Lt(true);
                a9wpCYS.VqSO4Lt(true);
                if (((Boolean) bcoboemnl.getValue()).booleanValue()) {
                    a9wpCYS.rinpGNjq6(-1404270416);
                    objNypfFTf4 = a9wpCYS.NypfFTf();
                    if (objNypfFTf4 == ss1Var) {
                        objNypfFTf4 = new WLwdfdEN(bcoboemnl, 3);
                        a9wpCYS.IlzY9q(objNypfFTf4);
                    }
                    Support_7dc2da oeH2scV0n = (Support_7dc2da) objNypfFTf4;
                    boolean zHFMOOd6dn = a9wpCYS.HFMOOd6dn(strL844Z) | a9wpCYS.pCMOplmOO(z5);
                    if (i5 == 2048) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean zADIKda4 = zHFMOOd6dn | z7 | a9wpCYS.ADIKda(dzgBfVgY);
                    if ((i4 & 896) == 256) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = zADIKda4 | z8;
                    objNypfFTf5 = a9wpCYS.NypfFTf();
                    if (!z9 || objNypfFTf5 == ss1Var) {
                        boolean z11 = z5;
                        ZxDFzM zxDFzM = new ZxDFzM(strL844Z, z11, dlg4i, dzgBfVgY, j, bcoboemnl);
                        str = strL844Z;
                        z10 = z11;
                        a9wpCYS.IlzY9q(zxDFzM);
                        objNypfFTf5 = zxDFzM;
                    } else {
                        z10 = z5;
                        str = strL844Z;
                    }
                    v1apS(str, z10, oeH2scV0n, (Support_340a26) objNypfFTf5, a9wpCYS, 384);
                    a9wpCYS2 = a9wpCYS;
                } else {
                    z6 = false;
                    a9wpCYS2 = a9wpCYS;
                    a9wpCYS2.rinpGNjq6(-1411398680);
                }
                a9wpCYS2.VqSO4Lt(z6);
            }
            SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode2, a9wpCYS2, iHashCode2, b4nhmkOZi3);
            B4nhmkOZi b4nhmkOZi5 = SupportF6rokew_5c7f72.ul9uLJUM;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi5, xxxbs8HnbcH);
            UgSSdblux(euSnpUl9uLJUM.f6rOkeW, arrayList, a9wpCYS2, 0);
            clntcv2m2 = clntcv2m;
            context2 = context;
            z3 = z2;
            i4 = i2;
            kJ6awnFR6 = kJ6awnFR5;
            SupportEzdzcv6_65f9f5.whjgU(clntcv2m.I98Im(arrayList.size()), null, SupportAawjf6fh_53f22f.udFZ2CUi, SupportBecsufue_41d3a8.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
            Support_1d9714 xxxbs8VnhhF08tq2 = AbstractC1199yk.vnhhF08tq(Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f), SupportAawjf6fh_8b5e3d.QVd7WzeM(a9wpCYS));
            SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW2 = SupportF6rokew_3e9484.f6rOkeW(new SupportQvd7wzem_713fd1(6.0f, true, new SupportInvoke_e5e3ca(3, (byte) 0)), SupportA05t2pmh_dab2b6.rGxYDgGQl, a9wpCYS, 6);
            iHashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg3 = a9wpCYS.yzolvGg();
            Support_1d9714 xxxbs8HnbcH3 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS, xxxbs8VnhhF08tq2);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR6);
            } else {
                a9wpCYS.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi, wf0ukyyF6rOkeW2);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, sLvc5MhYzolvGg3);
            if (a9wpCYS.w1oFEcp8) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS, iHashCode, b4nhmkOZi3);
            } else {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS, iHashCode, b4nhmkOZi3);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi5, xxxbs8HnbcH3);
            SupportEquals_d2032f pKZt48KYyJL6z2 = SupportA05t2pmh_a7e81a.kYyJL6z();
            String strUdFZ2CUi2 = clntcv2m2.udFZ2CUi();
            objNypfFTf = a9wpCYS.NypfFTf();
            if (objNypfFTf == ss1Var) {
                bcoboemnl = bcoboemnl2;
                objNypfFTf = new WLwdfdEN(bcoboemnl, 2);
                a9wpCYS.IlzY9q(objNypfFTf);
            } else {
                bcoboemnl = bcoboemnl2;
            }
            ul9uLJUM(3456, 0, a9wpCYS, (Support_7dc2da) objNypfFTf, pKZt48KYyJL6z2, strUdFZ2CUi2, true);
            SupportEquals_d2032f pKZt48RDKpR2 = SupportA05t2pmh_8603db.rDKpR1();
            String strFCVyy1xiG2 = clntcv2m2.FCVyy1xiG();
            boolean zADIKda5 = a9wpCYS.ADIKda(context2) | a9wpCYS.ADIKda(clntcv2m2);
            if (i5 == 2048) {
                z4 = true;
            } else {
                z4 = false;
            }
            zPCMOplmOO = zADIKda5 | z4 | a9wpCYS.pCMOplmOO(z3) | a9wpCYS.ADIKda(ejq77r6rn);
            objNypfFTf2 = a9wpCYS.NypfFTf();
            if (zPCMOplmOO) {
                VXhchD0J7 vXhchD0J8 = new VXhchD0J7(ejq77r6rn, clntcv2m2, context2, dlg4i, z3);
                z5 = z3;
                a9wpCYS.IlzY9q(vXhchD0J8);
                objNypfFTf2 = vXhchD0J8;
            } else {
                VXhchD0J7 vXhchD0J9 = new VXhchD0J7(ejq77r6rn, clntcv2m2, context2, dlg4i, z3);
                z5 = z3;
                a9wpCYS.IlzY9q(vXhchD0J9);
                objNypfFTf2 = vXhchD0J9;
            }
            ul9uLJUM(0, 4, a9wpCYS, (Support_7dc2da) objNypfFTf2, pKZt48RDKpR2, strFCVyy1xiG2, false);
            a9wpCYS.rinpGNjq6(554527977);
            SupportEquals_d2032f pKZt48LfEweIeJ2 = SupportA05t2pmh_8603db.lfEweIeJ();
            String strCYkWFktKI2 = clntcv2m2.CYkWFktKI();
            zADIKda = a9wpCYS.ADIKda(puad90cuYjE2wtb2);
            objNypfFTf3 = a9wpCYS.NypfFTf();
            if (zADIKda) {
                objNypfFTf3 = new hm9c1y2(puad90cuYjE2wtb2, 4);
                a9wpCYS.IlzY9q(objNypfFTf3);
            } else {
                objNypfFTf3 = new hm9c1y2(puad90cuYjE2wtb2, 4);
                a9wpCYS.IlzY9q(objNypfFTf3);
            }
            ul9uLJUM(0, 4, a9wpCYS, (Support_7dc2da) objNypfFTf3, pKZt48LfEweIeJ2, strCYkWFktKI2, false);
            z6 = false;
            a9wpCYS.VqSO4Lt(false);
            a9wpCYS.VqSO4Lt(true);
            a9wpCYS.VqSO4Lt(true);
            if (((Boolean) bcoboemnl.getValue()).booleanValue()) {
                a9wpCYS.rinpGNjq6(-1404270416);
                objNypfFTf4 = a9wpCYS.NypfFTf();
                if (objNypfFTf4 == ss1Var) {
                    objNypfFTf4 = new WLwdfdEN(bcoboemnl, 3);
                    a9wpCYS.IlzY9q(objNypfFTf4);
                }
                Support_7dc2da oeH2scV0n2 = (Support_7dc2da) objNypfFTf4;
                boolean zHFMOOd6dn2 = a9wpCYS.HFMOOd6dn(strL844Z) | a9wpCYS.pCMOplmOO(z5);
                if (i5 == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean zADIKda6 = zHFMOOd6dn2 | z7 | a9wpCYS.ADIKda(dzgBfVgY);
                if ((i4 & 896) == 256) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = zADIKda6 | z8;
                objNypfFTf5 = a9wpCYS.NypfFTf();
                if (z9) {
                    boolean z12 = z5;
                    ZxDFzM zxDFzM2 = new ZxDFzM(strL844Z, z12, dlg4i, dzgBfVgY, j, bcoboemnl);
                    str = strL844Z;
                    z10 = z12;
                    a9wpCYS.IlzY9q(zxDFzM2);
                    objNypfFTf5 = zxDFzM2;
                } else {
                    boolean z13 = z5;
                    ZxDFzM zxDFzM3 = new ZxDFzM(strL844Z, z13, dlg4i, dzgBfVgY, j, bcoboemnl);
                    str = strL844Z;
                    z10 = z13;
                    a9wpCYS.IlzY9q(zxDFzM3);
                    objNypfFTf5 = zxDFzM3;
                }
                v1apS(str, z10, oeH2scV0n2, (Support_340a26) objNypfFTf5, a9wpCYS, 384);
                a9wpCYS2 = a9wpCYS;
            } else {
                z6 = false;
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.rinpGNjq6(-1411398680);
            }
            a9wpCYS2.VqSO4Lt(z6);
        } else {
            a9wpCYS2.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS2.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new UdtMNj(hyAptSK, list, j, dlg4i, i, 3);
        }
    }

    public static final S5IhT rinpGNjq6(sBrs9isV1 sbrs9isv1, int i) {
        S5IhT s5IhT = ((WPeoRG) sbrs9isv1).ADIKda.K9OlLG;
        s5IhT.getClass();
        if (s5IhT.VlVBNV4cW() != sbrs9isv1 || !t4i8nQeR.HFMOOd6dn(i)) {
            return s5IhT;
        }
        S5IhT s5IhT2 = s5IhT.kYyJL6z;
        s5IhT2.getClass();
        return s5IhT2;
    }

    /* JADX WARN: Unreachable blocks removed: 4, instructions: 42 */
    public static final void rj2oTU(int i, SupportUhkhm3qdn_117c78 a9wpCYS) {
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS;
        kqX6QuKU kqx6quku;
        a9wpCYS.tGbU5au(-495362056);
        if (a9wpCYS.EdgpIq(i & 1, i != 0)) {
            Context context = (Context) a9wpCYS.QVd7WzeM(AndroidCompositionLocals_androidKt.whjgU);
            Support_d4d68a bcoboemnlWZgCypW = SupportA05t2pmh_c9af92.wZgCypW(eg98Qv.whjgU, a9wpCYS);
            Object objNypfFTf = a9wpCYS.NypfFTf();
            Object obj = Support_67dc41.f6rOkeW;
            if (objNypfFTf == obj) {
                objNypfFTf = SupportA05t2pmh_c9af92.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS.IlzY9q(objNypfFTf);
            }
            Support_d4d68a bcoboemnl = (Support_d4d68a) objNypfFTf;
            String str = (String) bcoboemnlWZgCypW.getValue();
            boolean zHFMOOd6dn = a9wpCYS.HFMOOd6dn(bcoboemnlWZgCypW) | a9wpCYS.ADIKda(context);
            Object objNypfFTf2 = a9wpCYS.NypfFTf();
            if (zHFMOOd6dn || objNypfFTf2 == obj) {
                objNypfFTf2 = new o1cGhLgA(bcoboemnlWZgCypW, context, bcoboemnl, (Support_205ba0) null);
                a9wpCYS.IlzY9q(objNypfFTf2);
            }
            SupportA05t2pmh_673af7.HyZdy(a9wpCYS, (Support_340a26) objNypfFTf2, str);
            ((Boolean) bcoboemnl.getValue()).booleanValue();
            d1j8kzvblVarV1apS = a9wpCYS.v1apS();
            if (d1j8kzvblVarV1apS == null) {
                return;
            } else {
                kqx6quku = new kqX6QuKU(i, 27);
            }
        } else {
            a9wpCYS.VIhQS3();
            d1j8kzvblVarV1apS = a9wpCYS.v1apS();
            if (d1j8kzvblVarV1apS == null) {
                return;
            } else {
                kqx6quku = new kqX6QuKU(i, 26);
            }
        }
        d1j8kzvblVarV1apS.ul9uLJUM = kqx6quku;
    }

    public static final MKA2OqNGg tGbU5au(sBrs9isV1 sbrs9isv1) {
        S5IhT s5IhT = ((WPeoRG) sbrs9isv1).ADIKda.K9OlLG;
        if (s5IhT != null) {
            return s5IhT.LjzdkTaiR;
        }
        throw SupportAawjf6fh_94613f.l844Z("Cannot obtain node coordinator. Is the Modifier.Node attached?");
    }

    public static final void u7AVZt5(eCfmV ecfmv, Z0ijdx5D z0ijdx5D, boolean z, Support_c5689e dlg4i, Support_7dc2da oeH2scV0n, Support_7dc2da oeH2scV0n2, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        Object obj;
        boolean z2;
        SupportUhkhm3qdn_117c78 a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-23759924);
        int i2 = i | (a9wpCYS2.ADIKda(ecfmv) ? 4 : 2) | (a9wpCYS2.ADIKda(z0ijdx5D) ? 32 : 16) | (a9wpCYS2.pCMOplmOO(z) ? 256 : Token.CATCH) | (a9wpCYS2.ADIKda(dlg4i) ? 2048 : 1024) | (a9wpCYS2.ADIKda(oeH2scV0n) ? 16384 : 8192) | (a9wpCYS2.ADIKda(oeH2scV0n2) ? 131072 : Parser.ARGC_LIMIT);
        if (a9wpCYS2.EdgpIq(i2 & 1, (74899 & i2) != 74898)) {
            Support_169a62 clntcv2m = (Support_169a62) a9wpCYS2.QVd7WzeM(OiS52pa.f6rOkeW);
            Support_d4d68a bcoboemnlNxY6Wnl = SupportA05t2pmh_c9af92.nxY6Wnl(ecfmv, a9wpCYS2);
            String str = z0ijdx5D.whjgU;
            boolean z3 = z0ijdx5D.ADIKda;
            float f = z0ijdx5D.HFMOOd6dn;
            float f2 = z0ijdx5D.UgSSdblux;
            float f3 = z0ijdx5D.l844Z;
            boolean z4 = z0ijdx5D.AAWjF6fH;
            L4D3H2.lfEweIeJ(str, null, a9wpCYS2, 0, 2);
            int i3 = i2 & 7168;
            boolean zHFMOOd6dn = a9wpCYS2.HFMOOd6dn(bcoboemnlNxY6Wnl) | a9wpCYS2.ADIKda(z0ijdx5D) | (i3 == 2048);
            Object objNypfFTf = a9wpCYS2.NypfFTf();
            ss1 ss1Var = Support_67dc41.f6rOkeW;
            if (zHFMOOd6dn || objNypfFTf == ss1Var) {
                objNypfFTf = new u6GMxb(dlg4i, bcoboemnlNxY6Wnl, z0ijdx5D, 1);
                a9wpCYS2.IlzY9q(objNypfFTf);
            }
            int i4 = i2 >> 3;
            efpUr(z0ijdx5D, (Support_c5689e) objNypfFTf, a9wpCYS2, i4 & 14);
            String strOfBXz = clntcv2m.ofBXz();
            boolean zHFMOOd6dn2 = (i3 == 2048) | a9wpCYS2.HFMOOd6dn(bcoboemnlNxY6Wnl) | a9wpCYS2.ADIKda(z0ijdx5D);
            Object objNypfFTf2 = a9wpCYS2.NypfFTf();
            if (zHFMOOd6dn2 || objNypfFTf2 == ss1Var) {
                objNypfFTf2 = new u6GMxb(dlg4i, bcoboemnlNxY6Wnl, z0ijdx5D, 2);
                a9wpCYS2.IlzY9q(objNypfFTf2);
            }
            qLct9R1Ik(strOfBXz, z4, (Support_c5689e) objNypfFTf2, a9wpCYS2, 0);
            List listJZEutWJ5 = clntcv2m.JZEutWJ5();
            St4UAfYYV.ETXmI.getClass();
            OymPr oymPr = St4UAfYYV.LyrUgTu;
            Iterator it = oymPr.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                Object next = it.next();
                St4UAfYYV st4UAfYYV = (St4UAfYYV) next;
                if (st4UAfYYV.ADIKda == f3 && st4UAfYYV.AAWjF6fH == f2 && st4UAfYYV.QVd7WzeM == f) {
                    obj = next;
                    break;
                }
            }
            oymPr.getClass();
            int iIndexOf = oymPr.indexOf((St4UAfYYV) obj);
            boolean zHFMOOd6dn3 = a9wpCYS2.HFMOOd6dn(bcoboemnlNxY6Wnl) | a9wpCYS2.ADIKda(z0ijdx5D) | (i3 == 2048) | a9wpCYS2.ADIKda(oymPr);
            Object objNypfFTf3 = a9wpCYS2.NypfFTf();
            if (zHFMOOd6dn3 || objNypfFTf3 == ss1Var) {
                objNypfFTf3 = new vCrHxP(oymPr, dlg4i, bcoboemnlNxY6Wnl, z0ijdx5D);
                a9wpCYS2.IlzY9q(objNypfFTf3);
            }
            L4D3H2.ul9uLJUM(listJZEutWJ5, iIndexOf, (Support_c5689e) objNypfFTf3, false, a9wpCYS2, 0, 8);
            SupportUhkhm3qdn_117c78 a9wpCYS3 = a9wpCYS2;
            String strYkdJZaf9L = clntcv2m.ykdJZaf9L();
            boolean zHFMOOd6dn4 = a9wpCYS3.HFMOOd6dn(bcoboemnlNxY6Wnl) | a9wpCYS3.ADIKda(z0ijdx5D) | (i3 == 2048);
            Object objNypfFTf4 = a9wpCYS3.NypfFTf();
            int i5 = 3;
            if (zHFMOOd6dn4 || objNypfFTf4 == ss1Var) {
                objNypfFTf4 = new u6GMxb(dlg4i, bcoboemnlNxY6Wnl, z0ijdx5D, i5);
                a9wpCYS3.IlzY9q(objNypfFTf4);
            }
            wZgCypW(f3, 0, a9wpCYS3, (Support_c5689e) objNypfFTf4, strYkdJZaf9L);
            String strFig1wpg = clntcv2m.Fig1wpg();
            boolean zHFMOOd6dn5 = a9wpCYS3.HFMOOd6dn(bcoboemnlNxY6Wnl) | a9wpCYS3.ADIKda(z0ijdx5D) | (i3 == 2048);
            Object objNypfFTf5 = a9wpCYS3.NypfFTf();
            if (zHFMOOd6dn5 || objNypfFTf5 == ss1Var) {
                objNypfFTf5 = new u6GMxb(dlg4i, bcoboemnlNxY6Wnl, z0ijdx5D, 4);
                a9wpCYS3.IlzY9q(objNypfFTf5);
            }
            wZgCypW(f2, 0, a9wpCYS3, (Support_c5689e) objNypfFTf5, strFig1wpg);
            String strCg5pP93o = clntcv2m.Cg5pP93o();
            boolean zHFMOOd6dn6 = a9wpCYS3.HFMOOd6dn(bcoboemnlNxY6Wnl) | a9wpCYS3.ADIKda(z0ijdx5D) | (i3 == 2048);
            Object objNypfFTf6 = a9wpCYS3.NypfFTf();
            if (zHFMOOd6dn6 || objNypfFTf6 == ss1Var) {
                objNypfFTf6 = new u6GMxb(dlg4i, bcoboemnlNxY6Wnl, z0ijdx5D, 5);
                a9wpCYS3.IlzY9q(objNypfFTf6);
            }
            wZgCypW(f, 0, a9wpCYS3, (Support_c5689e) objNypfFTf6, strCg5pP93o);
            String strRoKxPZAdt = clntcv2m.roKxPZAdt();
            boolean zHFMOOd6dn7 = a9wpCYS3.HFMOOd6dn(bcoboemnlNxY6Wnl) | a9wpCYS3.ADIKda(z0ijdx5D) | (i3 == 2048);
            Object objNypfFTf7 = a9wpCYS3.NypfFTf();
            int i6 = 6;
            if (zHFMOOd6dn7 || objNypfFTf7 == ss1Var) {
                objNypfFTf7 = new u6GMxb(dlg4i, bcoboemnlNxY6Wnl, z0ijdx5D, i6);
                a9wpCYS3.IlzY9q(objNypfFTf7);
            }
            qLct9R1Ik(strRoKxPZAdt, z3, (Support_c5689e) objNypfFTf7, a9wpCYS3, 0);
            if (z3) {
                a9wpCYS3.rinpGNjq6(839196237);
                int iJYycKj = QJYaQJypl.JYycKj(z0ijdx5D.pCMOplmOO);
                if (iJYycKj < 0) {
                    iJYycKj = 0;
                }
                String strE4BUi9G = clntcv2m.e4BUi9G();
                yLL1s yll1s = new yLL1s(0, Math.max(org.mozilla.javascript.Context.VERSION_ES6, iJYycKj), 1);
                Object objNypfFTf8 = a9wpCYS3.NypfFTf();
                if (objNypfFTf8 == ss1Var) {
                    objNypfFTf8 = new tSurZN(9);
                    a9wpCYS3.IlzY9q(objNypfFTf8);
                }
                Support_c5689e dlg4i2 = (Support_c5689e) objNypfFTf8;
                boolean zHFMOOd6dn8 = a9wpCYS3.HFMOOd6dn(bcoboemnlNxY6Wnl) | a9wpCYS3.ADIKda(z0ijdx5D) | (i3 == 2048);
                Object objNypfFTf9 = a9wpCYS3.NypfFTf();
                if (zHFMOOd6dn8 || objNypfFTf9 == ss1Var) {
                    objNypfFTf9 = new u6GMxb(dlg4i, bcoboemnlNxY6Wnl, z0ijdx5D, 7);
                    a9wpCYS3.IlzY9q(objNypfFTf9);
                }
                VqSO4Lt(strE4BUi9G, iJYycKj, yll1s, dlg4i2, (Support_c5689e) objNypfFTf9, a9wpCYS3, 3072);
                a9wpCYS3 = a9wpCYS3;
                z2 = false;
            } else {
                z2 = false;
                a9wpCYS3.rinpGNjq6(820336054);
            }
            a9wpCYS3.VqSO4Lt(z2);
            YjE2wtb2(ecfmv, z0ijdx5D, dlg4i, a9wpCYS3, (i2 & Token.VAR) | (i4 & 896));
            Support_1d9714 xxxbs8VnhhF08tq = AbstractC1199yk.vnhhF08tq(Suki_32756f.UgSSdblux(SupportF6rokew_26d7e9.f6rOkeW, 1.0f), SupportAawjf6fh_8b5e3d.QVd7WzeM(a9wpCYS3));
            SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(new SupportQvd7wzem_713fd1(6.0f, true, new SupportInvoke_e5e3ca(i5, (byte) 0)), SupportA05t2pmh_dab2b6.rGxYDgGQl, a9wpCYS3, i6);
            int iHashCode = Long.hashCode(a9wpCYS3.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS3.yzolvGg();
            Support_1d9714 xxxbs8HnbcH = SupportA05t2pmh_673af7.hnbcH(a9wpCYS3, xxxbs8VnhhF08tq);
            Support_4c702f.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = SupportF6rokew_5c7f72.whjgU;
            a9wpCYS3.WfEYtijf();
            if (a9wpCYS3.w1oFEcp8) {
                a9wpCYS3.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS3.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS3, SupportF6rokew_5c7f72.UgSSdblux, wf0ukyyF6rOkeW);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS3, SupportF6rokew_5c7f72.l844Z, sLvc5MhYzolvGg);
            B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.HFMOOd6dn;
            if (a9wpCYS3.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS3.NypfFTf(), Integer.valueOf(iHashCode))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS3, iHashCode, b4nhmkOZi);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS3, SupportF6rokew_5c7f72.ul9uLJUM, xxxbs8HnbcH);
            K9OlLG(i4 & 7168, a9wpCYS3, oeH2scV0n, SupportA05t2pmh_673af7.tbvUv(), clntcv2m.NwevhMXu(), z && z4);
            K9OlLG(((i2 >> 6) & 7168) | (i2 & 896), a9wpCYS, oeH2scV0n2, a21.w1oFEcp8(), clntcv2m.HlWaGV(), z);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
            if (ecfmv.DeqBrqJkz(AzTh91e.K9OlLG(z0ijdx5D.f6rOkeW))) {
                a9wpCYS2.rinpGNjq6(820336054);
                a9wpCYS2.VqSO4Lt(false);
            } else {
                a9wpCYS2.rinpGNjq6(-1358379168);
                SupportEzdzcv6_65f9f5.whjgU(clntcv2m.wcOHhm(), null, SupportAawjf6fh_53f22f.LjzdkTaiR, SupportBecsufue_41d3a8.kYyJL6z(10), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VqSO4Lt(false);
            }
        } else {
            a9wpCYS2.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS2.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new rKEKClb(ecfmv, z0ijdx5D, z, dlg4i, oeH2scV0n, oeH2scV0n2, i);
        }
    }

    public static void udFZ2CUi(float[] fArr, float[] fArr2) {
        NetworkCallback_2ac33d gugbw1my = HnToppe.f6rOkeW;
        int length = fArr.length / 2;
        float f = -3.4028235E38f;
        float f2 = Float.MAX_VALUE;
        float f3 = Float.MAX_VALUE;
        float f4 = -3.4028235E38f;
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            float f5 = fArr[i2];
            float f6 = fArr[i2 + 1];
            if (Math.abs(f5) <= Float.MAX_VALUE && Math.abs(f6) <= Float.MAX_VALUE) {
                if (f5 < f2) {
                    f2 = f5;
                }
                if (f5 > f) {
                    f = f5;
                }
                if (f6 < f3) {
                    f3 = f6;
                }
                if (f6 > f4) {
                    f4 = f6;
                }
            }
        }
        if (f2 > f) {
            fArr2[0] = 0.0f;
            fArr2[1] = 0.0f;
            fArr2[2] = 0.0f;
            fArr2[3] = 0.0f;
            return;
        }
        fArr2[0] = f2 - 1.0f;
        fArr2[1] = f3 - 1.0f;
        fArr2[2] = f + 1.0f;
        fArr2[3] = f4 + 1.0f;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    /* JADX WARN: Code duplicated, block: B:25:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x007d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0080  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:54:0x0102  */
    /* JADX WARN: Code duplicated, block: B:57:0x0117  */
    /* JADX WARN: Code duplicated, block: B:59:0x011b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0156  */
    /* JADX WARN: Code duplicated, block: B:64:0x0160  */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    public static final void ul9uLJUM(int i, int i2, SupportUhkhm3qdn_117c78 a9wpCYS, Support_7dc2da oeH2scV0n, SupportEquals_d2032f pKZt48, String str, boolean z) {
        boolean z2;
        byte b;
        boolean z3;
        boolean z4;
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS;
        boolean z5;
        long j;
        int iHashCode;
        KJ6awnFR5 kJ6awnFR5;
        B4nhmkOZi b4nhmkOZi;
        long j2;
        long j3;
        int i3;
        SupportUhkhm3qdn_117c78 a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-459523926);
        int i4 = (a9wpCYS2.HFMOOd6dn(pKZt48) ? 4 : 2) | i | (a9wpCYS2.HFMOOd6dn(str) ? 32 : 16);
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                z2 = z;
                i4 |= a9wpCYS2.pCMOplmOO(z2) ? 256 : Token.CATCH;
            }
            if ((i & 3072) == 0) {
                if (a9wpCYS.ADIKda(oeH2scV0n)) {
                    i3 = 2048;
                } else {
                    i3 = 1024;
                }
                i4 |= i3;
            }
            b = 0;
            if ((i4 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (a9wpCYS2.EdgpIq(i4 & 1, z3)) {
                if (i5 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
                Support_1d9714 xxxbs8KYyJL6z = SupportA05t2pmh_8603db.kYyJL6z(Suki_32756f.AAWjF6fH(ag92vGOx1, 40.0f, 0.0f, 2), SupportEzdzcv6_ed8c25.whjgU(7.0f));
                if (z5) {
                    j = SupportAawjf6fh_53f22f.LjzdkTaiR;
                } else {
                    j = SupportAawjf6fh_53f22f.K9OlLG;
                }
                Support_1d9714 xxxbs8VqSO4Lt = androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.VqSO4Lt(SupportEzdzcv6_eee0ac.HFMOOd6dn(SupportEzdzcv6_eee0ac.whjgU(xxxbs8KYyJL6z, j, SupportA05t2pmh_a6ff8b.l844Z), false, null, null, oeH2scV0n, 15), 8.0f, 7.0f, 12.0f, 7.0f);
                SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(new SupportQvd7wzem_713fd1(4.0f, true, new SupportInvoke_e5e3ca(3, b)), SupportA05t2pmh_dab2b6.O6GpiiET, a9wpCYS2, 54);
                iHashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS2.yzolvGg();
                Support_1d9714 xxxbs8HnbcH = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8VqSO4Lt);
                Support_4c702f.whjgU.getClass();
                kJ6awnFR5 = SupportF6rokew_5c7f72.whjgU;
                a9wpCYS2.WfEYtijf();
                if (a9wpCYS2.w1oFEcp8) {
                    a9wpCYS2.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS2.tbvUv();
                }
                SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.UgSSdblux, wf0ukyyF6rOkeW);
                SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.l844Z, sLvc5MhYzolvGg);
                b4nhmkOZi = SupportF6rokew_5c7f72.HFMOOd6dn;
                if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode))) {
                    SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, b4nhmkOZi);
                }
                SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.ul9uLJUM, xxxbs8HnbcH);
                if (z5) {
                    j2 = SupportAawjf6fh_53f22f.nccOKIk2y;
                } else {
                    j2 = SupportAawjf6fh_53f22f.LjzdkTaiR;
                }
                SupportF6rokew_d4c550.f6rOkeW(pKZt48, null, Suki_32756f.wZgCypW(ag92vGOx1, 14.0f), j2, a9wpCYS2, (i4 & 14) | 432, 0);
                if (z5) {
                    j3 = SupportAawjf6fh_53f22f.nccOKIk2y;
                } else {
                    j3 = SupportAawjf6fh_53f22f.IexGxNR;
                }
                SupportEzdzcv6_65f9f5.whjgU(str, null, j3, SupportBecsufue_41d3a8.kYyJL6z(11), null, SupportEquals_1a8804.wZgCypW, null, 0L, null, 0L, 0, false, 1, 0, null, null, a9wpCYS, ((i4 >> 3) & 14) | 1597440, 24576, 245674);
                a9wpCYS2 = a9wpCYS;
                a9wpCYS2.VqSO4Lt(true);
                z4 = z5;
            } else {
                a9wpCYS2.VIhQS3();
                z4 = z2;
            }
            d1j8kzvblVarV1apS = a9wpCYS2.v1apS();
            if (d1j8kzvblVarV1apS != null) {
                d1j8kzvblVarV1apS.ul9uLJUM = new IXpCXPDXa(pKZt48, str, z4, oeH2scV0n, i, i2, 2);
            }
        }
        i4 |= 384;
        z2 = z;
        if ((i & 3072) == 0) {
            if (a9wpCYS.ADIKda(oeH2scV0n)) {
                i3 = 2048;
            } else {
                i3 = 1024;
            }
            i4 |= i3;
        }
        b = 0;
        if ((i4 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (a9wpCYS2.EdgpIq(i4 & 1, z3)) {
            if (i5 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            SupportF6rokew_26d7e9 ag92vGOx2 = SupportF6rokew_26d7e9.f6rOkeW;
            Support_1d9714 xxxbs8KYyJL6z2 = SupportA05t2pmh_8603db.kYyJL6z(Suki_32756f.AAWjF6fH(ag92vGOx2, 40.0f, 0.0f, 2), SupportEzdzcv6_ed8c25.whjgU(7.0f));
            if (z5) {
                j = SupportAawjf6fh_53f22f.LjzdkTaiR;
            } else {
                j = SupportAawjf6fh_53f22f.K9OlLG;
            }
            Support_1d9714 xxxbs8VqSO4Lt2 = androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.VqSO4Lt(SupportEzdzcv6_eee0ac.HFMOOd6dn(SupportEzdzcv6_eee0ac.whjgU(xxxbs8KYyJL6z2, j, SupportA05t2pmh_a6ff8b.l844Z), false, null, null, oeH2scV0n, 15), 8.0f, 7.0f, 12.0f, 7.0f);
            SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW2 = SupportF6rokew_3e9484.f6rOkeW(new SupportQvd7wzem_713fd1(4.0f, true, new SupportInvoke_e5e3ca(3, b)), SupportA05t2pmh_dab2b6.O6GpiiET, a9wpCYS2, 54);
            iHashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg2 = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH2 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8VqSO4Lt2);
            Support_4c702f.whjgU.getClass();
            kJ6awnFR5 = SupportF6rokew_5c7f72.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.UgSSdblux, wf0ukyyF6rOkeW2);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.l844Z, sLvc5MhYzolvGg2);
            b4nhmkOZi = SupportF6rokew_5c7f72.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, b4nhmkOZi);
            } else {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, b4nhmkOZi);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.ul9uLJUM, xxxbs8HnbcH2);
            if (z5) {
                j2 = SupportAawjf6fh_53f22f.nccOKIk2y;
            } else {
                j2 = SupportAawjf6fh_53f22f.LjzdkTaiR;
            }
            SupportF6rokew_d4c550.f6rOkeW(pKZt48, null, Suki_32756f.wZgCypW(ag92vGOx2, 14.0f), j2, a9wpCYS2, (i4 & 14) | 432, 0);
            if (z5) {
                j3 = SupportAawjf6fh_53f22f.nccOKIk2y;
            } else {
                j3 = SupportAawjf6fh_53f22f.IexGxNR;
            }
            SupportEzdzcv6_65f9f5.whjgU(str, null, j3, SupportBecsufue_41d3a8.kYyJL6z(11), null, SupportEquals_1a8804.wZgCypW, null, 0L, null, 0L, 0, false, 1, 0, null, null, a9wpCYS, ((i4 >> 3) & 14) | 1597440, 24576, 245674);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
            z4 = z5;
        } else {
            a9wpCYS2.VIhQS3();
            z4 = z2;
        }
        d1j8kzvblVarV1apS = a9wpCYS2.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new IXpCXPDXa(pKZt48, str, z4, oeH2scV0n, i, i2, 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    public static final void v1apS(String str, boolean z, Support_7dc2da oeH2scV0n, Support_340a26 hZG6iE9, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        Integer num;
        boolean z2;
        a9wpCYS.tGbU5au(-1681109983);
        int i2 = i | (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS.pCMOplmOO(z) ? 32 : 16) | (a9wpCYS.ADIKda(hZG6iE9) ? 2048 : 1024);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            Support_169a62 clntcv2m = (Support_169a62) a9wpCYS.QVd7WzeM(OiS52pa.f6rOkeW);
            int i3 = i2 & 14;
            boolean z3 = i3 == 4;
            int i4 = i2 & Token.DOT;
            boolean z4 = z3 | (i4 == 32);
            Object objNypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = Support_67dc41.f6rOkeW;
            if (z4 || objNypfFTf == ss1Var) {
                ArrayList arrayListNRQYckxJL = nRQYckxJL(vjHMP.whjgU(str));
                Iterator it = arrayListNRQYckxJL.iterator();
                if (it.hasNext()) {
                    Integer numValueOf = Integer.valueOf(((List) it.next()).size());
                    while (it.hasNext()) {
                        Integer numValueOf2 = Integer.valueOf(((List) it.next()).size());
                        if (numValueOf.compareTo(numValueOf2) < 0) {
                            numValueOf = numValueOf2;
                        }
                    }
                    num = numValueOf;
                } else {
                    num = null;
                }
                int iIntValue = num != null ? num.intValue() : 0;
                if (iIntValue < 1) {
                    iIntValue = 1;
                }
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(arrayListNRQYckxJL, 10));
                int size = arrayListNRQYckxJL.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayListNRQYckxJL.get(i5);
                    i5++;
                    List list = (List) obj;
                    ArrayList arrayList2 = new ArrayList(iIntValue);
                    int i6 = 0;
                    while (i6 < iIntValue) {
                        String str2 = (String) BVWVeKmIb.rhcemTaC(list, i6);
                        int i7 = i6;
                        arrayList2.add(str2 == null ? "" : str2);
                        i6 = i7 + 1;
                    }
                    arrayList.add(arrayList2);
                }
                if (z) {
                    Object arrayList3 = (List) BVWVeKmIb.Jtx7w0m(arrayList);
                    if (arrayList3 == 0) {
                        arrayList3 = new ArrayList(iIntValue);
                        for (int i8 = 0; i8 < iIntValue; i8++) {
                            arrayList3.add("");
                        }
                    }
                    z2 = true;
                    objNypfFTf = new SupportEquals_80e020(arrayList3, BVWVeKmIb.ICM9sxe(arrayList, 1));
                } else {
                    z2 = true;
                    ArrayList arrayList4 = new ArrayList(iIntValue);
                    for (int i9 = 0; i9 < iIntValue; i9++) {
                        arrayList4.add("");
                    }
                    objNypfFTf = new SupportEquals_80e020(arrayList4, arrayList);
                }
                a9wpCYS.IlzY9q(objNypfFTf);
            } else {
                z2 = true;
            }
            SupportEquals_80e020 yluyeVar = (SupportEquals_80e020) objNypfFTf;
            boolean z5 = (i3 == 4 ? z2 : false) | (i4 == 32 ? z2 : false);
            Object objNypfFTf2 = a9wpCYS.NypfFTf();
            if (z5 || objNypfFTf2 == ss1Var) {
                objNypfFTf2 = SupportA05t2pmh_c9af92.Nz1TwXGk(yluyeVar.ADIKda);
                a9wpCYS.IlzY9q(objNypfFTf2);
            }
            Support_d4d68a bcoboemnl = (Support_d4d68a) objNypfFTf2;
            boolean z6 = (i3 == 4 ? z2 : false) | (i4 == 32 ? z2 : false);
            Object objNypfFTf3 = a9wpCYS.NypfFTf();
            if (z6 || objNypfFTf3 == ss1Var) {
                objNypfFTf3 = SupportA05t2pmh_c9af92.Nz1TwXGk(yluyeVar.AAWjF6fH);
                a9wpCYS.IlzY9q(objNypfFTf3);
            }
            Support_d4d68a bcoboemnl2 = (Support_d4d68a) objNypfFTf3;
            boolean z7 = (i3 == 4 ? z2 : false) | (i4 == 32 ? z2 : false);
            Object objNypfFTf4 = a9wpCYS.NypfFTf();
            if (z7 || objNypfFTf4 == ss1Var) {
                objNypfFTf4 = SupportA05t2pmh_c9af92.Nz1TwXGk(Boolean.valueOf(z));
                a9wpCYS.IlzY9q(objNypfFTf4);
            }
            lEaEuxc.HFMOOd6dn(oeH2scV0n, new eoLs3DHP(3), ViewClickListener_5f63a4.ABtCvv(-2088381256, new hAAUys(clntcv2m, (Support_d4d68a) objNypfFTf4, bcoboemnl, bcoboemnl2, oeH2scV0n, hZG6iE9, 0), a9wpCYS), a9wpCYS, 438, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new vLDbb7rza(str, z, oeH2scV0n, hZG6iE9, i, 6);
        }
    }

    public static SupportEquals_80e020 vm8bbaTX(String str) {
        str.getClass();
        if (!str.startsWith("bone:")) {
            return null;
        }
        String strIlzY9q = SupportA05t2pmh_43dce3.IlzY9q(str, "bone:");
        String strRB9Whqf = SupportA05t2pmh_43dce3.RB9Whqf(strIlzY9q, ':', "");
        String strJtx7w0m = SupportA05t2pmh_43dce3.Jtx7w0m(strIlzY9q, ':', "");
        if (!RJNeFuOXC(strRB9Whqf) || strJtx7w0m.length() != 10 || !strJtx7w0m.startsWith("rotation.")) {
            return null;
        }
        char cWfEYtijf = SupportA05t2pmh_43dce3.WfEYtijf(strJtx7w0m);
        if (SupportA05t2pmh_43dce3.EdgpIq("xyz", cWfEYtijf)) {
            return new SupportEquals_80e020(strRB9Whqf, Character.valueOf(cWfEYtijf));
        }
        return null;
    }

    public static final String vnhhF08tq(List list, boolean z) {
        if (!z || list.isEmpty()) {
            C0877pv c0877pv = vjHMP.f6rOkeW;
            return vjHMP.f6rOkeW(iSrlW8ZYG.ADIKda, list, false);
        }
        C0877pv c0877pv2 = vjHMP.f6rOkeW;
        return vjHMP.f6rOkeW((List) BVWVeKmIb.K54fJgGL(list), BVWVeKmIb.ICM9sxe(list, 1), true);
    }

    public static SupportEquals_80e020 w1oFEcp8(int i, int i2, int i3) {
        return ((((i3 / 90) % 4) + 4) % 4) % 2 == 1 ? new SupportEquals_80e020(Integer.valueOf(i2), Integer.valueOf(i)) : new SupportEquals_80e020(Integer.valueOf(i), Integer.valueOf(i2));
    }

    public static final void wDcZsq(eCfmV ecfmv, String str, Support_c5689e dlg4i, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        a9wpCYS.tGbU5au(-814958509);
        int i2 = (a9wpCYS.ADIKda(ecfmv) ? 4 : 2) | i | (a9wpCYS.HFMOOd6dn(str) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.ADIKda(dlg4i) ? 256 : Token.CATCH;
        }
        int i3 = 1;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            Support_169a62 clntcv2m = (Support_169a62) a9wpCYS.QVd7WzeM(OiS52pa.f6rOkeW);
            boolean zDeqBrqJkz = ecfmv.DeqBrqJkz(str);
            SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
            Support_1d9714 xxxbs8WZgCypW = Suki_32756f.wZgCypW(ag92vGOx1, 40.0f);
            boolean zADIKda = ((i2 & Token.DOT) == 32) | ((i2 & 896) == 256) | a9wpCYS.ADIKda(ecfmv);
            Object objNypfFTf = a9wpCYS.NypfFTf();
            Object obj = Support_67dc41.f6rOkeW;
            if (zADIKda || objNypfFTf == obj) {
                objNypfFTf = new qIPloBmp(dlg4i, ecfmv, str, i3);
                a9wpCYS.IlzY9q(objNypfFTf);
            }
            Support_1d9714 xxxbs8HFMOOd6dn = SupportEzdzcv6_eee0ac.HFMOOd6dn(xxxbs8WZgCypW, zDeqBrqJkz, null, null, (Support_7dc2da) objNypfFTf, 14);
            boolean zADIKda2 = a9wpCYS.ADIKda(clntcv2m);
            Object objNypfFTf2 = a9wpCYS.NypfFTf();
            if (zADIKda2 || objNypfFTf2 == obj) {
                objNypfFTf2 = new ROs9uS2J(11, clntcv2m);
                a9wpCYS.IlzY9q(objNypfFTf2);
            }
            Support_1d9714 xxxbs8F6rOkeW = JJERC.f6rOkeW(xxxbs8HFMOOd6dn, false, (Support_c5689e) objNypfFTf2);
            Support_2ada6a brWb7vUl9uLJUM = wu3fxQOM.ul9uLJUM(SupportA05t2pmh_dab2b6.wZgCypW, false);
            int iHashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS.yzolvGg();
            Support_1d9714 xxxbs8HnbcH = SupportA05t2pmh_673af7.hnbcH(a9wpCYS, xxxbs8F6rOkeW);
            Support_4c702f.whjgU.getClass();
            Support_7dc2da oeH2scV0n = SupportF6rokew_5c7f72.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(oeH2scV0n);
            } else {
                a9wpCYS.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, SupportF6rokew_5c7f72.UgSSdblux, brWb7vUl9uLJUM);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, SupportF6rokew_5c7f72.l844Z, sLvc5MhYzolvGg);
            B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(iHashCode))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS, iHashCode, b4nhmkOZi);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, SupportF6rokew_5c7f72.ul9uLJUM, xxxbs8HnbcH);
            SupportA05t2pmh_da8547.QVd7WzeM(16.0f, ecfmv.A05T2PMh(str), 0L, !ecfmv.DVehOvVpO(str).isEmpty() ? SupportAawjf6fh_53f22f.LjzdkTaiR : SupportAawjf6fh_53f22f.v1apS, Suki_32756f.wZgCypW(ag92vGOx1, 22.0f), a9wpCYS, 196614, 20);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new t37QmxP(ecfmv, str, dlg4i, i, 0);
        }
    }

    public static final void wG8XtF(eCfmV ecfmv, Z0ijdx5D z0ijdx5D, boolean z, Support_7dc2da oeH2scV0n, Support_c5689e dlg4i, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        SupportUhkhm3qdn_117c78 a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-1756765120);
        int i2 = 4;
        int i3 = i | (a9wpCYS2.ADIKda(ecfmv) ? 4 : 2) | (a9wpCYS2.ADIKda(z0ijdx5D) ? 32 : 16) | (a9wpCYS2.pCMOplmOO(z) ? 256 : Token.CATCH) | (a9wpCYS2.ADIKda(oeH2scV0n) ? 2048 : 1024) | (a9wpCYS2.ADIKda(dlg4i) ? 16384 : 8192);
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 9363) != 9362)) {
            Support_169a62 clntcv2m = (Support_169a62) a9wpCYS2.QVd7WzeM(OiS52pa.f6rOkeW);
            String strK9OlLG = AzTh91e.K9OlLG(z0ijdx5D.f6rOkeW);
            SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
            Support_1d9714 xxxbs8UgSSdblux = Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f);
            int i4 = L4D3H2.whjgU;
            Support_1d9714 xxxbs8KYyJL6z = SupportA05t2pmh_8603db.kYyJL6z(Suki_32756f.pCMOplmOO(xxxbs8UgSSdblux, 40.0f), SupportEzdzcv6_ed8c25.whjgU(8.0f));
            long j = z ? L4D3H2.f6rOkeW : SupportAawjf6fh_53f22f.K9OlLG;
            SupportF6rokew_947720 tkgrjv = SupportA05t2pmh_a6ff8b.l844Z;
            Support_1d9714 xxxbs8WhjgU = SupportEzdzcv6_eee0ac.whjgU(xxxbs8KYyJL6z, j, tkgrjv);
            boolean z2 = (i3 & 896) == 256;
            Object objNypfFTf = a9wpCYS2.NypfFTf();
            if (z2 || objNypfFTf == Support_67dc41.f6rOkeW) {
                objNypfFTf = new tWZdrgNAJ(i2, z);
                a9wpCYS2.IlzY9q(objNypfFTf);
            }
            Support_1d9714 xxxbs8QLct9R1Ik = androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.qLct9R1Ik(SupportEzdzcv6_eee0ac.HFMOOd6dn(JJERC.f6rOkeW(xxxbs8WhjgU, false, (Support_c5689e) objNypfFTf), false, null, null, oeH2scV0n, 15), 10.0f, 0.0f, 0.0f, 0.0f, 14);
            SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(new SupportQvd7wzem_713fd1(6.0f, true, new SupportInvoke_e5e3ca(3, (byte) 0)), SupportA05t2pmh_dab2b6.O6GpiiET, a9wpCYS2, 54);
            int iHashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8QLct9R1Ik);
            Support_4c702f.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = SupportF6rokew_5c7f72.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.UgSSdblux, wf0ukyyF6rOkeW);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.l844Z, sLvc5MhYzolvGg);
            B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS2, iHashCode, b4nhmkOZi);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, SupportF6rokew_5c7f72.ul9uLJUM, xxxbs8HnbcH);
            wu3fxQOM.f6rOkeW(SupportEzdzcv6_eee0ac.whjgU(SupportA05t2pmh_8603db.kYyJL6z(Suki_32756f.wZgCypW(ag92vGOx1, 8.0f), SupportEzdzcv6_ed8c25.f6rOkeW), z0ijdx5D.AAWjF6fH ? SupportAawjf6fh_53f22f.LjzdkTaiR : SupportAawjf6fh_53f22f.v1apS, tkgrjv), a9wpCYS2, 0);
            SupportA05t2pmh_3b707e.pCMOplmOO(z0ijdx5D.whjgU, new LayoutWeightElement(1.0f, true), SupportAawjf6fh_53f22f.IexGxNR, SupportBecsufue_41d3a8.kYyJL6z(12), null, null, 0L, 0, null, 0.0f, a9wpCYS2, 3456, 1008);
            SupportA05t2pmh_3b707e.pCMOplmOO(clntcv2m.aTnTW(z0ijdx5D.ezDzCv6.size()), null, SupportAawjf6fh_53f22f.nxY6Wnl, SupportBecsufue_41d3a8.kYyJL6z(11), null, null, 0L, 0, null, 0.0f, a9wpCYS, 3456, 1010);
            a9wpCYS2 = a9wpCYS;
            wDcZsq(ecfmv, strK9OlLG, dlg4i, a9wpCYS2, (i3 & 14) | ((i3 >> 6) & 896));
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS2.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new e1hDne(ecfmv, z0ijdx5D, z, oeH2scV0n, dlg4i, i);
        }
    }

    public static final void wZgCypW(float f, int i, SupportUhkhm3qdn_117c78 a9wpCYS, Support_c5689e dlg4i, String str) {
        a9wpCYS.tGbU5au(-1851954978);
        int i2 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i | (a9wpCYS.ul9uLJUM(f) ? 32 : 16) | (a9wpCYS.ADIKda(dlg4i) ? 256 : Token.CATCH);
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            int iNz1TwXGk = p54LN8d.Nz1TwXGk(QJYaQJypl.JYycKj(f), 0, 100);
            yLL1s yll1s = new yLL1s(0, 100, 1);
            Object objNypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = Support_67dc41.f6rOkeW;
            if (objNypfFTf == ss1Var) {
                objNypfFTf = new tSurZN(7);
                a9wpCYS.IlzY9q(objNypfFTf);
            }
            Support_c5689e dlg4i2 = (Support_c5689e) objNypfFTf;
            boolean z = (i2 & 896) == 256;
            Object objNypfFTf2 = a9wpCYS.NypfFTf();
            if (z || objNypfFTf2 == ss1Var) {
                objNypfFTf2 = new iQi7puyI(dlg4i, 3);
                a9wpCYS.IlzY9q(objNypfFTf2);
            }
            VqSO4Lt(str, iNz1TwXGk, yll1s, dlg4i2, (Support_c5689e) objNypfFTf2, a9wpCYS, (i2 & 14) | 3072);
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new nhUTGq1hN(str, f, dlg4i, i, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:95:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:98:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:99:0x02d9  */
    public static final void whjgU(WTz79Z wTz79Z, AQxJ86p36 aQxJ86p36, boolean z, Support_7dc2da oeH2scV0n, Support_c5689e dlg4i, Support_7dc2da oeH2scV0n2, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        String strKKNQMheG;
        ss1 ss1Var;
        boolean zADIKda;
        Object objNypfFTf;
        int iHashCode;
        SupportUhkhm3qdn_117c78 a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-1079189097);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(wTz79Z) ? 4 : 2) | (a9wpCYS2.ADIKda(aQxJ86p36) ? 32 : 16) | (a9wpCYS2.pCMOplmOO(z) ? 256 : Token.CATCH) | (a9wpCYS2.ADIKda(oeH2scV0n) ? 2048 : 1024) | (a9wpCYS2.ADIKda(dlg4i) ? 16384 : 8192) | (a9wpCYS2.ADIKda(oeH2scV0n2) ? 131072 : Parser.ARGC_LIMIT);
        if (a9wpCYS2.EdgpIq(i2 & 1, (74899 & i2) != 74898)) {
            Support_169a62 clntcv2m = (Support_169a62) a9wpCYS2.QVd7WzeM(OiS52pa.f6rOkeW);
            float f = wTz79Z.ul9uLJUM;
            String str = wTz79Z.whjgU;
            int iJYycKj = QJYaQJypl.JYycKj(f);
            if (iJYycKj < 1) {
                iJYycKj = 1;
            }
            boolean zHFMOOd6dn = a9wpCYS2.HFMOOd6dn(wTz79Z.f6rOkeW);
            Object objNypfFTf2 = a9wpCYS2.NypfFTf();
            ss1 ss1Var2 = Support_67dc41.f6rOkeW;
            if (zHFMOOd6dn || objNypfFTf2 == ss1Var2) {
                objNypfFTf2 = Integer.valueOf(Math.max(org.mozilla.javascript.Context.VERSION_ES6, iJYycKj * 2));
                a9wpCYS2.IlzY9q(objNypfFTf2);
            }
            int iIntValue = ((Number) objNypfFTf2).intValue();
            SupportF6rokew_26d7e9 ag92vGOx1 = SupportF6rokew_26d7e9.f6rOkeW;
            Support_1d9714 xxxbs8UgSSdblux = Suki_32756f.UgSSdblux(ag92vGOx1, 1.0f);
            int i3 = L4D3H2.whjgU;
            Support_1d9714 xxxbs8WhjgU = SupportEzdzcv6_eee0ac.whjgU(SupportA05t2pmh_8603db.kYyJL6z(Suki_32756f.pCMOplmOO(xxxbs8UgSSdblux, 40.0f), SupportEzdzcv6_ed8c25.whjgU(8.0f)), z ? L4D3H2.f6rOkeW : SupportAawjf6fh_53f22f.K9OlLG, SupportA05t2pmh_a6ff8b.l844Z);
            boolean z2 = (i2 & 896) == 256;
            Object objNypfFTf3 = a9wpCYS2.NypfFTf();
            if (z2 || objNypfFTf3 == ss1Var2) {
                objNypfFTf3 = new tWZdrgNAJ(3, z);
                a9wpCYS2.IlzY9q(objNypfFTf3);
            }
            Support_1d9714 xxxbs8QLct9R1Ik = androidx.compose.foundation.layout.SupportEzdzcv6_eee0ac.qLct9R1Ik(SupportEzdzcv6_eee0ac.HFMOOd6dn(JJERC.f6rOkeW(xxxbs8WhjgU, false, (Support_c5689e) objNypfFTf3), false, null, null, oeH2scV0n, 15), 10.0f, 0.0f, 0.0f, 0.0f, 14);
            SupportAawjf6fh_26b5b3 wf0ukyyF6rOkeW = SupportF6rokew_3e9484.f6rOkeW(NetworkCallback_011370.f6rOkeW, SupportA05t2pmh_dab2b6.O6GpiiET, a9wpCYS2, 48);
            int iHashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg = a9wpCYS2.yzolvGg();
            Support_1d9714 xxxbs8HnbcH = SupportA05t2pmh_673af7.hnbcH(a9wpCYS2, xxxbs8QLct9R1Ik);
            Support_4c702f.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = SupportF6rokew_5c7f72.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            B4nhmkOZi b4nhmkOZi = SupportF6rokew_5c7f72.UgSSdblux;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi, wf0ukyyF6rOkeW);
            B4nhmkOZi b4nhmkOZi2 = SupportF6rokew_5c7f72.l844Z;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, sLvc5MhYzolvGg);
            B4nhmkOZi b4nhmkOZi3 = SupportF6rokew_5c7f72.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(iHashCode2))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode2, a9wpCYS2, iHashCode2, b4nhmkOZi3);
            }
            B4nhmkOZi b4nhmkOZi4 = SupportF6rokew_5c7f72.ul9uLJUM;
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, xxxbs8HnbcH);
            Ary37 ary37 = (Ary37) aQxJ86p36.whjgU.get(str);
            if (ary37 == null || (strKKNQMheG = vkKG5k.UgSSdblux(ary37)) == null) {
                strKKNQMheG = clntcv2m.kKNQMheG(str);
            }
            int i4 = iJYycKj;
            SupportA05t2pmh_3b707e.pCMOplmOO(strKKNQMheG, Suki_32756f.rj2oTU(ag92vGOx1, 96.0f), SupportAawjf6fh_53f22f.IexGxNR, SupportBecsufue_41d3a8.kYyJL6z(12), null, null, 0L, 0, null, 0.0f, a9wpCYS, 3504, 1008);
            Support_1d9714 xxxbs8EzDzCv6 = Suki_32756f.ezDzCv6(new LayoutWeightElement(1.0f, true), 1.0f);
            dJrprtRJ djrprtrj = SupportA05t2pmh_dab2b6.wZgCypW;
            Support_2ada6a brWb7vUl9uLJUM = wu3fxQOM.ul9uLJUM(djrprtrj, false);
            int iHashCode3 = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg2 = a9wpCYS.yzolvGg();
            Support_1d9714 xxxbs8HnbcH2 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS, xxxbs8EzDzCv6);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi, brWb7vUl9uLJUM);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, sLvc5MhYzolvGg2);
            if (a9wpCYS.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(iHashCode3))) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode3, a9wpCYS, iHashCode3, b4nhmkOZi3);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, xxxbs8HnbcH2);
            boolean zL844Z = a9wpCYS.l844Z(iIntValue) | ((i2 & 57344) == 16384) | a9wpCYS.l844Z(i4);
            Object objNypfFTf4 = a9wpCYS.NypfFTf();
            if (zL844Z) {
                ss1Var = ss1Var2;
            } else {
                ss1Var = ss1Var2;
                if (objNypfFTf4 == ss1Var) {
                }
                ss1 ss1Var3 = ss1Var;
                sZJ9jWcP.f6rOkeW(i4, (Support_c5689e) objNypfFTf4, new yLL1s(1, Math.max(iIntValue, i4), 1), null, null, 0, false, 0L, Suki_32756f.ezDzCv6, a9wpCYS, 100663296, 248);
                a9wpCYS.VqSO4Lt(true);
                Support_1d9714 xxxbs8HFMOOd6dn = SupportEzdzcv6_eee0ac.HFMOOd6dn(Suki_32756f.wZgCypW(ag92vGOx1, 40.0f), false, null, null, oeH2scV0n2, 15);
                zADIKda = a9wpCYS.ADIKda(clntcv2m);
                objNypfFTf = a9wpCYS.NypfFTf();
                if (zADIKda || objNypfFTf == ss1Var3) {
                    objNypfFTf = new ROs9uS2J(12, clntcv2m);
                    a9wpCYS.IlzY9q(objNypfFTf);
                }
                Support_1d9714 xxxbs8F6rOkeW = JJERC.f6rOkeW(xxxbs8HFMOOd6dn, false, (Support_c5689e) objNypfFTf);
                Support_2ada6a brWb7vUl9uLJUM2 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
                iHashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
                SupportUgssdblux_0b671b sLvc5MhYzolvGg3 = a9wpCYS.yzolvGg();
                Support_1d9714 xxxbs8HnbcH3 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS, xxxbs8F6rOkeW);
                a9wpCYS.WfEYtijf();
                if (a9wpCYS.w1oFEcp8) {
                    a9wpCYS.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS.tbvUv();
                }
                SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi, brWb7vUl9uLJUM2);
                SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, sLvc5MhYzolvGg3);
                if (a9wpCYS.w1oFEcp8 || !NetworkCallback_011370.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(iHashCode))) {
                    SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS, iHashCode, b4nhmkOZi3);
                }
                SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, xxxbs8HnbcH3);
                a9wpCYS2 = a9wpCYS;
                SupportF6rokew_d4c550.f6rOkeW(SupportA05t2pmh_a6ff8b.wDcZsq(), null, Suki_32756f.wZgCypW(ag92vGOx1, 16.0f), SupportAawjf6fh_53f22f.nxY6Wnl, a9wpCYS2, 3504, 0);
                a9wpCYS2.VqSO4Lt(true);
                a9wpCYS2.VqSO4Lt(true);
            }
            objNypfFTf4 = new S69OETvCT(dlg4i, iIntValue, i4, 0);
            a9wpCYS.IlzY9q(objNypfFTf4);
            ss1 ss1Var4 = ss1Var;
            sZJ9jWcP.f6rOkeW(i4, (Support_c5689e) objNypfFTf4, new yLL1s(1, Math.max(iIntValue, i4), 1), null, null, 0, false, 0L, Suki_32756f.ezDzCv6, a9wpCYS, 100663296, 248);
            a9wpCYS.VqSO4Lt(true);
            Support_1d9714 xxxbs8HFMOOd6dn2 = SupportEzdzcv6_eee0ac.HFMOOd6dn(Suki_32756f.wZgCypW(ag92vGOx1, 40.0f), false, null, null, oeH2scV0n2, 15);
            zADIKda = a9wpCYS.ADIKda(clntcv2m);
            objNypfFTf = a9wpCYS.NypfFTf();
            if (zADIKda) {
                objNypfFTf = new ROs9uS2J(12, clntcv2m);
                a9wpCYS.IlzY9q(objNypfFTf);
            } else {
                objNypfFTf = new ROs9uS2J(12, clntcv2m);
                a9wpCYS.IlzY9q(objNypfFTf);
            }
            Support_1d9714 xxxbs8F6rOkeW2 = JJERC.f6rOkeW(xxxbs8HFMOOd6dn2, false, (Support_c5689e) objNypfFTf);
            Support_2ada6a brWb7vUl9uLJUM3 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
            iHashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SupportUgssdblux_0b671b sLvc5MhYzolvGg4 = a9wpCYS.yzolvGg();
            Support_1d9714 xxxbs8HnbcH4 = SupportA05t2pmh_673af7.hnbcH(a9wpCYS, xxxbs8F6rOkeW2);
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi, brWb7vUl9uLJUM3);
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi2, sLvc5MhYzolvGg4);
            if (a9wpCYS.w1oFEcp8) {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS, iHashCode, b4nhmkOZi3);
            } else {
                SupportAawjf6fh_94613f.rGxYDgGQl(iHashCode, a9wpCYS, iHashCode, b4nhmkOZi3);
            }
            SupportAawjf6fh_730b25.qLct9R1Ik(a9wpCYS, b4nhmkOZi4, xxxbs8HnbcH4);
            a9wpCYS2 = a9wpCYS;
            SupportF6rokew_d4c550.f6rOkeW(SupportA05t2pmh_a6ff8b.wDcZsq(), null, Suki_32756f.wZgCypW(ag92vGOx1, 16.0f), SupportAawjf6fh_53f22f.nxY6Wnl, a9wpCYS2, 3504, 0);
            a9wpCYS2.VqSO4Lt(true);
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS2.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new rKEKClb(wTz79Z, aQxJ86p36, z, oeH2scV0n, dlg4i, oeH2scV0n2, i);
        }
    }

    public static final void yzolvGg(String str, Support_1d9714 xxxbs8, SupportUhkhm3qdn_117c78 a9wpCYS, int i) {
        str.getClass();
        a9wpCYS.tGbU5au(916275144);
        int i2 = (a9wpCYS.HFMOOd6dn(str) ? 4 : 2) | i | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 32 : 16);
        int i3 = 1;
        int i4 = 0;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 19) != 18)) {
            int i5 = i2 & 14;
            boolean z = i5 == 4;
            Object objNypfFTf = a9wpCYS.NypfFTf();
            Object obj = Support_67dc41.f6rOkeW;
            if (z || objNypfFTf == obj) {
                objNypfFTf = SupportA05t2pmh_c9af92.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(objNypfFTf);
            }
            Support_d4d68a bcoboemnl = (Support_d4d68a) objNypfFTf;
            boolean zHFMOOd6dn = (i5 == 4) | a9wpCYS.HFMOOd6dn(bcoboemnl);
            Object objNypfFTf2 = a9wpCYS.NypfFTf();
            if (zHFMOOd6dn || objNypfFTf2 == obj) {
                objNypfFTf2 = new xQfjhxRp(str, bcoboemnl, i3);
                a9wpCYS.IlzY9q(objNypfFTf2);
            }
            SupportA05t2pmh_673af7.pCMOplmOO(str, (Support_c5689e) objNypfFTf2, a9wpCYS);
            Bitmap bitmap = (Bitmap) bcoboemnl.getValue();
            if (bitmap != null) {
                a9wpCYS.rinpGNjq6(72130294);
                SupportA05t2pmh_da8547.AAWjF6fH(new d1CbL(bitmap), null, xxxbs8, null, a9wpCYS, ((i2 << 3) & 896) | 48, 248);
                a9wpCYS.VqSO4Lt(false);
            } else {
                a9wpCYS.rinpGNjq6(72132116);
                SupportF6rokew_d4c550.f6rOkeW(jW6AA4Gg.f6rOkeW(), null, xxxbs8, SupportAawjf6fh_53f22f.nxY6Wnl, a9wpCYS, ((i2 << 3) & 896) | 3120, 0);
                a9wpCYS.VqSO4Lt(false);
            }
        } else {
            a9wpCYS.VIhQS3();
        }
        SupportEzdzcv6_cbba2d d1j8kzvblVarV1apS = a9wpCYS.v1apS();
        if (d1j8kzvblVarV1apS != null) {
            d1j8kzvblVarV1apS.ul9uLJUM = new LdJvpVTDV(str, xxxbs8, i, i4);
        }
    }
}
