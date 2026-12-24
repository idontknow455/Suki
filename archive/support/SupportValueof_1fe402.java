package support;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 SupportValueof_1fe402[], still in use, count: 1, list:
  (r0v1 SupportValueof_1fe402[]) from 0x0054: CONSTRUCTOR (r0v1 SupportValueof_1fe402[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: OymPr.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class SupportValueof_1fe402 {
    AUTO("auto", 1.0d),
    /* JADX INFO: Fake field, exist only in values array */
    LOW("low", 0.5d),
    /* JADX INFO: Fake field, exist only in values array */
    MEDIUM("medium", 0.75d),
    /* JADX INFO: Fake field, exist only in values array */
    HIGH("high", 1.5d),
    /* JADX INFO: Fake field, exist only in values array */
    MAX("max", 2.0d),
    CUSTOM("custom", 1.0d);

    public static final ss1 QVd7WzeM = new ss1(21);
    public static final /* synthetic */ OymPr wZgCypW;
    public final double AAWjF6fH;
    public final String ADIKda;

    static {
        wZgCypW = new OymPr(new SupportValueof_1fe402[]{r0, r1, r2, r3, r4, r5});
    }

    public SupportValueof_1fe402(String str, double d) {
        super(str, i);
        this.ADIKda = str;
        this.AAWjF6fH = d;
    }

    public static SupportValueof_1fe402 valueOf(String str) {
        return (SupportValueof_1fe402) Enum.valueOf(SupportValueof_1fe402.class, str);
    }

    public static SupportValueof_1fe402[] values() {
        return (SupportValueof_1fe402[]) LyrUgTu.clone();
    }
}
