package support;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class SupportValueof_a67204 {
    public static final SupportValueof_a67204 AAWjF6fH;
    public static final SupportValueof_a67204 ADIKda;
    public static final /* synthetic */ SupportValueof_a67204[] ETXmI;
    public static final SupportValueof_a67204 QVd7WzeM;
    public static final /* synthetic */ OymPr yzolvGg;

    static {
        SupportValueof_a67204 pt2NeN = new SupportValueof_a67204("HIGH_VBR", 0);
        ADIKda = pt2NeN;
        SupportValueof_a67204 pt2NeN2 = new SupportValueof_a67204("DEFAULT_VBR", 1);
        AAWjF6fH = pt2NeN2;
        SupportValueof_a67204 pt2NeN3 = new SupportValueof_a67204("LEGACY", 2);
        QVd7WzeM = pt2NeN3;
        SupportValueof_a67204[] pt2NeNArr = {pt2NeN, pt2NeN2, pt2NeN3};
        ETXmI = pt2NeNArr;
        yzolvGg = new OymPr(pt2NeNArr);
    }

    public static SupportValueof_a67204 valueOf(String str) {
        return (SupportValueof_a67204) Enum.valueOf(SupportValueof_a67204.class, str);
    }

    public static SupportValueof_a67204[] values() {
        return (SupportValueof_a67204[]) ETXmI.clone();
    }
}
