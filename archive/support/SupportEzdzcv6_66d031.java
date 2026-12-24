package support;

/* JADX INFO: loaded from: classes.dex */
public final class SupportEzdzcv6_66d031 {
    public long AAWjF6fH;
    public long ADIKda;
    public long ETXmI;
    public boolean HFMOOd6dn;
    public String QVd7WzeM;
    public w05LRU5 UgSSdblux;
    public final long ezDzCv6;
    public final SupportEquals_e51b68 f6rOkeW;
    public final double l844Z;
    public int pCMOplmOO;
    public final long ul9uLJUM;
    public final SupportInvoke_c9d11a whjgU;
    public float yzolvGg;

    public SupportEzdzcv6_66d031(SupportEquals_e51b68 kXPxCb4jI, long j, SupportInvoke_c9d11a acfaiw) {
        kXPxCb4jI.getClass();
        this.f6rOkeW = kXPxCb4jI;
        this.whjgU = acfaiw;
        long j2 = (kXPxCb4jI.whjgU * 48000) / 1000;
        this.ezDzCv6 = j2 < 0 ? 0L : j2;
        long j3 = (kXPxCb4jI.ezDzCv6 * 48000) / 1000;
        this.ul9uLJUM = j3 <= j ? j3 : j;
        this.l844Z = 0.020833333333333332d;
        this.ETXmI = Long.MIN_VALUE;
        this.yzolvGg = kXPxCb4jI.l844Z;
    }

    public final void ezDzCv6(long j, String str, boolean z) {
        int i = this.pCMOplmOO;
        int i2 = i + 1;
        this.pCMOplmOO = i2;
        this.QVd7WzeM = str;
        if (i2 >= 9) {
            this.HFMOOd6dn = true;
            return;
        }
        if (!z) {
            j += 1 << p54LN8d.Nz1TwXGk(i, 0, 6);
        }
        this.ADIKda = j;
    }

    public final void f6rOkeW() {
        w05LRU5 w05lru5 = this.UgSSdblux;
        if (w05lru5 != null) {
            try {
                w05lru5.close();
            } catch (Throwable unused) {
            }
        }
        this.UgSSdblux = null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008e  */
    /* JADX WARN: Code duplicated, block: B:40:0x009a  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00be  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:66:0x010f A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final boolean whjgU(float[] fArr, long j, int i, long j2, SupportInvoke_e311db hyCS97, SupportInvoke_0aa894 xf9BNCqkM, float[] fArr2) {
        long j3;
        boolean z;
        char c;
        SupportEquals_e51b68 kXPxCb4jI;
        double d;
        long j4;
        long j5;
        Support_c5689e dlg4i;
        double dDoubleValue;
        Support_c5689e dlg4i2;
        float fFloatValue;
        long j6 = ((long) i) + j;
        long j7 = this.ul9uLJUM;
        if (j7 <= j) {
            f6rOkeW();
            return false;
        }
        long j8 = this.ezDzCv6;
        if (j8 >= j6 || this.HFMOOd6dn) {
            return false;
        }
        long jMax = Math.max(j8, j);
        long jMin = Math.min(j7, j6);
        w05LRU5 w05lru5 = this.UgSSdblux;
        char c2 = 1;
        if (w05lru5 != null && w05lru5.ADIKda()) {
            f6rOkeW();
            ezDzCv6(j2, "decoder failed mid-clip", true);
        }
        w05LRU5 w05lru6 = this.UgSSdblux;
        SupportEquals_e51b68 kXPxCb4jI2 = this.f6rOkeW;
        if (w05lru6 == null) {
            if (j2 < this.ADIKda) {
                w05lru6 = null;
            } else {
                try {
                    w05lru6 = (w05LRU5) hyCS97.invoke(kXPxCb4jI2.f6rOkeW);
                } catch (BFYLDn e) {
                    if (((Number) xf9BNCqkM.invoke(this)).intValue() == 0) {
                        ezDzCv6(j2, e.getMessage(), false);
                    } else {
                        try {
                            w05lru6 = (w05LRU5) hyCS97.invoke(kXPxCb4jI2.f6rOkeW);
                        } catch (BFYLDn e2) {
                            ezDzCv6(j2, e2.getMessage(), false);
                        }
                    }
                    w05lru6 = null;
                    if (w05lru6 == null) {
                        if (this.HFMOOd6dn) {
                            this.AAWjF6fH = (jMin - jMax) + this.AAWjF6fH;
                        } else {
                            this.AAWjF6fH = (jMin - jMax) + this.AAWjF6fH;
                        }
                        return false;
                    }
                    j3 = jMax;
                    z = 0;
                    while (j3 < jMin) {
                        c = c2;
                        kXPxCb4jI = kXPxCb4jI2;
                        d = j3 * this.l844Z;
                        j4 = (long) d;
                        j5 = j3;
                        if (j4 != this.ETXmI) {
                            this.ETXmI = j4;
                            dlg4i2 = kXPxCb4jI.UgSSdblux;
                            if (dlg4i2 != null) {
                                fFloatValue = ((Number) dlg4i2.invoke(Long.valueOf(j4))).floatValue();
                            } else {
                                fFloatValue = kXPxCb4jI.l844Z;
                            }
                            this.yzolvGg = fFloatValue;
                        }
                        dlg4i = kXPxCb4jI.HFMOOd6dn;
                        if (dlg4i != null) {
                            dDoubleValue = ((Number) dlg4i.invoke(Double.valueOf(d))).doubleValue();
                        } else {
                            dDoubleValue = (d - kXPxCb4jI.whjgU) + kXPxCb4jI.ul9uLJUM;
                        }
                        if (w05lru6.pCMOplmOO(dDoubleValue, fArr2)) {
                            int i2 = (int) ((j5 - j) * 2);
                            float f = fArr[i2];
                            float f2 = fArr2[0];
                            float f3 = this.yzolvGg;
                            fArr[i2] = (f2 * f3) + f;
                            int i3 = i2 + 1;
                            fArr[i3] = (fArr2[c] * f3) + fArr[i3];
                            z = c;
                        }
                        j3 = j5 + 1;
                        c2 = c;
                        kXPxCb4jI2 = kXPxCb4jI;
                        z = z;
                    }
                    return z;
                }
                if (w05lru6 == null) {
                    this.HFMOOd6dn = true;
                    w05lru6 = null;
                } else {
                    this.UgSSdblux = w05lru6;
                }
            }
            if (w05lru6 == null) {
                if (this.HFMOOd6dn || this.pCMOplmOO > 0) {
                    this.AAWjF6fH = (jMin - jMax) + this.AAWjF6fH;
                }
                return false;
            }
        }
        j3 = jMax;
        z = 0;
        while (j3 < jMin) {
            c = c2;
            kXPxCb4jI = kXPxCb4jI2;
            d = j3 * this.l844Z;
            j4 = (long) d;
            j5 = j3;
            if (j4 != this.ETXmI) {
                this.ETXmI = j4;
                dlg4i2 = kXPxCb4jI.UgSSdblux;
                if (dlg4i2 != null) {
                    fFloatValue = ((Number) dlg4i2.invoke(Long.valueOf(j4))).floatValue();
                } else {
                    fFloatValue = kXPxCb4jI.l844Z;
                }
                this.yzolvGg = fFloatValue;
            }
            dlg4i = kXPxCb4jI.HFMOOd6dn;
            if (dlg4i != null) {
                dDoubleValue = ((Number) dlg4i.invoke(Double.valueOf(d))).doubleValue();
            } else {
                dDoubleValue = (d - kXPxCb4jI.whjgU) + kXPxCb4jI.ul9uLJUM;
            }
            if (w05lru6.pCMOplmOO(dDoubleValue, fArr2)) {
                int i4 = (int) ((j5 - j) * 2);
                float f4 = fArr[i4];
                float f5 = fArr2[0];
                float f6 = this.yzolvGg;
                fArr[i4] = (f5 * f6) + f4;
                int i5 = i4 + 1;
                fArr[i5] = (fArr2[c] * f6) + fArr[i5];
                z = c;
            }
            j3 = j5 + 1;
            c2 = c;
            kXPxCb4jI2 = kXPxCb4jI;
            z = z;
        }
        return z;
    }
}
