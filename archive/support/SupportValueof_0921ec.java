package support;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 SupportValueof_0921ec[], still in use, count: 1, list:
  (r0v1 SupportValueof_0921ec[]) from 0x0030: CONSTRUCTOR (r0v1 SupportValueof_0921ec[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: OymPr.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class SupportValueof_0921ec {
    P720("720p", 720),
    P1080("1080p", 1080),
    /* JADX INFO: Fake field, exist only in values array */
    UHD4K("4K", 2160);

    public static final SupportLjzdktair_ea712e QVd7WzeM = new SupportLjzdktair_ea712e(21);
    public static final /* synthetic */ OymPr wZgCypW;
    public final int AAWjF6fH;
    public final String ADIKda;

    static {
        wZgCypW = new OymPr(new SupportValueof_0921ec[]{r0, r1, new SupportValueof_0921ec("4K", 2160)});
    }

    public SupportValueof_0921ec(String str, int i) {
        super(str, i);
        this.ADIKda = str;
        this.AAWjF6fH = i;
    }

    public static SupportValueof_0921ec valueOf(String str) {
        return (SupportValueof_0921ec) Enum.valueOf(SupportValueof_0921ec.class, str);
    }

    public static SupportValueof_0921ec[] values() {
        return (SupportValueof_0921ec[]) LyrUgTu.clone();
    }
}
