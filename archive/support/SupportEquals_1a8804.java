package support;

import org.mozilla.javascript.Context;

/* JADX INFO: loaded from: classes.dex */
public final class SupportEquals_1a8804 implements Comparable {
    public static final SupportEquals_1a8804 AAWjF6fH;
    public static final SupportEquals_1a8804 ETXmI;
    public static final SupportEquals_1a8804 K9OlLG;
    public static final SupportEquals_1a8804 LyrUgTu;
    public static final SupportEquals_1a8804 QVd7WzeM;
    public static final SupportEquals_1a8804 VqSO4Lt;
    public static final SupportEquals_1a8804 wZgCypW;
    public static final SupportEquals_1a8804 yzolvGg;
    public final int ADIKda;

    static {
        SupportEquals_1a8804 zSYDwg6 = new SupportEquals_1a8804(100);
        SupportEquals_1a8804 zSYDwg7 = new SupportEquals_1a8804(Context.VERSION_ES6);
        SupportEquals_1a8804 zSYDwg8 = new SupportEquals_1a8804(300);
        SupportEquals_1a8804 zSYDwg9 = new SupportEquals_1a8804(400);
        AAWjF6fH = zSYDwg9;
        SupportEquals_1a8804 zSYDwg10 = new SupportEquals_1a8804(500);
        QVd7WzeM = zSYDwg10;
        SupportEquals_1a8804 zSYDwg11 = new SupportEquals_1a8804(600);
        ETXmI = zSYDwg11;
        SupportEquals_1a8804 zSYDwg12 = new SupportEquals_1a8804(700);
        SupportEquals_1a8804 zSYDwg13 = new SupportEquals_1a8804(800);
        SupportEquals_1a8804 zSYDwg14 = new SupportEquals_1a8804(900);
        yzolvGg = zSYDwg9;
        LyrUgTu = zSYDwg10;
        wZgCypW = zSYDwg11;
        K9OlLG = zSYDwg12;
        VqSO4Lt = zSYDwg14;
        oq9Xze3p.w1oFEcp8(zSYDwg6, zSYDwg7, zSYDwg8, zSYDwg9, zSYDwg10, zSYDwg11, zSYDwg12, zSYDwg13, zSYDwg14);
    }

    public SupportEquals_1a8804(int i) {
        this.ADIKda = i;
        boolean z = false;
        if (1 <= i && i < 1001) {
            z = true;
        }
        if (z) {
            return;
        }
        ZI9iNdU.f6rOkeW("Font weight can be in range [1, 1000]. Current value: " + i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SupportEquals_1a8804) {
            return this.ADIKda == ((SupportEquals_1a8804) obj).ADIKda;
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: f6rOkeW, reason: merged with bridge method [inline-methods] */
    public final int compareTo(SupportEquals_1a8804 zSYDwg6) {
        return NetworkCallback_011370.rDKpR1(this.ADIKda, zSYDwg6.ADIKda);
    }

    public final int hashCode() {
        return this.ADIKda;
    }

    public final String toString() {
        return SupportAawjf6fh_94613f.LyrUgTu(new StringBuilder("FontWeight(weight="), this.ADIKda, ')');
    }
}
