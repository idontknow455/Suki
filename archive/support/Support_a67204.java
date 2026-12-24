package support;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class Support_a67204 {
    public static final Support_a67204 AAWjF6fH;
    public static final Support_a67204 ADIKda;
    public static final /* synthetic */ Support_a67204[] ETXmI;
    public static final Support_a67204 QVd7WzeM;
    public static final /* synthetic */ OymPr yzolvGg;

    static {
        Support_a67204 pt2NeN = new Support_a67204("HIGH_VBR", 0);
        ADIKda = pt2NeN;
        Support_a67204 pt2NeN2 = new Support_a67204("DEFAULT_VBR", 1);
        AAWjF6fH = pt2NeN2;
        Support_a67204 pt2NeN3 = new Support_a67204("LEGACY", 2);
        QVd7WzeM = pt2NeN3;
        Support_a67204[] pt2NeNArr = {pt2NeN, pt2NeN2, pt2NeN3};
        ETXmI = pt2NeNArr;
        yzolvGg = new OymPr(pt2NeNArr);
    }

    public static Support_a67204 valueOf(String str) {
        return (Support_a67204) Enum.valueOf(Support_a67204.class, str);
    }

    public static Support_a67204[] values() {
        return (Support_a67204[]) ETXmI.clone();
    }
}
