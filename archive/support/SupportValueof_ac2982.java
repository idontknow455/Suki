package support;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class SupportValueof_ac2982 {
    public static final SupportValueof_ac2982 AAWjF6fH;
    public static final SupportValueof_ac2982 ADIKda;
    public static final /* synthetic */ SupportValueof_ac2982[] ETXmI;
    public static final SupportValueof_ac2982 QVd7WzeM;

    static {
        SupportValueof_ac2982 iR1o9YFUW = new SupportValueof_ac2982("CONNECTING", 0);
        ADIKda = iR1o9YFUW;
        SupportValueof_ac2982 iR1o9YFUW2 = new SupportValueof_ac2982("READY", 1);
        AAWjF6fH = iR1o9YFUW2;
        SupportValueof_ac2982 iR1o9YFUW3 = new SupportValueof_ac2982("UNAVAILABLE", 2);
        QVd7WzeM = iR1o9YFUW3;
        ETXmI = new SupportValueof_ac2982[]{iR1o9YFUW, iR1o9YFUW2, iR1o9YFUW3};
    }

    public static SupportValueof_ac2982 valueOf(String str) {
        return (SupportValueof_ac2982) Enum.valueOf(SupportValueof_ac2982.class, str);
    }

    public static SupportValueof_ac2982[] values() {
        return (SupportValueof_ac2982[]) ETXmI.clone();
    }
}
